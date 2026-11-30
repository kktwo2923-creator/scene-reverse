package com.google.android.material.sidesheet;

import a.b1;
import a.bt1;
import a.dl1;
import a.et1;
import a.f21;
import a.g0;
import a.ht;
import a.lb1;
import a.of;
import a.pz;
import a.q30;
import a.qk1;
import a.qt1;
import a.rk1;
import a.sz;
import a.wk1;
import a.wt1;
import a.xj1;
import a.ys1;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends pz {

    /* renamed from: a, reason: collision with root package name */
    public final of f797a;
    public final f21 b;
    public final ColorStateList c;
    public final xj1 d;
    public final ht e;
    public final float f;
    public final boolean g;
    public int h;
    public wt1 i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public WeakReference o;
    public WeakReference p;
    public final int q;
    public VelocityTracker r;
    public int s;
    public final LinkedHashSet t;
    public final qk1 u;

    public SideSheetBehavior() {
        this.e = new ht(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.q = -1;
        this.t = new LinkedHashSet();
        this.u = new qk1(this);
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.e = new ht(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.q = -1;
        this.t = new LinkedHashSet();
        this.u = new qk1(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.z);
        if (obtainStyledAttributes.hasValue(3)) {
            this.c = q30.S(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.d = xj1.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.q = resourceId;
            WeakReference weakReference = this.p;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.p = null;
            WeakReference weakReference2 = this.o;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    if (bt1.c(view)) {
                        view.requestLayout();
                    }
                }
            }
        }
        xj1 xj1Var = this.d;
        if (xj1Var != null) {
            f21 f21Var = new f21(xj1Var);
            this.b = f21Var;
            f21Var.j(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.g = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        if (this.f797a == null) {
            of ofVar = new of();
            ofVar.c = this;
            this.f797a = ofVar;
        }
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // a.pz
    public final void c(sz szVar) {
        this.o = null;
        this.i = null;
    }

    @Override // a.pz
    public final void f() {
        this.o = null;
        this.i = null;
    }

    @Override // a.pz
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        wt1 wt1Var;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && qt1.e(view) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.r) != null) {
            velocityTracker.recycle();
            this.r = null;
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        this.r.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.s = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (wt1Var = this.i) == null || !wt1Var.r(motionEvent)) ? false : true;
    }

    @Override // a.pz
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2;
        int i3;
        View findViewById;
        WeakHashMap weakHashMap = qt1.f501a;
        if (ys1.b(coordinatorLayout) && !ys1.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int i4 = 0;
        if (this.o == null) {
            this.o = new WeakReference(view);
            f21 f21Var = this.b;
            if (f21Var != null) {
                ys1.q(view, f21Var);
                f21 f21Var2 = this.b;
                float f = this.f;
                if (f == -1.0f) {
                    f = et1.i(view);
                }
                f21Var2.k(f);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    et1.q(view, colorStateList);
                }
            }
            int i5 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i5) {
                view.setVisibility(i5);
            }
            v();
            if (ys1.c(view) == 0) {
                ys1.s(view, 1);
            }
            if (qt1.e(view) == null) {
                qt1.p(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        if (this.i == null) {
            this.i = new wt1(coordinatorLayout.getContext(), coordinatorLayout, this.u);
        }
        of ofVar = this.f797a;
        ofVar.getClass();
        int left = view.getLeft() - ((SideSheetBehavior) ofVar.c).n;
        coordinatorLayout.r(view, i);
        this.m = coordinatorLayout.getWidth();
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            this.f797a.getClass();
            i2 = marginLayoutParams.rightMargin;
        } else {
            i2 = 0;
        }
        this.n = i2;
        int i6 = this.h;
        if (i6 == 1 || i6 == 2) {
            of ofVar2 = this.f797a;
            ofVar2.getClass();
            i4 = left - (view.getLeft() - ((SideSheetBehavior) ofVar2.c).n);
        } else if (i6 != 3) {
            if (i6 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            i4 = this.f797a.i();
        }
        view.offsetLeftAndRight(i4);
        if (this.p == null && (i3 = this.q) != -1 && (findViewById = coordinatorLayout.findViewById(i3)) != null) {
            this.p = new WeakReference(findViewById);
        }
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            dl1.t(it.next());
        }
        return true;
    }

    @Override // a.pz
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // a.pz
    public final void n(View view, Parcelable parcelable) {
        int i = ((rk1) parcelable).e;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // a.pz
    public final Parcelable o(View view) {
        return new rk1(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // a.pz
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (t()) {
            this.i.k(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.r) != null) {
            velocityTracker.recycle();
            this.r = null;
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        this.r.addMovement(motionEvent);
        if (t() && actionMasked == 2 && !this.j && t()) {
            float abs = Math.abs(this.s - motionEvent.getX());
            wt1 wt1Var = this.i;
            if (abs > wt1Var.b) {
                wt1Var.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void s(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.o;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.t.iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            throw null;
        }
        v();
    }

    public final boolean t() {
        return this.i != null && (this.g || this.h == 1);
    }

    public final void u(View view, int i, boolean z) {
        int h;
        of ofVar = this.f797a;
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) ofVar.c;
        if (i == 3) {
            h = sideSheetBehavior.f797a.h();
        } else {
            if (i != 5) {
                sideSheetBehavior.getClass();
                throw new IllegalArgumentException(wk1.d("Invalid state to get outer edge offset: ", i));
            }
            h = sideSheetBehavior.f797a.i();
        }
        wt1 wt1Var = ((SideSheetBehavior) ofVar.c).i;
        if (wt1Var == null || (!z ? wt1Var.s(view, h, view.getTop()) : wt1Var.q(h, view.getTop()))) {
            s(i);
        } else {
            s(2);
            this.e.a(i);
        }
    }

    public final void v() {
        View view;
        WeakReference weakReference = this.o;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        qt1.l(view, 262144);
        qt1.i(view, 0);
        qt1.l(view, 1048576);
        qt1.i(view, 0);
        final int i = 5;
        if (this.h != 5) {
            qt1.m(view, g0.l, new b1() { // from class: a.pk1
                @Override // a.b1
                public final boolean d(View view2) {
                    SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                    sideSheetBehavior.getClass();
                    int i2 = 1;
                    int i3 = i;
                    if (i3 == 1 || i3 == 2) {
                        throw new IllegalArgumentException(dl1.k(new StringBuilder("STATE_"), i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    WeakReference weakReference2 = sideSheetBehavior.o;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.s(i3);
                    } else {
                        View view3 = (View) sideSheetBehavior.o.get();
                        le1 le1Var = new le1(i3, i2, sideSheetBehavior);
                        ViewParent parent = view3.getParent();
                        if (parent != null && parent.isLayoutRequested()) {
                            WeakHashMap weakHashMap = qt1.f501a;
                            if (bt1.b(view3)) {
                                view3.post(le1Var);
                            }
                        }
                        le1Var.run();
                    }
                    return true;
                }
            });
        }
        final int i2 = 3;
        if (this.h != 3) {
            qt1.m(view, g0.j, new b1() { // from class: a.pk1
                @Override // a.b1
                public final boolean d(View view2) {
                    SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                    sideSheetBehavior.getClass();
                    int i22 = 1;
                    int i3 = i2;
                    if (i3 == 1 || i3 == 2) {
                        throw new IllegalArgumentException(dl1.k(new StringBuilder("STATE_"), i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
                    }
                    WeakReference weakReference2 = sideSheetBehavior.o;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        sideSheetBehavior.s(i3);
                    } else {
                        View view3 = (View) sideSheetBehavior.o.get();
                        le1 le1Var = new le1(i3, i22, sideSheetBehavior);
                        ViewParent parent = view3.getParent();
                        if (parent != null && parent.isLayoutRequested()) {
                            WeakHashMap weakHashMap = qt1.f501a;
                            if (bt1.b(view3)) {
                                view3.post(le1Var);
                            }
                        }
                        le1Var.run();
                    }
                    return true;
                }
            });
        }
    }
}
