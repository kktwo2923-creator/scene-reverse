package androidx.appcompat.widget;

import a.a51;
import a.ax1;
import a.b51;
import a.bx1;
import a.c51;
import a.cn;
import a.ct1;
import a.cv1;
import a.cx1;
import a.et1;
import a.fq1;
import a.ix1;
import a.j1;
import a.k1;
import a.l1;
import a.l2;
import a.lv0;
import a.lx1;
import a.m1;
import a.mw1;
import a.o21;
import a.q30;
import a.qt1;
import a.r30;
import a.s30;
import a.yp1;
import a.ys1;
import a.yw1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements r30, a51, b51 {
    public static final int[] D = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final k1 A;
    public final k1 B;
    public final c51 C;
    public int c;
    public int d;
    public ContentFrameLayout e;
    public ActionBarContainer f;
    public s30 g;
    public Drawable h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    public final Rect p;
    public final Rect q;
    public final Rect r;
    public lx1 s;
    public lx1 t;
    public lx1 u;
    public lx1 v;
    public l1 w;
    public OverScroller x;
    public ViewPropertyAnimator y;
    public final j1 z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
        this.p = new Rect();
        this.q = new Rect();
        this.r = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        lx1 lx1Var = lx1.b;
        this.s = lx1Var;
        this.t = lx1Var;
        this.u = lx1Var;
        this.v = lx1Var;
        this.z = new j1(0, this);
        this.A = new k1(this, 0);
        this.B = new k1(this, 1);
        i(context);
        this.C = new c51();
    }

    public static boolean g(FrameLayout frameLayout, Rect rect, boolean z) {
        boolean z2;
        m1 m1Var = (m1) frameLayout.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) m1Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) m1Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) m1Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) m1Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) m1Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) m1Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) m1Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) m1Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // a.a51
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // a.a51
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // a.a51
    public final void c(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof m1;
    }

    @Override // a.b51
    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        e(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.h == null || this.i) {
            return;
        }
        if (this.f.getVisibility() == 0) {
            i = (int) (this.f.getTranslationY() + this.f.getBottom() + 0.5f);
        } else {
            i = 0;
        }
        this.h.setBounds(0, i, getWidth(), this.h.getIntrinsicHeight() + i);
        this.h.draw(canvas);
    }

    @Override // a.a51
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // a.a51
    public final boolean f(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new m1(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new m1(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new m1(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        c51 c51Var = this.C;
        return c51Var.b | c51Var.f68a;
    }

    public CharSequence getTitle() {
        k();
        return ((fq1) this.g).f160a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.A);
        removeCallbacks(this.B);
        ViewPropertyAnimator viewPropertyAnimator = this.y;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(D);
        this.c = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.h = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.i = context.getApplicationInfo().targetSdkVersion < 19;
        this.x = new OverScroller(context);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((fq1) this.g).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((fq1) this.g).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        s30 wrapper;
        if (this.e == null) {
            this.e = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof s30) {
                wrapper = (s30) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.g = wrapper;
        }
    }

    public final void l(o21 o21Var, cn cnVar) {
        k();
        fq1 fq1Var = (fq1) this.g;
        l2 l2Var = fq1Var.m;
        Toolbar toolbar = fq1Var.f160a;
        if (l2Var == null) {
            fq1Var.m = new l2(toolbar.getContext());
        }
        l2 l2Var2 = fq1Var.m;
        l2Var2.g = cnVar;
        if (o21Var == null && toolbar.c == null) {
            return;
        }
        toolbar.f();
        o21 o21Var2 = toolbar.c.r;
        if (o21Var2 == o21Var) {
            return;
        }
        if (o21Var2 != null) {
            o21Var2.r(toolbar.N);
            o21Var2.r(toolbar.O);
        }
        if (toolbar.O == null) {
            toolbar.O = new yp1(toolbar);
        }
        l2Var2.s = true;
        if (o21Var != null) {
            o21Var.b(l2Var2, toolbar.l);
            o21Var.b(toolbar.O, toolbar.l);
        } else {
            l2Var2.h(toolbar.l, null);
            toolbar.O.h(toolbar.l, null);
            l2Var2.g();
            toolbar.O.g();
        }
        toolbar.c.setPopupTheme(toolbar.m);
        toolbar.c.setPresenter(l2Var2);
        toolbar.N = l2Var2;
        toolbar.x();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0053, code lost:
    
        if (r0 != false) goto L9;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        lx1 h = lx1.h(this, windowInsets);
        boolean g = g(this.f, new Rect(h.b(), h.d(), h.c(), h.a()), false);
        WeakHashMap weakHashMap = qt1.f501a;
        Rect rect = this.p;
        et1.b(this, h, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        ix1 ix1Var = h.f364a;
        lx1 l = ix1Var.l(i, i2, i3, i4);
        this.s = l;
        if (!this.t.equals(l)) {
            this.t = this.s;
            g = true;
        }
        Rect rect2 = this.q;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        }
        requestLayout();
        return ix1Var.a().f364a.c().f364a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = qt1.f501a;
        ct1.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                m1 m1Var = (m1) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) m1Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) m1Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.f, i, 0, i2, 0);
        m1 m1Var = (m1) this.f.getLayoutParams();
        int max = Math.max(0, this.f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) m1Var).leftMargin + ((ViewGroup.MarginLayoutParams) m1Var).rightMargin);
        int max2 = Math.max(0, this.f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) m1Var).topMargin + ((ViewGroup.MarginLayoutParams) m1Var).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f.getMeasuredState());
        WeakHashMap weakHashMap = qt1.f501a;
        boolean z = (ys1.g(this) & 256) != 0;
        if (z) {
            measuredHeight = this.c;
            if (this.k && this.f.getTabContainer() != null) {
                measuredHeight += this.c;
            }
        } else {
            measuredHeight = this.f.getVisibility() != 8 ? this.f.getMeasuredHeight() : 0;
        }
        Rect rect = this.p;
        Rect rect2 = this.r;
        rect2.set(rect);
        lx1 lx1Var = this.s;
        this.u = lx1Var;
        if (this.j || z) {
            lv0 b = lv0.b(lx1Var.b(), this.u.d() + measuredHeight, this.u.c(), this.u.a());
            lx1 lx1Var2 = this.u;
            int i3 = Build.VERSION.SDK_INT;
            cx1 bx1Var = i3 >= 30 ? new bx1(lx1Var2) : i3 >= 29 ? new ax1(lx1Var2) : new yw1(lx1Var2);
            bx1Var.g(b);
            this.u = bx1Var.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.u = lx1Var.f364a.l(0, measuredHeight, 0, 0);
        }
        g(this.e, rect2, true);
        if (!this.v.equals(this.u)) {
            lx1 lx1Var3 = this.u;
            this.v = lx1Var3;
            qt1.b(this.e, lx1Var3);
        }
        measureChildWithMargins(this.e, i, 0, i2, 0);
        m1 m1Var2 = (m1) this.e.getLayoutParams();
        int max3 = Math.max(max, this.e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) m1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) m1Var2).rightMargin);
        int max4 = Math.max(max2, this.e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) m1Var2).topMargin + ((ViewGroup.MarginLayoutParams) m1Var2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.e.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.l || !z) {
            return false;
        }
        this.x.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.x.getFinalY() > this.f.getHeight()) {
            h();
            this.B.run();
        } else {
            h();
            this.A.run();
        }
        this.m = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.n + i2;
        this.n = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        mw1 mw1Var;
        cv1 cv1Var;
        this.C.f68a = i;
        this.n = getActionBarHideOffset();
        h();
        l1 l1Var = this.w;
        if (l1Var == null || (cv1Var = (mw1Var = (mw1) l1Var).s) == null) {
            return;
        }
        cv1Var.a();
        mw1Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f.getVisibility() != 0) {
            return false;
        }
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.l || this.m) {
            return;
        }
        if (this.n <= this.f.getHeight()) {
            h();
            postDelayed(this.A, 600L);
        } else {
            h();
            postDelayed(this.B, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.o ^ i;
        this.o = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        l1 l1Var = this.w;
        if (l1Var != null) {
            ((mw1) l1Var).o = !z2;
            if (z || !z2) {
                mw1 mw1Var = (mw1) l1Var;
                if (mw1Var.p) {
                    mw1Var.p = false;
                    mw1Var.u(true);
                }
            } else {
                mw1 mw1Var2 = (mw1) l1Var;
                if (!mw1Var2.p) {
                    mw1Var2.p = true;
                    mw1Var2.u(true);
                }
            }
        }
        if ((i2 & 256) == 0 || this.w == null) {
            return;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ct1.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.d = i;
        l1 l1Var = this.w;
        if (l1Var != null) {
            ((mw1) l1Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        h();
        this.f.setTranslationY(-Math.max(0, Math.min(i, this.f.getHeight())));
    }

    public void setActionBarVisibilityCallback(l1 l1Var) {
        this.w = l1Var;
        if (getWindowToken() != null) {
            ((mw1) this.w).n = this.d;
            int i = this.o;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = qt1.f501a;
                ct1.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.k = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.l) {
            this.l = z;
            if (z) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        fq1 fq1Var = (fq1) this.g;
        fq1Var.d = i != 0 ? q30.V(fq1Var.f160a.getContext(), i) : null;
        fq1Var.c();
    }

    public void setIcon(Drawable drawable) {
        k();
        fq1 fq1Var = (fq1) this.g;
        fq1Var.d = drawable;
        fq1Var.c();
    }

    public void setLogo(int i) {
        k();
        fq1 fq1Var = (fq1) this.g;
        fq1Var.e = i != 0 ? q30.V(fq1Var.f160a.getContext(), i) : null;
        fq1Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.j = z;
        this.i = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // a.r30
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((fq1) this.g).k = callback;
    }

    @Override // a.r30
    public void setWindowTitle(CharSequence charSequence) {
        k();
        fq1 fq1Var = (fq1) this.g;
        if (fq1Var.g) {
            return;
        }
        fq1Var.h = charSequence;
        if ((fq1Var.b & 8) != 0) {
            Toolbar toolbar = fq1Var.f160a;
            toolbar.setTitle(charSequence);
            if (fq1Var.g) {
                qt1.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
