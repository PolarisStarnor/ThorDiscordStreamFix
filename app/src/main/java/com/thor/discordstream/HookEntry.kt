package com.thor.discordstream

import android.os.Handler
import android.view.Surface
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.callbacks.XC_LoadPackage
import de.robv.android.xposed.XposedHelpers.findAndHookMethod

const val TARGET_WIDTH = 1920;
const val TARGET_HEIGHT = 1080;

class HookEntry : IXposedHookLoadPackage {

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam?) {
        // Hooking logic will go here


        // Modify initial creation of VirtualDisplay
//        findAndHookMethod(
//            "android.media.projection.MediaProjection",
//            lpparam!!.classLoader,
//            "createVirtualDisplay",
//            String::class.java,
//            Int::class.javaPrimitiveType,
//            Int::class.javaPrimitiveType,
//            Int::class.javaPrimitiveType,
//            Int::class.javaPrimitiveType,
//            Surface::class.java,
//            $$"android.hardware.display.VirtualDisplay$Callback",
//            Handler::class.java,
//            object : XC_MethodHook() {
//                override fun beforeHookedMethod(param: MethodHookParam) {
//                    param.args[1] = TARGET_WIDTH
//                    param.args[2] = TARGET_HEIGHT
//                }
//            })


        // Lock VirtualDisplay updates to 1080p
//        findAndHookMethod(
//            "android.hardware.display.VirtualDisplay",
//            lpparam.classLoader,
//            "resize",
//            Int::class.javaPrimitiveType,
//            Int::class.javaPrimitiveType,
//            Int::class.javaPrimitiveType,
//            object : XC_MethodHook() {
//                override fun beforeHookedMethod(param: MethodHookParam) {
//                    param.args[0] = TARGET_WIDTH
//                    param.args[1] = TARGET_HEIGHT
//                }
//            });

        findAndHookMethod(
            "org.webrtc.ScreenCapturerAndroid",
            lpparam!!.classLoader,
            "changeCaptureFormat",
            Int::class.javaPrimitiveType, Int::class.javaPrimitiveType, Int::class.javaPrimitiveType,
            object : XC_MethodHook() {
            @Override
            override fun beforeHookedMethod(param: MethodHookParam) {
                param.args[0] = TARGET_WIDTH;
                param.args[1] = TARGET_HEIGHT;
            }
        });
        }
}