package a;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public final class rx1 {

    /* renamed from: a, reason: collision with root package name */
    public final fc0 f528a;

    public rx1(Window window, View view) {
        WindowInsetsController insetsController;
        if (Build.VERSION.SDK_INT < 30) {
            this.f528a = new px1(window, view);
            return;
        }
        insetsController = window.getInsetsController();
        qx1 qx1Var = new qx1(insetsController);
        qx1Var.f = window;
        this.f528a = qx1Var;
    }

    public rx1(WindowInsetsController windowInsetsController) {
        this.f528a = new qx1(windowInsetsController);
    }

    public final void a(boolean z) {
        this.f528a.u(z);
    }

    public final void b(boolean z) {
        this.f528a.v(z);
    }
}
