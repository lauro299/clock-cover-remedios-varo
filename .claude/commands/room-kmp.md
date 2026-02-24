---
name: room-kmp
description: >
  Room Database setup guide for Kotlin Multiplatform (KMP).
  Use when adding a local database to this project: configuring dependencies,
  defining entities, DAOs, database class, platform-specific builders,
  SQLite drivers, Koin integration, migrations, and transactions.
  Scoped to this project's stack (Kotlin 2.3.10, KSP already present,
  Android + JVM Desktop targets, Koin 4.2.0-RC1).
---

# Room Database — KMP Setup Guide

Room 2.7+ supports Kotlin Multiplatform natively.
All database definitions live in `commonMain`; platform-specific builders provide the database path.

---

## 1 — Dependencies

### `gradle/libs.versions.toml`

```toml
[versions]
room  = "2.7.1"
sqlite = "2.5.0"

[libraries]
room-runtime  = { module = "androidx.room:room-runtime",  version.ref = "room" }
room-compiler = { module = "androidx.room:room-compiler", version.ref = "room" }
sqlite-bundled = { module = "androidx.sqlite:sqlite-bundled", version.ref = "sqlite" }

[plugins]
room = { id = "androidx.room", version.ref = "room" }
```

### `composeApp/build.gradle.kts`

```kotlin
plugins {
    // existing plugins …
    alias(libs.plugins.room)
    alias(libs.plugins.ksp)   // already present in this project
}

// Tell Room where to write generated schemas (for migrations)
room {
    schemaDirectory("$projectDir/schemas")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.room.runtime)
            implementation(libs.sqlite.bundled)  // BundledSQLiteDriver
        }
    }
}

// KSP must be added per-target — NOT inside sourceSets {}
dependencies {
    add("kspAndroid", libs.room.compiler)
    add("kspJvm",     libs.room.compiler)     // JVM Desktop
    // iOS (when enabled):
    // add("kspIosArm64",          libs.room.compiler)
    // add("kspIosSimulatorArm64", libs.room.compiler)
}
```

> **`BundledSQLiteDriver`** is recommended: it ships its own SQLite binary, ensuring identical behaviour across Android, JVM, and iOS. No linker flags needed.

---

## 2 — Common Code (`commonMain`)

### Entity

```kotlin
// feature/data/local/UserEntity.kt
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val email: String,
)
```

### DAO

```kotlin
// feature/data/local/UserDao.kt
@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<UserEntity>>   // Flow — reactive, KMP-compatible

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(user: UserEntity)

    @Delete
    suspend fun delete(user: UserEntity)
}
```

**KMP DAO rules:**
- `Flow<T>` for reactive queries (no LiveData / RxJava)
- `suspend fun` for all write operations and one-shot reads
- Avoid `@RawQuery` with `SupportSQLiteQuery`; use `RoomRawQuery` if needed

### Database class + constructor

```kotlin
// application/database/AppDatabase.kt
@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = true,          // writes JSON schema to schemas/ directory
)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}

// KSP generates the actual implementations — suppress the IDE warning:
@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}
```

---

## 3 — Platform-Specific Builders

Use `expect`/`actual` or direct functions in each platform source set.

### Android (`androidMain`)

```kotlin
// application/database/DatabaseFactory.android.kt
fun createAppDatabase(context: Context): AppDatabase =
    Room.databaseBuilder<AppDatabase>(
        context = context.applicationContext,
        name = context.getDatabasePath("app_database.db").absolutePath,
    )
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
```

### JVM Desktop (`jvmMain`)

```kotlin
// application/database/DatabaseFactory.jvm.kt
fun createAppDatabase(): AppDatabase {
    val dbFile = File(System.getProperty("user.home"), ".appdata/app_database.db")
        .also { it.parentFile?.mkdirs() }
    return Room.databaseBuilder<AppDatabase>(
        name = dbFile.absolutePath,
    )
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
```

### iOS (`iosMain`) — when enabled

```kotlin
// application/database/DatabaseFactory.ios.kt
fun createAppDatabase(): AppDatabase {
    val dbPath = NSFileManager.defaultManager
        .URLForDirectory(NSDocumentDirectory, NSUserDomainMask, null, false, null)!!
        .URLByAppendingPathComponent("app_database.db")!!
        .path!!
    return Room.databaseBuilder<AppDatabase>(name = dbPath)
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
```

---

## 4 — Koin Integration

```kotlin
// application/database/DatabaseModule.kt
val databaseModule = module {
    // Android needs Context; JVM/iOS don't
    single<AppDatabase> {
        createAppDatabase(/* pass context on Android via get() */)
    }
    single<UserDao> { get<AppDatabase>().userDao() }
}
```

**Android Koin setup — pass `Context`:**
```kotlin
// androidMain — AppKoinApplication or MainActivity
single<AppDatabase> { createAppDatabase(androidContext()) }
```

Register in `AppKoinApplication`:
```kotlin
@KoinApplication
class AppKoinApplication : KoinApplication() {
    override fun modules() = listOf(databaseModule, featureModule)
}
```

---

## 5 — Coroutine Context

Always set `setQueryCoroutineContext(Dispatchers.IO)` on the builder.

```kotlin
Room.databaseBuilder<AppDatabase>(name = dbPath)
    .setDriver(BundledSQLiteDriver())
    .setQueryCoroutineContext(Dispatchers.IO)   // required — no default in KMP
    .build()
```

---

## 6 — Transactions

```kotlin
// Write transaction (useWriterConnection)
db.useWriterConnection { connection ->
    connection.immediateTransaction {    // allows concurrent reads (default)
        // SQL operations
    }
}

// Exclusive write (locks DB — use only when necessary)
db.useWriterConnection { connection ->
    connection.exclusiveTransaction {
        // no other reads/writes allowed
    }
}

// Read-only transaction (useReaderConnection)
db.useReaderConnection { connection ->
    connection.deferredTransaction {    // only deferredTransaction allowed for reads
        // read operations
    }
}
```

---

## 7 — Migrations

```kotlin
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SQLiteConnection) {
        db.execSQL("ALTER TABLE users ADD COLUMN age INTEGER NOT NULL DEFAULT 0")
    }
}

Room.databaseBuilder<AppDatabase>(name = dbPath)
    .setDriver(BundledSQLiteDriver())
    .addMigrations(MIGRATION_1_2)
    .build()
```

**Destructive migration fallback (dev only):**
```kotlin
.fallbackToDestructiveMigration(dropAllTables = true)
```

---

## 8 — Limitations in KMP

| Feature | Available in KMP? |
|---------|-------------------|
| `Flow<T>` DAOs | ✅ Yes |
| `suspend fun` DAOs | ✅ Yes |
| `BundledSQLiteDriver` | ✅ Yes (all platforms) |
| `LiveData` / `RxJava` | ❌ No — use `Flow` |
| `setAutoCloseTimeout()` | ❌ Android only |
| `enableMultiInstanceInvalidation()` | ❌ Android only |
| Pre-packaged databases | ❌ Android only |
| `@RawQuery(SupportSQLiteQuery)` | ❌ Use `RoomRawQuery` instead |
| `setQueryCallback()` | ❌ Android only |

---

## 9 — Project File Structure

```
composeApp/src/
├── commonMain/kotlin/com/example/
│   ├── application/database/
│   │   ├── AppDatabase.kt            # @Database + AppDatabaseConstructor
│   │   └── DatabaseModule.kt         # Koin module
│   └── feature/data/local/
│       ├── UserEntity.kt
│       └── UserDao.kt
├── androidMain/kotlin/com/example/application/database/
│   └── DatabaseFactory.android.kt
└── jvmMain/kotlin/com/example/application/database/
    └── DatabaseFactory.jvm.kt

composeApp/schemas/                    # Auto-generated Room schema JSONs
```

---

## Quick Reference

### Setup Checklist
- [ ] `room` plugin + `ksp` plugin in `build.gradle.kts`
- [ ] `room { schemaDirectory(...) }` configured
- [ ] `kspAndroid` + `kspJvm` dependencies added (per-target, not in `sourceSets`)
- [ ] `sqlite-bundled` in `commonMain.dependencies`
- [ ] `@Database` class in `commonMain` with `@ConstructedBy`
- [ ] `@Suppress("NO_ACTUAL_FOR_EXPECT")` on `AppDatabaseConstructor`
- [ ] All DAO functions use `suspend` or return `Flow<T>`
- [ ] `setDriver(BundledSQLiteDriver())` on every builder
- [ ] `setQueryCoroutineContext(Dispatchers.IO)` on every builder
- [ ] Koin module registered in `AppKoinApplication`

### DAO Return Types
```
Reactive query    → Flow<List<T>>
One-shot read     → suspend fun getX(): T?
Write operation   → suspend fun insert/update/delete(...)
Transaction       → useWriterConnection { immediateTransaction { ... } }
```

### SQLite Driver Selection
```
BundledSQLiteDriver  → Use always (Android + JVM + iOS) — consistent SQLite version
NativeSQLiteDriver   → iOS only, uses system SQLite, requires -lsqlite3 linker flag
```

---

## Resources

- Room KMP official docs: https://developer.android.com/kotlin/multiplatform/room
- Room release notes: https://developer.android.com/jetpack/androidx/releases/room
- SQLite KMP driver: https://developer.android.com/kotlin/multiplatform/sqlite
- Room KMP sample (Google): https://github.com/android/kotlin-multiplatform-samples