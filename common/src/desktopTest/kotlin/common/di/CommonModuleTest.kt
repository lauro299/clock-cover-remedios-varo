package common.di

import com.example.common.di.CommonModule
import io.github.xxfast.decompose.router.RouterContext
import io.kotest.core.extensions.Extension
import io.kotest.core.spec.style.FunSpec
import io.kotest.koin.KoinExtension
import io.mockk.mockk
import org.koin.dsl.module
import org.koin.ksp.generated.*
import org.koin.test.KoinTest

class CommonModuleTest : FunSpec(), KoinTest {

    override fun extensions(): List<Extension> =
        listOf(KoinExtension(listOf(module { single { mockk<RouterContext>() } }, CommonModule().module)))

    init {
        test("verifyCommonModule") {
            //getKoin().checkModules()
        }
    }

    /*@OptIn(ExperimentalTestApi::class)
    @Test
    fun verifyCommonModule() = runComposeUiTest {
        koinApplication {
            modules(module {
                single<RouterContext> { mockk() }
            })
            modules(CommonModule().module)
            checkModules()
        }
        startKoin {
            modules(configDiModule())
        }
        val component = get<String>(qualifier = named("di"))
        assertNotNull(component)
        assertEquals(component, "di-configure")
    }*/
}