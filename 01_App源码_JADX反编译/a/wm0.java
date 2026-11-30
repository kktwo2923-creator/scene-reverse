package a;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class wm0 extends q30 implements nu1, f61, wf, uo0 {
    public final Activity V;
    public final Context W;
    public final Handler X;
    public final po0 Y;
    public final /* synthetic */ xm0 Z;

    public wm0(xm0 xm0Var) {
        this.Z = xm0Var;
        Handler handler = new Handler();
        this.Y = new po0();
        this.V = xm0Var;
        if (xm0Var == null) {
            throw new NullPointerException("context == null");
        }
        this.W = xm0Var;
        this.X = handler;
    }

    @Override // a.q30
    public final View V0(int i) {
        return this.Z.findViewById(i);
    }

    @Override // a.q30
    public final boolean W0() {
        Window window = this.Z.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // a.uo0
    public final void a(tm0 tm0Var) {
        this.Z.onAttachFragment(tm0Var);
    }

    @Override // a.ly0
    public final fy0 getLifecycle() {
        return this.Z.mFragmentLifecycleRegistry;
    }

    @Override // a.nu1
    public final mu1 getViewModelStore() {
        return this.Z.getViewModelStore();
    }
}
