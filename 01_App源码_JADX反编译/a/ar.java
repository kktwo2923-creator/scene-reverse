package a;

import android.accessibilityservice.AccessibilityService;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ar {
    public static AccessibilityNodeInfo k;
    public static CharSequence l;
    public static String m;
    public static String n;

    /* renamed from: a, reason: collision with root package name */
    public final AccessibilityService f27a;
    public final g3 b;
    public int c;
    public int d;
    public final SharedPreferences e;
    public final ga1 f;
    public final ArrayList g;
    public final sd1 h;
    public final sd1 i;
    public long j;

    public ar(AccessibilityService accessibilityService) {
        xk1.A(accessibilityService, "service");
        this.f27a = accessibilityService;
        this.b = new g3(accessibilityService.getApplicationContext(), 1);
        this.e = accessibilityService.getSharedPreferences("AUTO_SKIP_BLACKLIST", 0);
        this.f = new ga1(9);
        this.g = xk1.h("android", "com.android.systemui", "com.miui.home", "com.tencent.mobileqq", "com.tencent.mm", "com.omarea.vtools", "com.omarea.gesture", "com.android.settings");
        this.h = new sd1("^[0-9]+[\\ss]*跳过[广告]*$");
        this.i = new sd1("^[点击]*跳过[广告]*[\\ss]{0,}[0-9]+$");
    }

    public final boolean a(Rect rect) {
        float f = rect.top;
        int i = this.d;
        float f2 = i - rect.bottom;
        float f3 = rect.left;
        int i2 = this.c;
        float f4 = i2 - rect.right;
        if (i > i2) {
            i = i2;
        }
        float f5 = i;
        float f6 = 0.3f * f5;
        float f7 = f5 * 0.28f;
        if (f > f7 && f2 > f7) {
            Log.d("@Scene", "Y Filter " + f + " " + f2 + " " + f7);
            return false;
        }
        if (f3 <= f6 || f4 <= f6) {
            return true;
        }
        Log.d("@Scene", "X Filter " + f3 + " " + f4 + " " + f6);
        return false;
    }
}
