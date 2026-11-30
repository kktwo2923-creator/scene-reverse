package com.omarea.xposed;

import a.ay1;
import a.bu;
import a.by1;
import a.e3;
import a.jw0;
import a.mz;
import a.of;
import a.rt1;
import a.sn;
import a.uh0;
import a.vv1;
import a.wv1;
import a.xx1;
import android.app.Activity;
import android.app.Instrumentation;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.hardware.Camera;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.IXposedHookZygoteInit;
import de.robv.android.xposed.XSharedPreferences;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.Iterator;

/* loaded from: classes.dex */
public class XposedInterface implements IXposedHookLoadPackage, IXposedHookZygoteInit {
    private static XSharedPreferences prefs;

    public xx1 getAppConfig(String str) {
        char c;
        try {
            jw0 jw0Var = new jw0(prefs.getString(str, "{}"));
            xx1 xx1Var = new xx1(str);
            Iterator j = jw0Var.j();
            while (j.hasNext()) {
                String str2 = (String) j.next();
                switch (str2.hashCode()) {
                    case -743846049:
                        if (str2.equals("webDebug")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 99677:
                        if (str2.equals("dpi")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 539018453:
                        if (str2.equals("excludeRecent")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 848088603:
                        if (str2.equals("smoothScroll")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    xx1Var.b = jw0Var.d(str2);
                } else if (c == 1) {
                    xx1Var.c = jw0Var.b(str2);
                } else if (c == 2) {
                    xx1Var.d = jw0Var.b(str2);
                } else if (c == 3) {
                    xx1Var.e = jw0Var.b(str2);
                }
            }
            return xx1Var;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if (android.hardware.Camera.getNumberOfCameras() > 2) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        if (loadPackageParam.isFirstApplication) {
            prefs.reload();
            String str = loadPackageParam.packageName;
            xx1 appConfig = getAppConfig(str);
            str.getClass();
            switch (str) {
                case "com.tencent.mm":
                    sn snVar = new sn(26);
                    switch (snVar.c) {
                        default:
                            if (bu.d.contains(Build.MODEL)) {
                                break;
                            }
                            break;
                        case 20:
                            XposedHelpers.findAndHookMethod(Camera.class, "open", new Object[]{Integer.TYPE, new vv1(snVar, 0)});
                            XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new vv1(snVar, 1)});
                            XposedHelpers.findAndHookMethod(Activity.class, "onPause", new Object[]{new vv1(snVar, 2)});
                            break;
                    }
                case "com.omarea.vboot":
                case "com.omarea.vtools":
                    XposedHelpers.findAndHookMethod("com.omarea.xposed.XposedCheck", loadPackageParam.classLoader, "xposedIsRunning", new Object[]{new e3(0, new uh0(13))});
                    break;
            }
            if (!str.equals("android")) {
                of ofVar = new of();
                if (Build.VERSION.SDK_INT >= 28) {
                    XposedHelpers.findAndHookMethod(XposedHelpers.findClass(Instrumentation.class.getName(), loadPackageParam.classLoader), "execStartActivity", new Object[]{Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class, new e3(1, ofVar)});
                }
            }
            if (!str.equals("android") && !str.equals("com.android.systemui") && (appConfig.d || prefs.getBoolean("android_scroll", false))) {
                mz mzVar = new mz();
                XposedBridge.hookAllConstructors(ViewConfiguration.class, new rt1(mzVar, 1));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getScaledOverscrollDistance", new rt1(mzVar, 6));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getScaledOverflingDistance", new rt1(mzVar, 7));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getMaximumFlingVelocity", new rt1(mzVar, 2));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getScaledMinimumFlingVelocity", new rt1(mzVar, 3));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getScaledMaximumFlingVelocity", new rt1(mzVar, 4));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getScrollFriction", new rt1(mzVar, 5));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getLongPressTimeout", new rt1(mzVar, 8));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getTapTimeout", new rt1(mzVar, 9));
                XposedBridge.hookAllMethods(ViewConfiguration.class, "getScaledTouchSlop", new rt1(mzVar, 0));
            }
            if (appConfig.c) {
                new uh0(14).i(loadPackageParam);
            }
            if (appConfig.e) {
                XposedBridge.hookAllConstructors(WebView.class, new wv1(1));
                XposedHelpers.findAndHookMethod(WebView.class, "setLayerType", new Object[]{Integer.TYPE, Paint.class, new wv1(2)});
                XposedHelpers.findAndHookMethod(WebView.class, "setWebContentsDebuggingEnabled", new Object[]{Boolean.TYPE, new wv1(0)});
            }
            if (prefs.getBoolean("reverse_optimizer", false)) {
                new uh0(15).i(loadPackageParam);
            }
            int i = appConfig.b;
            if (i >= 96) {
                XposedHelpers.findAndHookMethod("android.app.Application", loadPackageParam.classLoader, "attach", new Object[]{Context.class, new by1(i, 0)});
                XposedHelpers.findAndHookMethod(Display.class, "getMetrics", new Object[]{DisplayMetrics.class, new by1(i, 1)});
                XposedHelpers.findAndHookMethod("android.content.res.ResourcesImpl", loadPackageParam.classLoader, "getDisplayMetrics", new Object[]{new by1(i, 2)});
                XposedBridge.hookAllMethods(DisplayMetrics.class, "getDeviceDensity", new by1(i, 3));
                ClassLoader classLoader = loadPackageParam.classLoader;
                Class cls = Integer.TYPE;
                XposedHelpers.findAndHookMethod("android.content.res.ResourcesImpl", classLoader, "loadDrawable", new Object[]{Resources.class, TypedValue.class, cls, cls, Resources.Theme.class, new by1(i, 4)});
                XposedHelpers.findAndHookMethod("android.app.Activity", loadPackageParam.classLoader, "onCreate", new Object[]{Bundle.class, new by1(i, 5)});
            }
        }
    }

    public void initZygote(IXposedHookZygoteInit.StartupParam startupParam) {
        XSharedPreferences xSharedPreferences = new XSharedPreferences("com.omarea.vaddin", "xposed");
        prefs = xSharedPreferences;
        xSharedPreferences.makeWorldReadable();
        boolean z = prefs.getBoolean("android_dis_service_foreground", false);
        XposedHelpers.findAndHookMethod(Service.class, "setForeground", new Object[]{Boolean.TYPE, new ay1(z, 0)});
        XposedHelpers.findAndHookMethod(Service.class, "startForeground", new Object[]{Integer.TYPE, Notification.class, new ay1(z, 1)});
    }
}
