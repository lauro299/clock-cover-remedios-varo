package com.example.application

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.equals.shouldBeEqual

class TestKotestConfiguration : DescribeSpec(){
    init {
        it("Test kotest configuration on multiplatform"){
            100.shouldBeEqual(100)
        }
    }
}