package com.example.application

import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.KoinApplication
import org.koin.core.annotation.Module

@KoinApplication
object AppKoinApplication


@Module
@ComponentScan("com.example.application")
@Configuration
class AppModule