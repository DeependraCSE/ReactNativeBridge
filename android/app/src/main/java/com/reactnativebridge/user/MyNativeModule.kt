package com.reactnativebridge.user

import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import com.facebook.react.bridge.Promise
import android.os.Build
import android.widget.Toast

class MyNativeModule (reactContext: ReactApplicationContext) :
  ReactContextBaseJavaModule(reactContext) {
        override fun getName(): String {
            return "MyNativeModule"
        }

        @ReactMethod
        fun getDeviceName(promise: Promise) {
            try {
                val deviceName = Build.MODEL
                promise.resolve(deviceName)
            } catch (e: Exception) {
                promise.reject("ERROR", e)
            }
        }

        
        @ReactMethod
        fun displayToast(meggage : String, promise: Promise){
            try {
                Toast.makeText(
                    reactApplicationContext,
                    meggage,
                    Toast.LENGTH_SHORT
                ).show()
                promise.resolve("displayToast call sccessfully")
            } catch (e: Exception) {
                promise.reject("ERROR", e)
            }
            
        }

        @ReactMethod
        fun zeroPerameterZeroReturn(){
            Toast.makeText(
                    reactApplicationContext,
                    "Zero perameter",
                    Toast.LENGTH_SHORT
            ).show()
        }
}