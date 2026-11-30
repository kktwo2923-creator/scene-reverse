package a;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public abstract class gv1 {

    /* renamed from: a, reason: collision with root package name */
    public static final lv1 f198a;
    public static final tu b;

    static {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            f198a = new mv1(i);
        } else {
            f198a = new lv1(i);
        }
        b = new tu(Float.class, "translationAlpha", 5);
        new tu(Rect.class, "clipBounds", 6);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        f198a.f0(view, i, i2, i3, i4);
    }
}
