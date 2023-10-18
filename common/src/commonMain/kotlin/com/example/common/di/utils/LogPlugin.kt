package com.example.common.di.utils

/**
 * Plugin interface
 * @param T plugin type to configure
 */
public interface LogPlugin: Plugin<LogWrap>

/**
 * Log wrapper interface
 */
public interface LogWrap{
    public fun i(tag:String,text:String)
    public fun d(tag:String,text:String)
    public fun e(tag:String,text:String, throwable: Throwable? = null)
}