package a;

import android.graphics.Typeface;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zt implements Runnable {
    public final /* synthetic */ int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public /* synthetic */ zt(Object obj, Object obj2, Object obj3, int i) {
        this.c = i;
        this.f = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zt(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cu0 cu0Var;
        OverScroller overScroller;
        Object obj = null;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ux0 ux0Var = (ux0) this.d;
                Typeface typeface = (Typeface) this.e;
                xk1 xk1Var = (xk1) ux0Var.d;
                if (xk1Var != null) {
                    xk1Var.P0(typeface);
                    return;
                }
                return;
            case 1:
                ((sy) this.d).a(this.e);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                try {
                    obj = ((Callable) this.d).call();
                } catch (Exception unused) {
                }
                ((Handler) this.f).post(new zt(this, (sy) this.e, obj, 1));
                return;
            case 3:
                View view = (View) this.e;
                if (view == null || (overScroller = (cu0Var = (cu0) this.f).d) == null) {
                    return;
                }
                boolean computeScrollOffset = overScroller.computeScrollOffset();
                Object obj2 = this.d;
                if (computeScrollOffset) {
                    cu0Var.w((CoordinatorLayout) obj2, view, cu0Var.d.getCurrY());
                    ys1.m(view, this);
                    return;
                }
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj2;
                AppBarLayout appBarLayout = (AppBarLayout) view;
                ((AppBarLayout.BaseBehavior) cu0Var).C(coordinatorLayout, appBarLayout);
                if (appBarLayout.m) {
                    appBarLayout.e(appBarLayout.f(AppBarLayout.BaseBehavior.z(coordinatorLayout)));
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ((jr) this.f).e((View) this.d, (FrameLayout) this.e);
                return;
            case 5:
                boolean[] zArr = (boolean[]) this.d;
                f30 f30Var = f30.f142a;
                zArr[0] = f30.v((j30) this.f, ((StringBuilder) this.e).toString());
                synchronized (((j30) this.f)) {
                    ((j30) this.f).notify();
                }
                return;
            default:
                j40 j40Var = za0.f763a;
                q30.K0(q30.b(a11.f10a), null, new o70((a80) this.d, (ff1) this.e, (ed1) this.f, null), 3);
                return;
        }
    }
}
