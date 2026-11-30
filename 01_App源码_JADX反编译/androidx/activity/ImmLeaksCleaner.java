package androidx.activity;

import a.dy0;
import a.jy0;
import a.ly0;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements jy0 {
    public static int c;

    @Override // a.jy0
    public final void c(ly0 ly0Var, dy0 dy0Var) {
        if (dy0Var != dy0.ON_DESTROY) {
            return;
        }
        if (c == 0) {
            try {
                c = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                c = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (c == 1) {
            throw null;
        }
    }
}
