package com.example.common.di

import org.junit.Rule
import org.junit.Test
import org.koin.core.context.startKoin
import org.koin.core.qualifier.named
import org.koin.dsl.koinApplication
import org.koin.test.KoinTest
import org.koin.ksp.generated.*
import org.koin.test.check.checkModules
import org.koin.test.get
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class CommonModuleTest: KoinTest {

    /*@get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(configDiModule())
    }*/
    @Test
    fun verifyCommonModule() {
        koinApplication {
            modules(CommonModule().module)
            checkModules()
        }
        startKoin {
            modules(configDiModule())
        }
        val component = get<String>(qualifier = named("di"))
        assertNotNull(component)
        assertEquals(component, "di-configure")
    }
}