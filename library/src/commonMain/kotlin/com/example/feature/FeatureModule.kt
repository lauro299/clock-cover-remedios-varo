package com.example.feature

import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Named
import org.koin.core.annotation.Singleton

@Module
@Configuration
@ComponentScan("com.example.feature")
internal class FeatureModule


@Singleton
@Named("di")
internal fun diConfigure(): String = "di-configure"