package a;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class tm1 extends vt1 {

    /* renamed from: a, reason: collision with root package name */
    public int f590a;
    public int b = -1;
    public final /* synthetic */ SwipeDismissBehavior c;

    public tm1(SwipeDismissBehavior swipeDismissBehavior) {
        this.c = swipeDismissBehavior;
    }

    @Override // a.vt1
    public final int d(View view, int i) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = qt1.f501a;
        boolean z = zs1.d(view) == 1;
        int i2 = this.c.e;
        if (i2 == 0) {
            if (z) {
                width = this.f590a - view.getWidth();
                width2 = this.f590a;
            } else {
                width = this.f590a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i2 != 1) {
            width = this.f590a - view.getWidth();
            width2 = view.getWidth() + this.f590a;
        } else if (z) {
            width = this.f590a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f590a - view.getWidth();
            width2 = this.f590a;
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // a.vt1
    public final int e(View view, int i) {
        return view.getTop();
    }

    @Override // a.vt1
    public final int f(View view) {
        return view.getWidth();
    }

    @Override // a.vt1
    public final void j(View view, int i) {
        this.b = i;
        this.f590a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.c;
            swipeDismissBehavior.d = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.d = false;
        }
    }

    @Override // a.vt1
    public final void k(int i) {
        wr wrVar = this.c.b;
        if (wrVar != null) {
            as asVar = wrVar.c;
            if (i == 0) {
                bl1.b().e(asVar.t);
            } else if (i == 1 || i == 2) {
                bl1.b().d(asVar.t);
            }
        }
    }

    @Override // a.vt1
    public final void l(View view, int i, int i2) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        float f = width * swipeDismissBehavior.g;
        float width2 = view.getWidth() * swipeDismissBehavior.h;
        float abs = Math.abs(i - this.f590a);
        if (abs <= f) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((abs - f) / (width2 - f))), 1.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0050, code lost:
    
        if (java.lang.Math.abs(r9.getLeft() - r8.f590a) >= java.lang.Math.round(r9.getWidth() * r3.f)) goto L27;
     */
    @Override // a.vt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, float f, float f2) {
        int i;
        wr wrVar;
        this.b = -1;
        int width = view.getWidth();
        boolean z = true;
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        if (f != 0.0f) {
            WeakHashMap weakHashMap = qt1.f501a;
            boolean z2 = zs1.d(view) == 1;
            int i2 = swipeDismissBehavior.e;
            if (i2 != 2) {
                if (i2 == 0) {
                    i = this.f590a;
                    z = false;
                } else {
                    i = this.f590a;
                    z = false;
                }
            }
            if (f >= 0.0f) {
                int left = view.getLeft();
                int i3 = this.f590a;
                if (left >= i3) {
                    i = i3 + width;
                }
            }
            i = this.f590a - width;
        }
        if (swipeDismissBehavior.f794a.q(i, view.getTop())) {
            um1 um1Var = new um1(swipeDismissBehavior, view, z);
            WeakHashMap weakHashMap2 = qt1.f501a;
            ys1.m(view, um1Var);
        } else {
            if (!z || (wrVar = swipeDismissBehavior.b) == null) {
                return;
            }
            wrVar.a(view);
        }
    }

    @Override // a.vt1
    public final boolean n(View view, int i) {
        int i2 = this.b;
        return (i2 == -1 || i2 == i) && this.c.s(view);
    }
}
