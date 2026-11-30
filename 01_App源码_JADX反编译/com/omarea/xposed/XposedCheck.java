package com.omarea.xposed;

/* loaded from: classes.dex */
public class XposedCheck {
    private static int check;

    public static boolean xposedIsRunning() {
        check %= 1;
        return false;
    }
}
