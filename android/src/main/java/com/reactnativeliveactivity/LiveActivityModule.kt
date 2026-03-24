package com.reactnativeliveactivity

import com.facebook.react.bridge.Arguments
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import com.facebook.react.bridge.Promise

class LiveActivityModule(reactContext: ReactApplicationContext) : ReactContextBaseJavaModule(reactContext) {

    override fun getName(): String {
        return "LiveActivity"
    }

    @ReactMethod
    fun startActivity(data: String, promise: Promise) {
        // Live Activities are iOS-only; resolve null on Android
        promise.resolve(null)
    }

    @ReactMethod
    fun listAllActivities(promise: Promise) {
        // Live Activities are iOS-only; resolve empty array on Android
        promise.resolve(Arguments.createArray())
    }

    @ReactMethod
    fun endActivity(id: String, promise: Promise) {
        // Live Activities are iOS-only
        promise.resolve(null)
    }

    @ReactMethod
    fun updateActivity(id: String, data: String, promise: Promise) {
        // Live Activities are iOS-only
        promise.resolve(null)
    }
}
