package com.example.common.di

import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Named
import org.koin.core.annotation.Singleton
import org.koin.ksp.generated.*

@org.koin.core.annotation.Module
@ComponentScan("com.example.common")
internal class CommonModule

public fun configDiModule():List<org.koin.core.module.Module> = listOf(CommonModule().module)

@Singleton(binds = [String::class])
@Named("di")
internal fun diConfigure(): String = "di-configure"