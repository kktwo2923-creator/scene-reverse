package com.google.android.material.carousel;

import a.fc1;
import a.hm;
import a.ku;
import a.lc1;
import a.nx0;
import a.rc1;
import a.sn;
import a.u61;
import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.util.List;

/* loaded from: classes.dex */
public class CarouselLayoutManager extends a {
    public int r;

    public CarouselLayoutManager() {
        new ku();
        x0();
    }

    public static float M0(float f, sn snVar) {
        nx0 nx0Var = (nx0) snVar.d;
        nx0Var.getClass();
        nx0 nx0Var2 = (nx0) snVar.e;
        nx0Var2.getClass();
        nx0Var.getClass();
        nx0Var2.getClass();
        return hm.b(0.0f, 0.0f, 0.0f, 0.0f, f);
    }

    public static sn N0(float f, List list, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((nx0) list.get(i5)).getClass();
            float abs = Math.abs(0.0f - f);
            if (0.0f <= f && abs <= f2) {
                i = i5;
                f2 = abs;
            }
            if (0.0f > f && abs <= f4) {
                i3 = i5;
                f4 = abs;
            }
            if (0.0f <= f5) {
                i2 = i5;
                f5 = 0.0f;
            }
            if (0.0f > f3) {
                i4 = i5;
                f3 = 0.0f;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new sn((nx0) list.get(i), (nx0) list.get(i3));
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 C() {
        return new fc1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public final void J0(RecyclerView recyclerView, int i) {
        u61 u61Var = new u61(this, recyclerView.getContext(), 1);
        u61Var.f696a = i;
        K0(u61Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void K(View view, Rect rect) {
        super.K(view, rect);
        rect.centerX();
        throw null;
    }

    public final boolean O0() {
        return P() == 1;
    }

    public final void P0() {
        O0();
        throw null;
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(AccessibilityEvent accessibilityEvent) {
        super.d0(accessibilityEvent);
        if (G() > 0) {
            accessibilityEvent.setFromIndex(a.Q(F(0)));
            accessibilityEvent.setToIndex(a.Q(F(G() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void n0(lc1 lc1Var, rc1 rc1Var) {
        if (rc1Var.b() <= 0) {
            t0(lc1Var);
        } else {
            O0();
            View view = lc1Var.k(0, Long.MAX_VALUE).f642a;
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        return true;
    }

    @Override // androidx.recyclerview.widget.a
    public final void o0(rc1 rc1Var) {
        if (G() == 0) {
            return;
        }
        a.Q(F(0));
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(rc1 rc1Var) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.a
    public final int v(rc1 rc1Var) {
        return this.r;
    }

    @Override // androidx.recyclerview.widget.a
    public final int w(rc1 rc1Var) {
        return 0 - 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean w0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.a
    public final int y0(int i, lc1 lc1Var, rc1 rc1Var) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        int i2 = this.r;
        int i3 = i2 + i;
        if (i3 < 0 || i3 > 0) {
            i = 0 - i2;
        }
        this.r = i2 + i;
        P0();
        throw null;
    }

    @Override // androidx.recyclerview.widget.a
    public final void z0(int i) {
    }
}
