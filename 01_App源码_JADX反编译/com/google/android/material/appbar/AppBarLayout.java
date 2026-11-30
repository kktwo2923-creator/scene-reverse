package com.google.android.material.appbar;

import a.at1;
import a.bt1;
import a.cu0;
import a.du0;
import a.et1;
import a.f21;
import a.g0;
import a.hm;
import a.jb0;
import a.jm;
import a.lb1;
import a.lx1;
import a.mm;
import a.oz;
import a.pu1;
import a.pz;
import a.q30;
import a.qt1;
import a.sk1;
import a.sn;
import a.sz;
import a.ux0;
import a.xk1;
import a.y41;
import a.ys1;
import a.zs1;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements oz {
    public static final /* synthetic */ int z = 0;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public lx1 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public WeakReference o;
    public final ColorStateList p;
    public ValueAnimator q;
    public final jm r;
    public final ArrayList s;
    public final long t;
    public final TimeInterpolator u;
    public int[] v;
    public Drawable w;
    public final float x;
    public Behavior y;

    public static class BaseBehavior<T extends AppBarLayout> extends cu0 {
        public int j;
        public int k;
        public ValueAnimator l;
        public f m;
        public WeakReference n;
        public boolean o;

        public BaseBehavior() {
            this.f = -1;
            this.h = -1;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f = -1;
            this.h = -1;
        }

        public static void E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, boolean z) {
            View view;
            boolean z2;
            int abs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    view = null;
                    break;
                }
                view = appBarLayout.getChildAt(i3);
                if (abs >= view.getTop() && abs <= view.getBottom()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (view != null) {
                int i4 = ((mm) view.getLayoutParams()).f382a;
                if ((i4 & 1) != 0) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    int d = ys1.d(view);
                    z2 = true;
                    if (i2 > 0) {
                    }
                }
            }
            z2 = false;
            if (appBarLayout.m) {
                z2 = appBarLayout.f(z(coordinatorLayout));
            }
            boolean e = appBarLayout.e(z2);
            if (!z) {
                if (e) {
                    List list = (List) ((sk1) coordinatorLayout.d.f).getOrDefault(appBarLayout, null);
                    ArrayList arrayList = coordinatorLayout.f;
                    arrayList.clear();
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        pz pzVar = ((sz) ((View) arrayList.get(i5)).getLayoutParams()).f566a;
                        if (pzVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) pzVar).f == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            appBarLayout.jumpDrawablesToCurrentState();
        }

        public static void y(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19 || keyCode == 280 || keyCode == 92) {
                    if (view.getScrollY() < view.getMeasuredHeight() * 0.1d) {
                        appBarLayout.setExpanded(true);
                    }
                } else if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                    appBarLayout.setExpanded(false);
                }
            }
        }

        public static View z(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof y41) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        public final void A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int[] iArr) {
            int i2;
            int i3;
            if (i != 0) {
                if (i < 0) {
                    i2 = -appBarLayout.getTotalScrollRange();
                    i3 = appBarLayout.getDownNestedPreScrollRange() + i2;
                } else {
                    i2 = -appBarLayout.getUpNestedPreScrollRange();
                    i3 = 0;
                }
                int i4 = i2;
                int i5 = i3;
                if (i4 != i5) {
                    iArr[1] = v(coordinatorLayout, appBarLayout, u() - i, i4, i5);
                }
            }
            if (appBarLayout.m) {
                appBarLayout.e(appBarLayout.f(view));
            }
        }

        public final f B(Parcelable parcelable, AppBarLayout appBarLayout) {
            int s = s();
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + s;
                if (childAt.getTop() + s <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = a.c.d;
                    }
                    f fVar = new f(parcelable);
                    boolean z = s == 0;
                    fVar.f = z;
                    fVar.e = !z && (-s) >= appBarLayout.getTotalScrollRange();
                    fVar.g = i;
                    WeakHashMap weakHashMap = qt1.f501a;
                    fVar.i = bottom == appBarLayout.getTopInset() + ys1.d(childAt);
                    fVar.h = bottom / childAt.getHeight();
                    return fVar;
                }
            }
            return null;
        }

        public final void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int u = u() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    i = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                mm mmVar = (mm) childAt.getLayoutParams();
                if ((mmVar.f382a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) mmVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) mmVar).bottomMargin;
                }
                int i2 = -u;
                if (top <= i2 && bottom >= i2) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                View childAt2 = appBarLayout.getChildAt(i);
                mm mmVar2 = (mm) childAt2.getLayoutParams();
                int i3 = mmVar2.f382a;
                if ((i3 & 17) == 17) {
                    int i4 = -childAt2.getTop();
                    int i5 = -childAt2.getBottom();
                    if (i == 0) {
                        WeakHashMap weakHashMap = qt1.f501a;
                        if (ys1.b(appBarLayout) && ys1.b(childAt2)) {
                            i4 -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i3 & 2) == 2) {
                        WeakHashMap weakHashMap2 = qt1.f501a;
                        i5 += ys1.d(childAt2);
                    } else if ((i3 & 5) == 5) {
                        WeakHashMap weakHashMap3 = qt1.f501a;
                        int d = ys1.d(childAt2) + i5;
                        if (u < d) {
                            i4 = d;
                        } else {
                            i5 = d;
                        }
                    }
                    if ((i3 & 32) == 32) {
                        i4 += ((LinearLayout.LayoutParams) mmVar2).topMargin;
                        i5 -= ((LinearLayout.LayoutParams) mmVar2).bottomMargin;
                    }
                    if (u < (i5 + i4) / 2) {
                        i4 = i5;
                    }
                    x(coordinatorLayout, appBarLayout, q30.t(i4 + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        public final void D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            View view;
            qt1.l(coordinatorLayout, g0.h.a());
            boolean z = false;
            qt1.i(coordinatorLayout, 0);
            qt1.l(coordinatorLayout, g0.i.a());
            qt1.i(coordinatorLayout, 0);
            if (appBarLayout.getTotalScrollRange() == 0) {
                return;
            }
            int childCount = coordinatorLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    view = null;
                    break;
                }
                view = coordinatorLayout.getChildAt(i);
                if (((sz) view.getLayoutParams()).f566a instanceof ScrollingViewBehavior) {
                    break;
                } else {
                    i++;
                }
            }
            View view2 = view;
            if (view2 == null) {
                return;
            }
            int childCount2 = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                if (((mm) appBarLayout.getChildAt(i2).getLayoutParams()).f382a != 0) {
                    if (qt1.d(coordinatorLayout) == null) {
                        qt1.o(coordinatorLayout, new b(this));
                    }
                    boolean z2 = true;
                    if (u() != (-appBarLayout.getTotalScrollRange())) {
                        qt1.m(coordinatorLayout, g0.h, new d(appBarLayout, false));
                        z = true;
                    }
                    if (u() != 0) {
                        if (view2.canScrollVertically(-1)) {
                            int i3 = -appBarLayout.getDownNestedPreScrollRange();
                            if (i3 != 0) {
                                qt1.m(coordinatorLayout, g0.i, new c(this, coordinatorLayout, appBarLayout, view2, i3));
                            }
                        } else {
                            qt1.m(coordinatorLayout, g0.i, new d(appBarLayout, true));
                        }
                        this.o = z2;
                        return;
                    }
                    z2 = z;
                    this.o = z2;
                    return;
                }
            }
        }

        /* JADX WARN: Type inference failed for: r7v13, types: [a.km] */
        @Override // a.ou1, a.pz
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
            int round;
            final AppBarLayout appBarLayout = (AppBarLayout) view;
            super.h(coordinatorLayout, appBarLayout, i);
            int pendingAction = appBarLayout.getPendingAction();
            f fVar = this.m;
            if (fVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i2 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z) {
                            x(coordinatorLayout, appBarLayout, i2);
                        } else {
                            w(coordinatorLayout, appBarLayout, i2);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z) {
                            x(coordinatorLayout, appBarLayout, 0);
                        } else {
                            w(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (fVar.e) {
                w(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (fVar.f) {
                w(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(fVar.g);
                int i3 = -childAt.getBottom();
                if (this.m.i) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    round = appBarLayout.getTopInset() + ys1.d(childAt) + i3;
                } else {
                    round = Math.round(childAt.getHeight() * this.m.h) + i3;
                }
                w(coordinatorLayout, appBarLayout, round);
            }
            appBarLayout.h = 0;
            this.m = null;
            int t = q30.t(s(), -appBarLayout.getTotalScrollRange(), 0);
            pu1 pu1Var = this.f448a;
            if (pu1Var == null) {
                this.b = t;
            } else if (pu1Var.d != t) {
                pu1Var.d = t;
                pu1Var.a();
            }
            E(coordinatorLayout, appBarLayout, s(), 0, true);
            appBarLayout.c = s();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap weakHashMap2 = qt1.f501a;
                ys1.k(appBarLayout);
            }
            D(coordinatorLayout, appBarLayout);
            final View z2 = z(coordinatorLayout);
            if (z2 != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    z2.addOnUnhandledKeyEventListener(new View.OnUnhandledKeyEventListener() { // from class: a.km
                        @Override // android.view.View.OnUnhandledKeyEventListener
                        public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                            AppBarLayout.BaseBehavior baseBehavior = AppBarLayout.BaseBehavior.this;
                            View view3 = z2;
                            AppBarLayout appBarLayout2 = appBarLayout;
                            baseBehavior.getClass();
                            AppBarLayout.BaseBehavior.y(keyEvent, view3, appBarLayout2);
                            return false;
                        }
                    });
                } else {
                    z2.setOnKeyListener(new View.OnKeyListener() { // from class: a.lm
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view2, int i4, KeyEvent keyEvent) {
                            AppBarLayout.BaseBehavior.this.getClass();
                            AppBarLayout.BaseBehavior.y(keyEvent, z2, appBarLayout);
                            return false;
                        }
                    });
                }
            }
            return true;
        }

        @Override // a.pz
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((sz) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.s(appBarLayout, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // a.pz
        public final /* bridge */ /* synthetic */ void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            A(coordinatorLayout, (AppBarLayout) view, view2, i2, iArr);
        }

        @Override // a.pz
        public final void l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i3 < 0) {
                iArr[1] = v(coordinatorLayout, appBarLayout, u() - i3, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i3 == 0) {
                D(coordinatorLayout, appBarLayout);
            }
        }

        @Override // a.pz
        public final void n(View view, Parcelable parcelable) {
            if (parcelable instanceof f) {
                this.m = (f) parcelable;
            } else {
                this.m = null;
            }
        }

        @Override // a.pz
        public final Parcelable o(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            f B = B(absSavedState, (AppBarLayout) view);
            return B == null ? absSavedState : B;
        }

        @Override // a.pz
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z = (i & 2) != 0 && (appBarLayout.m || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z && (valueAnimator = this.l) != null) {
                valueAnimator.cancel();
            }
            this.n = null;
            this.k = i2;
            return z;
        }

        @Override // a.pz
        public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.k == 0 || i == 1) {
                C(coordinatorLayout, appBarLayout);
                if (appBarLayout.m) {
                    appBarLayout.e(appBarLayout.f(view2));
                }
            }
            this.n = new WeakReference(view2);
        }

        @Override // a.cu0
        public final int u() {
            return s() + this.j;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
        @Override // a.cu0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int v(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            int i4;
            boolean z;
            int i5;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int u = u();
            int i6 = 0;
            if (i2 == 0 || u < i2 || u > i3) {
                this.j = 0;
            } else {
                int t = q30.t(i, i2, i3);
                if (u != t) {
                    if (appBarLayout.g) {
                        int abs = Math.abs(t);
                        int childCount = appBarLayout.getChildCount();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= childCount) {
                                break;
                            }
                            View childAt = appBarLayout.getChildAt(i7);
                            mm mmVar = (mm) childAt.getLayoutParams();
                            Interpolator interpolator = mmVar.c;
                            if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                                i7++;
                            } else if (interpolator != null) {
                                int i8 = mmVar.f382a;
                                if ((i8 & 1) != 0) {
                                    i5 = childAt.getHeight() + ((LinearLayout.LayoutParams) mmVar).topMargin + ((LinearLayout.LayoutParams) mmVar).bottomMargin;
                                    if ((i8 & 2) != 0) {
                                        WeakHashMap weakHashMap = qt1.f501a;
                                        i5 -= ys1.d(childAt);
                                    }
                                } else {
                                    i5 = 0;
                                }
                                WeakHashMap weakHashMap2 = qt1.f501a;
                                if (ys1.b(childAt)) {
                                    i5 -= appBarLayout.getTopInset();
                                }
                                if (i5 > 0) {
                                    float f = i5;
                                    i4 = (childAt.getTop() + Math.round(interpolator.getInterpolation((abs - childAt.getTop()) / f) * f)) * Integer.signum(t);
                                }
                            }
                        }
                    }
                    i4 = t;
                    pu1 pu1Var = this.f448a;
                    if (pu1Var == null) {
                        this.b = i4;
                    } else if (pu1Var.d != i4) {
                        pu1Var.d = i4;
                        pu1Var.a();
                        z = true;
                        int i9 = u - t;
                        this.j = t - i4;
                        if (z) {
                            for (int i10 = 0; i10 < appBarLayout.getChildCount(); i10++) {
                                mm mmVar2 = (mm) appBarLayout.getChildAt(i10).getLayoutParams();
                                sn snVar = mmVar2.b;
                                if (snVar != null && (mmVar2.f382a & 1) != 0) {
                                    View childAt2 = appBarLayout.getChildAt(i10);
                                    float s = s();
                                    Rect rect = (Rect) snVar.d;
                                    childAt2.getDrawingRect(rect);
                                    appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect);
                                    rect.offset(0, -appBarLayout.getTopInset());
                                    float abs2 = ((Rect) snVar.d).top - Math.abs(s);
                                    if (abs2 <= 0.0f) {
                                        float abs3 = Math.abs(abs2 / ((Rect) snVar.d).height());
                                        float f2 = 1.0f - (abs3 >= 0.0f ? abs3 > 1.0f ? 1.0f : abs3 : 0.0f);
                                        float height = (-abs2) - ((((Rect) snVar.d).height() * 0.3f) * (1.0f - (f2 * f2)));
                                        childAt2.setTranslationY(height);
                                        childAt2.getDrawingRect((Rect) snVar.e);
                                        ((Rect) snVar.e).offset(0, (int) (-height));
                                        Rect rect2 = (Rect) snVar.e;
                                        WeakHashMap weakHashMap3 = qt1.f501a;
                                        at1.c(childAt2, rect2);
                                    } else {
                                        WeakHashMap weakHashMap4 = qt1.f501a;
                                        at1.c(childAt2, null);
                                        childAt2.setTranslationY(0.0f);
                                    }
                                }
                            }
                        }
                        if (!z && appBarLayout.g) {
                            coordinatorLayout.i(appBarLayout);
                        }
                        appBarLayout.c = s();
                        if (!appBarLayout.willNotDraw()) {
                            WeakHashMap weakHashMap5 = qt1.f501a;
                            ys1.k(appBarLayout);
                        }
                        E(coordinatorLayout, appBarLayout, t, t < u ? -1 : 1, false);
                        i6 = i9;
                    }
                    z = false;
                    int i92 = u - t;
                    this.j = t - i4;
                    if (z) {
                    }
                    if (!z) {
                        coordinatorLayout.i(appBarLayout);
                    }
                    appBarLayout.c = s();
                    if (!appBarLayout.willNotDraw()) {
                    }
                    E(coordinatorLayout, appBarLayout, t, t < u ? -1 : 1, false);
                    i6 = i92;
                }
            }
            D(coordinatorLayout, appBarLayout);
            return i6;
        }

        public final void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            int abs = Math.abs(u() - i);
            float abs2 = Math.abs(0.0f);
            int round = abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int u = u();
            if (u == i) {
                ValueAnimator valueAnimator = this.l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.l = valueAnimator3;
                valueAnimator3.setInterpolator(hm.e);
                this.l.addUpdateListener(new a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.l.setDuration(Math.min(round, 600));
            this.l.setIntValues(u, i);
            this.l.start();
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends du0 {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.x);
            this.f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            obtainStyledAttributes.recycle();
        }

        public static AppBarLayout v(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                View view = (View) arrayList.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // a.pz
        public final boolean b(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // a.pz
        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            pz pzVar = ((sz) view2.getLayoutParams()).f566a;
            if (pzVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) pzVar).j) + this.e) - u(view2);
                WeakHashMap weakHashMap = qt1.f501a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.m) {
                return false;
            }
            appBarLayout.e(appBarLayout.f(view));
            return false;
        }

        @Override // a.pz
        public final void e(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                qt1.l(coordinatorLayout, g0.h.a());
                qt1.i(coordinatorLayout, 0);
                qt1.l(coordinatorLayout, g0.i.a());
                qt1.i(coordinatorLayout, 0);
                qt1.o(coordinatorLayout, null);
            }
        }

        @Override // a.pz
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout v = v(coordinatorLayout.k(view));
            if (v != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    v.d(false, !z, true);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [a.jm] */
    /* JADX WARN: Type inference failed for: r0v30, types: [a.jm] */
    public AppBarLayout(Context context, AttributeSet attributeSet) {
        super(xk1.Q1(context, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout), attributeSet, R.attr.appBarLayoutStyle);
        this.d = -1;
        this.e = -1;
        this.f = -1;
        final int i = 0;
        this.h = 0;
        this.s = new ArrayList();
        Context context2 = getContext();
        final int i2 = 1;
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray T0 = q30.T0(context3, attributeSet, xk1.y, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (T0.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, T0.getResourceId(0, 0)));
            }
            T0.recycle();
            TypedArray T02 = q30.T0(context2, attributeSet, lb1.f342a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = T02.getDrawable(0);
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.q(this, drawable);
            ColorStateList S = q30.S(context2, T02, 6);
            this.p = S;
            if (getBackground() instanceof ColorDrawable) {
                ColorDrawable colorDrawable = (ColorDrawable) getBackground();
                final f21 f21Var = new f21();
                f21Var.l(ColorStateList.valueOf(colorDrawable.getColor()));
                if (S != null) {
                    f21Var.setAlpha(this.l ? 255 : 0);
                    f21Var.l(S);
                    this.r = new ValueAnimator.AnimatorUpdateListener(this) { // from class: a.jm
                        public final /* synthetic */ AppBarLayout b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i3 = i;
                            f21 f21Var2 = f21Var;
                            AppBarLayout appBarLayout = this.b;
                            switch (i3) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i4 = AppBarLayout.z;
                                    appBarLayout.getClass();
                                    int floatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    f21Var2.setAlpha(floatValue);
                                    Iterator it = appBarLayout.s.iterator();
                                    while (it.hasNext()) {
                                        dl1.t(it.next());
                                        ColorStateList colorStateList = f21Var2.c.c;
                                        if (colorStateList != null) {
                                            colorStateList.withAlpha(floatValue).getDefaultColor();
                                            throw null;
                                        }
                                    }
                                    return;
                                default:
                                    int i5 = AppBarLayout.z;
                                    appBarLayout.getClass();
                                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    f21Var2.k(floatValue2);
                                    Drawable drawable2 = appBarLayout.w;
                                    if (drawable2 instanceof f21) {
                                        ((f21) drawable2).k(floatValue2);
                                    }
                                    Iterator it2 = appBarLayout.s.iterator();
                                    if (it2.hasNext()) {
                                        dl1.t(it2.next());
                                        throw null;
                                    }
                                    return;
                            }
                        }
                    };
                } else {
                    f21Var.j(context2);
                    this.r = new ValueAnimator.AnimatorUpdateListener(this) { // from class: a.jm
                        public final /* synthetic */ AppBarLayout b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i3 = i2;
                            f21 f21Var2 = f21Var;
                            AppBarLayout appBarLayout = this.b;
                            switch (i3) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i4 = AppBarLayout.z;
                                    appBarLayout.getClass();
                                    int floatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    f21Var2.setAlpha(floatValue);
                                    Iterator it = appBarLayout.s.iterator();
                                    while (it.hasNext()) {
                                        dl1.t(it.next());
                                        ColorStateList colorStateList = f21Var2.c.c;
                                        if (colorStateList != null) {
                                            colorStateList.withAlpha(floatValue).getDefaultColor();
                                            throw null;
                                        }
                                    }
                                    return;
                                default:
                                    int i5 = AppBarLayout.z;
                                    appBarLayout.getClass();
                                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    f21Var2.k(floatValue2);
                                    Drawable drawable2 = appBarLayout.w;
                                    if (drawable2 instanceof f21) {
                                        ((f21) drawable2).k(floatValue2);
                                    }
                                    Iterator it2 = appBarLayout.s.iterator();
                                    if (it2.hasNext()) {
                                        dl1.t(it2.next());
                                        throw null;
                                    }
                                    return;
                            }
                        }
                    };
                }
                ys1.q(this, f21Var);
            }
            this.t = q30.n1(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.u = q30.o1(context2, R.attr.motionEasingStandardInterpolator, hm.f217a);
            if (T02.hasValue(4)) {
                d(T02.getBoolean(4, false), false, false);
            }
            if (T02.hasValue(3)) {
                xk1.r1(this, T02.getDimensionPixelSize(3, 0));
            }
            if (T02.hasValue(2)) {
                setKeyboardNavigationCluster(T02.getBoolean(2, false));
            }
            if (T02.hasValue(1)) {
                setTouchscreenBlocksFocus(T02.getBoolean(1, false));
            }
            this.x = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.m = T02.getBoolean(5, false);
            this.n = T02.getResourceId(7, -1);
            setStatusBarForeground(T02.getDrawable(8));
            T02.recycle();
            et1.u(this, new ux0(29, this));
        } catch (Throwable th) {
            T0.recycle();
            throw th;
        }
    }

    public static mm b(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            mm mmVar = new mm((LinearLayout.LayoutParams) layoutParams);
            mmVar.f382a = 1;
            return mmVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            mm mmVar2 = new mm((ViewGroup.MarginLayoutParams) layoutParams);
            mmVar2.f382a = 1;
            return mmVar2;
        }
        mm mmVar3 = new mm(layoutParams);
        mmVar3.f382a = 1;
        return mmVar3;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final mm generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        mm mmVar = new mm(context, attributeSet);
        mmVar.f382a = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.b);
        mmVar.f382a = obtainStyledAttributes.getInt(1, 0);
        mmVar.b = obtainStyledAttributes.getInt(0, 0) != 1 ? null : new sn(9);
        if (obtainStyledAttributes.hasValue(2)) {
            mmVar.c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(2, 0));
        }
        obtainStyledAttributes.recycle();
        return mmVar;
    }

    public final void c() {
        Behavior behavior = this.y;
        f B = (behavior == null || this.d == -1 || this.h != 0) ? null : behavior.B(a.c.d, this);
        this.d = -1;
        this.e = -1;
        this.f = -1;
        if (B != null) {
            Behavior behavior2 = this.y;
            if (behavior2.m != null) {
                return;
            }
            behavior2.m = B;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof mm;
    }

    public final void d(boolean z2, boolean z3, boolean z4) {
        this.h = (z2 ? 1 : 2) | (z3 ? 4 : 0) | (z4 ? 8 : 0);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.w == null || getTopInset() <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(0.0f, -this.c);
        this.w.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.w;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e(boolean z2) {
        if (!(!this.j) || this.l == z2) {
            return false;
        }
        this.l = z2;
        refreshDrawableState();
        if (!this.m || !(getBackground() instanceof f21)) {
            return true;
        }
        if (this.p != null) {
            h(z2 ? 0.0f : 255.0f, z2 ? 255.0f : 0.0f);
            return true;
        }
        float f = this.x;
        h(z2 ? 0.0f : f, z2 ? f : 0.0f);
        return true;
    }

    public final boolean f(View view) {
        int i;
        if (this.o == null && (i = this.n) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.n);
            }
            if (findViewById != null) {
                this.o = new WeakReference(findViewById);
            }
        }
        WeakReference weakReference = this.o;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    public final boolean g() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        return !ys1.b(childAt);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        mm mmVar = new mm(-1, -2);
        mmVar.f382a = 1;
        return mmVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        mm mmVar = new mm(-1, -2);
        mmVar.f382a = 1;
        return mmVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }

    @Override // a.oz
    public pz getBehavior() {
        Behavior behavior = new Behavior();
        this.y = behavior;
        return behavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getDownNestedPreScrollRange() {
        int i;
        int d;
        int i2 = this.e;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                mm mmVar = (mm) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = mmVar.f382a;
                if ((i4 & 5) != 5) {
                    if (i3 > 0) {
                        break;
                    }
                } else {
                    int i5 = ((LinearLayout.LayoutParams) mmVar).topMargin + ((LinearLayout.LayoutParams) mmVar).bottomMargin;
                    if ((i4 & 8) != 0) {
                        WeakHashMap weakHashMap = qt1.f501a;
                        d = ys1.d(childAt);
                    } else if ((i4 & 2) != 0) {
                        WeakHashMap weakHashMap2 = qt1.f501a;
                        d = measuredHeight - ys1.d(childAt);
                    } else {
                        i = i5 + measuredHeight;
                        if (childCount == 0) {
                            WeakHashMap weakHashMap3 = qt1.f501a;
                            if (ys1.b(childAt)) {
                                i = Math.min(i, measuredHeight - getTopInset());
                            }
                        }
                        i3 += i;
                    }
                    i = d + i5;
                    if (childCount == 0) {
                    }
                    i3 += i;
                }
            }
        }
        int max = Math.max(0, i3);
        this.e = max;
        return max;
    }

    public int getDownNestedScrollRange() {
        int i = this.f;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                mm mmVar = (mm) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) mmVar).topMargin + ((LinearLayout.LayoutParams) mmVar).bottomMargin + childAt.getMeasuredHeight();
                int i4 = mmVar.f382a;
                if ((i4 & 1) == 0) {
                    break;
                }
                i3 += measuredHeight;
                if ((i4 & 2) != 0) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    i3 -= ys1.d(childAt);
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.n;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = qt1.f501a;
        int d = ys1.d(this);
        if (d == 0) {
            int childCount = getChildCount();
            d = childCount >= 1 ? ys1.d(getChildAt(childCount - 1)) : 0;
            if (d == 0) {
                return getHeight() / 3;
            }
        }
        return (d * 2) + topInset;
    }

    public int getPendingAction() {
        return this.h;
    }

    public Drawable getStatusBarForeground() {
        return this.w;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        lx1 lx1Var = this.i;
        if (lx1Var != null) {
            return lx1Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                mm mmVar = (mm) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = mmVar.f382a;
                if ((i4 & 1) == 0) {
                    break;
                }
                int i5 = measuredHeight + ((LinearLayout.LayoutParams) mmVar).topMargin + ((LinearLayout.LayoutParams) mmVar).bottomMargin + i3;
                if (i2 == 0) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    if (ys1.b(childAt)) {
                        i5 -= getTopInset();
                    }
                }
                i3 = i5;
                if ((i4 & 2) != 0) {
                    WeakHashMap weakHashMap2 = qt1.f501a;
                    i3 -= ys1.d(childAt);
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.d = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final void h(float f, float f2) {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.q = ofFloat;
        ofFloat.setDuration(this.t);
        this.q.setInterpolator(this.u);
        jm jmVar = this.r;
        if (jmVar != null) {
            this.q.addUpdateListener(jmVar);
        }
        this.q.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof f21) {
            xk1.u1(this, (f21) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (this.v == null) {
            this.v = new int[4];
        }
        int[] iArr = this.v;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z2 = this.k;
        iArr[0] = z2 ? R.attr.state_liftable : -2130969555;
        iArr[1] = (z2 && this.l) ? R.attr.state_lifted : -2130969556;
        iArr[2] = z2 ? R.attr.state_collapsible : -2130969551;
        iArr[3] = (z2 && this.l) ? R.attr.state_collapsed : -2130969550;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.o = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        WeakHashMap weakHashMap = qt1.f501a;
        boolean z3 = true;
        if (ys1.b(this) && g()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        c();
        this.g = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            }
            if (((mm) getChildAt(i5).getLayoutParams()).c != null) {
                this.g = true;
                break;
            }
            i5++;
        }
        Drawable drawable = this.w;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.j) {
            return;
        }
        if (!this.m) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z3 = false;
                    break;
                }
                int i7 = ((mm) getChildAt(i6).getLayoutParams()).f382a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.k != z3) {
            this.k = z3;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = qt1.f501a;
            if (ys1.b(this) && g()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = q30.t(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        c();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof f21) {
            ((f21) background).k(f);
        }
    }

    public void setExpanded(boolean z2) {
        WeakHashMap weakHashMap = qt1.f501a;
        d(z2, bt1.c(this), true);
    }

    public void setLiftOnScroll(boolean z2) {
        this.m = z2;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.n = -1;
        if (view != null) {
            this.o = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.o = null;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.n = i;
        WeakReference weakReference = this.o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.o = null;
    }

    public void setLiftableOverrideEnabled(boolean z2) {
        this.j = z2;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.w;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.w = mutate;
            boolean z2 = false;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.w.setState(getDrawableState());
                }
                Drawable drawable3 = this.w;
                WeakHashMap weakHashMap = qt1.f501a;
                jb0.b(drawable3, zs1.d(this));
                this.w.setVisible(getVisibility() == 0, false);
                this.w.setCallback(this);
            }
            if (this.w != null && getTopInset() > 0) {
                z2 = true;
            }
            setWillNotDraw(true ^ z2);
            WeakHashMap weakHashMap2 = qt1.f501a;
            ys1.k(this);
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(q30.V(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        xk1.r1(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z2 = i == 0;
        Drawable drawable = this.w;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.w;
    }
}
