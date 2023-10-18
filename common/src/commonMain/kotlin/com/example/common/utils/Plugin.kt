package com.example.common.utils

public interface Plugin<T> {
    public fun configure(): T

    public fun getInstance(): T
}
