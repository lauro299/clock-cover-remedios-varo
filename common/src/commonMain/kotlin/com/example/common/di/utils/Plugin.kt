package com.example.common.di.utils

public interface Plugin<T> {
    public fun configure(): T

    public fun getInstance(): T
}
