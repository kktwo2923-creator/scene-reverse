package a;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final class qx1 extends fc0 {
    public final WindowInsetsController e;
    public Window f;

    public qx1(WindowInsetsController windowInsetsController) {
        super(5, (Object) null);
        this.e = windowInsetsController;
    }

    @Override // a.fc0
    public final void n(int i) {
        this.e.hide(i);
    }

    @Override // a.fc0
    public final void u(boolean z) {
        Window window = this.f;
        WindowInsetsController windowInsetsController = this.e;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        windowInsetsController.setSystemBarsAppearance(0, 16);
    }

    @Override // a.fc0
    public final void v(boolean z) {
        Window window = this.f;
        WindowInsetsController windowInsetsController = this.e;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        windowInsetsController.setSystemBarsAppearance(0, 8);
    }

    @Override // a.fc0
    public final void x() {
        this.e.setSystemBarsBehavior(2);
    }

    @Override // a.fc0
    public final void y(int i) {
        Window window = this.f;
        if (window != null && (i & 8) != 0 && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
        }
        this.e.show(i);
    }
}
