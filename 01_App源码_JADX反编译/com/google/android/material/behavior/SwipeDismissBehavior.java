package com.google.android.material.behavior;

import a.g0;
import a.of;
import a.pz;
import a.qt1;
import a.tm1;
import a.wr;
import a.wt1;
import a.ys1;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends pz {

    /* renamed from: a, reason: collision with root package name */
    public wt1 f794a;
    public wr b;
    public boolean c;
    public boolean d;
    public int e = 2;
    public final float f = 0.5f;
    public float g = 0.0f;
    public float h = 0.5f;
    public final tm1 i = new tm1(this);

    @Override // a.pz
    public boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z = this.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.p(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.c = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c = false;
        }
        if (!z) {
            return false;
        }
        if (this.f794a == null) {
            this.f794a = new wt1(coordinatorLayout.getContext(), coordinatorLayout, this.i);
        }
        return !this.d && this.f794a.r(motionEvent);
    }

    @Override // a.pz
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = qt1.f501a;
        if (ys1.c(view) == 0) {
            ys1.s(view, 1);
            qt1.l(view, 1048576);
            qt1.i(view, 0);
            if (s(view)) {
                qt1.m(view, g0.l, new of(this));
            }
        }
        return false;
    }

    @Override // a.pz
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f794a == null) {
            return false;
        }
        if (this.d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f794a.k(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}
