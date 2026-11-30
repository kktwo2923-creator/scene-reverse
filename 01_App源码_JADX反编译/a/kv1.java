package a;

import android.view.View;

/* loaded from: classes.dex */
public abstract class kv1 extends jv1 {
    public static boolean g = true;

    public void f0(View view, int i, int i2, int i3, int i4) {
        if (g) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                g = false;
            }
        }
    }
}
