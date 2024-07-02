package com.example

import io.kotest.core.spec.style.FunSpec
import kotlin.test.assertTrue

class CommonModuleTest:FunSpec() {
    init {
        test("initialtest"){
            assertTrue { false }
        }
    }
}