package com.example.common.features.secondFeature.domain.useCase

import org.koin.core.annotation.Single

@Single(binds = [GetSettings::class])
public class GetSettings() {
    public operator fun invoke(): String {
        return "Settings from useCase"
    }
}