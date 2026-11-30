package androidx.drawerlayout.widget;

import a.dl1;
import a.et1;
import a.ez;
import a.g0;
import a.gz;
import a.hb1;
import a.lv0;
import a.lx1;
import a.nb0;
import a.ob0;
import a.pb0;
import a.qb0;
import a.qt1;
import a.rb0;
import a.sb0;
import a.u41;
import a.ux0;
import a.wt1;
import a.ys1;
import a.zs1;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] E = {R.attr.colorPrimaryDark};
    public static final int[] F = {R.attr.layout_gravity};
    public static final boolean G;
    public static final boolean H;
    public static final boolean I;
    public final ArrayList A;
    public Rect B;
    public Matrix C;
    public final ux0 D;
    public final u41 c;
    public float d;
    public final int e;
    public int f;
    public float g;
    public final Paint h;
    public final wt1 i;
    public final wt1 j;
    public final sb0 k;
    public final sb0 l;
    public int m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public ArrayList u;
    public float v;
    public float w;
    public Drawable x;
    public Object y;
    public boolean z;

    static {
        int i = Build.VERSION.SDK_INT;
        G = true;
        H = true;
        I = i >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.omarea.vtools.R.attr.drawerLayoutStyle);
        this.c = new u41(1);
        this.f = -1728053248;
        this.h = new Paint();
        this.o = true;
        this.p = 3;
        this.q = 3;
        this.r = 3;
        this.s = 3;
        this.D = new ux0(19, this);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.e = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        sb0 sb0Var = new sb0(this, 3);
        this.k = sb0Var;
        sb0 sb0Var2 = new sb0(this, 5);
        this.l = sb0Var2;
        wt1 wt1Var = new wt1(getContext(), this, sb0Var);
        wt1Var.b = (int) (wt1Var.b * 1.0f);
        this.i = wt1Var;
        wt1Var.q = 1;
        wt1Var.n = f2;
        sb0Var.b = wt1Var;
        wt1 wt1Var2 = new wt1(getContext(), this, sb0Var2);
        wt1Var2.b = (int) (1.0f * wt1Var2.b);
        this.j = wt1Var2;
        wt1Var2.q = 2;
        wt1Var2.n = f2;
        sb0Var2.b = wt1Var2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.s(this, 1);
        qt1.o(this, new ob0(this));
        setMotionEventSplittingEnabled(false);
        if (ys1.b(this)) {
            setOnApplyWindowInsetsListener(new nb0());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(E);
            try {
                this.x = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, hb1.f208a, com.omarea.vtools.R.attr.drawerLayoutStyle, 0);
        try {
            if (obtainStyledAttributes2.hasValue(0)) {
                this.d = obtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.d = getResources().getDimension(com.omarea.vtools.R.dimen.def_drawer_elevation);
            }
            obtainStyledAttributes2.recycle();
            this.A = new ArrayList();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public static boolean i(View view) {
        WeakHashMap weakHashMap = qt1.f501a;
        return (ys1.c(view) == 4 || ys1.c(view) == 2) ? false : true;
    }

    public static boolean j(View view) {
        return ((qb0) view.getLayoutParams()).f484a == 0;
    }

    public static boolean k(View view) {
        if (l(view)) {
            return (((qb0) view.getLayoutParams()).d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public static boolean l(View view) {
        int i = ((qb0) view.getLayoutParams()).f484a;
        WeakHashMap weakHashMap = qt1.f501a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, zs1.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i) {
        return (h(view) & i) == i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        boolean z = false;
        while (true) {
            arrayList2 = this.A;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (!l(childAt)) {
                arrayList2.add(childAt);
            } else if (k(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
            i3++;
        }
        if (!z) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList2.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (e() != null || l(view)) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.s(view, 4);
        } else {
            WeakHashMap weakHashMap2 = qt1.f501a;
            ys1.s(view, 1);
        }
        if (G) {
            return;
        }
        qt1.o(view, this.c);
    }

    public final void b(View view) {
        if (!l(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        qb0 qb0Var = (qb0) view.getLayoutParams();
        if (this.o) {
            qb0Var.b = 0.0f;
            qb0Var.d = 0;
        } else {
            qb0Var.d |= 4;
            if (a(view, 3)) {
                this.i.s(view, -view.getWidth(), view.getTop());
            } else {
                this.j.s(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            qb0 qb0Var = (qb0) childAt.getLayoutParams();
            if (l(childAt) && (!z || qb0Var.c)) {
                z2 |= a(childAt, 3) ? this.i.s(childAt, -childAt.getWidth(), childAt.getTop()) : this.j.s(childAt, getWidth(), childAt.getTop());
                qb0Var.c = false;
            }
        }
        sb0 sb0Var = this.k;
        sb0Var.d.removeCallbacks(sb0Var.c);
        sb0 sb0Var2 = this.l;
        sb0Var2.d.removeCallbacks(sb0Var2.c);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof qb0) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((qb0) getChildAt(i).getLayoutParams()).b);
        }
        this.g = f;
        boolean g = this.i.g();
        boolean g2 = this.j.g();
        if (g || g2) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.k(this);
        }
    }

    public final View d(int i) {
        WeakHashMap weakHashMap = qt1.f501a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, zs1.d(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((h(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean dispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.g <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.B == null) {
                this.B = new Rect();
            }
            childAt.getHitRect(this.B);
            if (this.B.contains((int) x, (int) y) && !j(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.C == null) {
                            this.C = new Matrix();
                        }
                        matrix.invert(this.C);
                        obtain.transform(this.C);
                    }
                    dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(obtain);
                    obtain.recycle();
                }
                if (dispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean j2 = j(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (j2) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && l(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f = this.g;
        if (f > 0.0f && j2) {
            int i4 = this.f;
            Paint paint = this.h;
            paint.setColor((((int) ((((-16777216) & i4) >>> 24) * f)) << 24) | (i4 & 16777215));
            canvas.drawRect(i, 0.0f, width, getHeight(), paint);
        }
        return drawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((qb0) childAt.getLayoutParams()).d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (l(childAt)) {
                if (!l(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((qb0) childAt.getLayoutParams()).b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int g(View view) {
        if (!l(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i = ((qb0) view.getLayoutParams()).f484a;
        WeakHashMap weakHashMap = qt1.f501a;
        int d = zs1.d(this);
        if (i == 3) {
            int i2 = this.p;
            if (i2 != 3) {
                return i2;
            }
            int i3 = d == 0 ? this.r : this.s;
            if (i3 != 3) {
                return i3;
            }
        } else if (i == 5) {
            int i4 = this.q;
            if (i4 != 3) {
                return i4;
            }
            int i5 = d == 0 ? this.s : this.r;
            if (i5 != 3) {
                return i5;
            }
        } else if (i == 8388611) {
            int i6 = this.r;
            if (i6 != 3) {
                return i6;
            }
            int i7 = d == 0 ? this.p : this.q;
            if (i7 != 3) {
                return i7;
            }
        } else if (i == 8388613) {
            int i8 = this.s;
            if (i8 != 3) {
                return i8;
            }
            int i9 = d == 0 ? this.q : this.p;
            if (i9 != 3) {
                return i9;
            }
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        qb0 qb0Var = new qb0(-1, -1);
        qb0Var.f484a = 0;
        return qb0Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        qb0 qb0Var = new qb0(context, attributeSet);
        qb0Var.f484a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F);
        qb0Var.f484a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        return qb0Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof qb0) {
            qb0 qb0Var = (qb0) layoutParams;
            qb0 qb0Var2 = new qb0(qb0Var);
            qb0Var2.f484a = 0;
            qb0Var2.f484a = qb0Var.f484a;
            return qb0Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            qb0 qb0Var3 = new qb0((ViewGroup.MarginLayoutParams) layoutParams);
            qb0Var3.f484a = 0;
            return qb0Var3;
        }
        qb0 qb0Var4 = new qb0(layoutParams);
        qb0Var4.f484a = 0;
        return qb0Var4;
    }

    public float getDrawerElevation() {
        if (H) {
            return this.d;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.x;
    }

    public final int h(View view) {
        int i = ((qb0) view.getLayoutParams()).f484a;
        WeakHashMap weakHashMap = qt1.f501a;
        return Gravity.getAbsoluteGravity(i, zs1.d(this));
    }

    public final void m(View view) {
        if (!l(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        qb0 qb0Var = (qb0) view.getLayoutParams();
        if (this.o) {
            qb0Var.b = 1.0f;
            qb0Var.d = 1;
            q(view, true);
            p(view);
        } else {
            qb0Var.d |= 2;
            if (a(view, 3)) {
                this.i.s(view, 0, view.getTop());
            } else {
                this.j.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void n(int i, int i2) {
        View d;
        WeakHashMap weakHashMap = qt1.f501a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, zs1.d(this));
        if (i2 == 3) {
            this.p = i;
        } else if (i2 == 5) {
            this.q = i;
        } else if (i2 == 8388611) {
            this.r = i;
        } else if (i2 == 8388613) {
            this.s = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.i : this.j).a();
        }
        if (i != 1) {
            if (i == 2 && (d = d(absoluteGravity)) != null) {
                m(d);
                return;
            }
            return;
        }
        View d2 = d(absoluteGravity);
        if (d2 != null) {
            b(d2);
        }
    }

    public final void o(View view, float f) {
        int size;
        qb0 qb0Var = (qb0) view.getLayoutParams();
        if (f == qb0Var.b) {
            return;
        }
        qb0Var.b = f;
        if (this.u == null || r2.size() - 1 < 0) {
            return;
        }
        dl1.t(this.u.get(size));
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.z || this.x == null) {
            return;
        }
        Object obj = this.y;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.x.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.x.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 != 3) goto L19;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View h;
        int actionMasked = motionEvent.getActionMasked();
        wt1 wt1Var = this.i;
        boolean r = wt1Var.r(motionEvent) | this.j.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int length = wt1Var.d.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if ((wt1Var.k & (1 << i)) != 0) {
                            float f = wt1Var.f[i] - wt1Var.d[i];
                            float f2 = wt1Var.g[i] - wt1Var.e[i];
                            float f3 = (f2 * f2) + (f * f);
                            int i2 = wt1Var.b;
                            if (f3 > i2 * i2) {
                                sb0 sb0Var = this.k;
                                sb0Var.d.removeCallbacks(sb0Var.c);
                                sb0 sb0Var2 = this.l;
                                sb0Var2.d.removeCallbacks(sb0Var2.c);
                                break;
                            }
                        }
                        i++;
                    }
                }
                z = false;
            }
            c(true);
            this.t = false;
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.v = x;
            this.w = y;
            z = this.g > 0.0f && (h = wt1Var.h((int) x, (int) y)) != null && j(h);
            this.t = false;
        }
        if (r || z) {
            return true;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (((qb0) getChildAt(i3).getLayoutParams()).c) {
                return true;
            }
        }
        return this.t;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || f() == null) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View f = f();
        if (f != null && g(f) == 0) {
            c(false);
        }
        return f != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        boolean z2 = true;
        this.n = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                qb0 qb0Var = (qb0) childAt.getLayoutParams();
                if (j(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) qb0Var).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) qb0Var).topMargin, childAt.getMeasuredWidth() + i8, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) qb0Var).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (qb0Var.b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i6 - r11) / f3;
                        i5 = i6 - ((int) (qb0Var.b * f3));
                    }
                    boolean z3 = f != qb0Var.b ? z2 : false;
                    int i9 = qb0Var.f484a & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        int i12 = ((ViewGroup.MarginLayoutParams) qb0Var).topMargin;
                        if (i11 < i12) {
                            i11 = i12;
                        } else {
                            int i13 = i11 + measuredHeight;
                            int i14 = i10 - ((ViewGroup.MarginLayoutParams) qb0Var).bottomMargin;
                            if (i13 > i14) {
                                i11 = i14 - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        int i15 = ((ViewGroup.MarginLayoutParams) qb0Var).topMargin;
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight + i15);
                    } else {
                        int i16 = i4 - i2;
                        childAt.layout(i5, (i16 - ((ViewGroup.MarginLayoutParams) qb0Var).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i16 - ((ViewGroup.MarginLayoutParams) qb0Var).bottomMargin);
                    }
                    if (z3) {
                        o(childAt, f);
                    }
                    int i17 = qb0Var.b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i17) {
                        childAt.setVisibility(i17);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (I && (rootWindowInsets = getRootWindowInsets()) != null) {
            lv0 i18 = lx1.h(null, rootWindowInsets).f364a.i();
            wt1 wt1Var = this.i;
            wt1Var.o = Math.max(wt1Var.p, i18.f361a);
            wt1 wt1Var2 = this.j;
            wt1Var2.o = Math.max(wt1Var2.p, i18.c);
        }
        this.n = false;
        this.o = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        int childCount;
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.y != null) {
            WeakHashMap weakHashMap = qt1.f501a;
            if (ys1.b(this)) {
                z = true;
                WeakHashMap weakHashMap2 = qt1.f501a;
                int d = zs1.d(this);
                childCount = getChildCount();
                boolean z2 = false;
                boolean z3 = false;
                for (i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() != 8) {
                        qb0 qb0Var = (qb0) childAt.getLayoutParams();
                        if (z) {
                            int absoluteGravity = Gravity.getAbsoluteGravity(qb0Var.f484a, d);
                            if (ys1.b(childAt)) {
                                WindowInsets windowInsets = (WindowInsets) this.y;
                                if (absoluteGravity == 3) {
                                    windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                                } else if (absoluteGravity == 5) {
                                    windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                                }
                                childAt.dispatchApplyWindowInsets(windowInsets);
                            } else {
                                WindowInsets windowInsets2 = (WindowInsets) this.y;
                                if (absoluteGravity == 3) {
                                    windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), 0, windowInsets2.getSystemWindowInsetBottom());
                                } else if (absoluteGravity == 5) {
                                    windowInsets2 = windowInsets2.replaceSystemWindowInsets(0, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                                }
                                ((ViewGroup.MarginLayoutParams) qb0Var).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                                ((ViewGroup.MarginLayoutParams) qb0Var).topMargin = windowInsets2.getSystemWindowInsetTop();
                                ((ViewGroup.MarginLayoutParams) qb0Var).rightMargin = windowInsets2.getSystemWindowInsetRight();
                                ((ViewGroup.MarginLayoutParams) qb0Var).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                            }
                        }
                        if (j(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) qb0Var).leftMargin) - ((ViewGroup.MarginLayoutParams) qb0Var).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) qb0Var).topMargin) - ((ViewGroup.MarginLayoutParams) qb0Var).bottomMargin, 1073741824));
                        } else {
                            if (!l(childAt)) {
                                throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                            }
                            if (H) {
                                float i4 = et1.i(childAt);
                                float f = this.d;
                                if (i4 != f) {
                                    et1.s(childAt, f);
                                }
                            }
                            int h = h(childAt);
                            int i5 = h & 7;
                            boolean z4 = i5 == 3;
                            if ((z4 && z2) || (!z4 && z3)) {
                                throw new IllegalStateException(dl1.k(new StringBuilder("Child drawer has absolute gravity "), (h & 3) != 3 ? (h & 5) == 5 ? "RIGHT" : Integer.toHexString(i5) : "LEFT", " but this DrawerLayout already has a drawer view along that edge"));
                            }
                            if (z4) {
                                z2 = true;
                            } else {
                                z3 = true;
                            }
                            childAt.measure(ViewGroup.getChildMeasureSpec(i, this.e + ((ViewGroup.MarginLayoutParams) qb0Var).leftMargin + ((ViewGroup.MarginLayoutParams) qb0Var).rightMargin, ((ViewGroup.MarginLayoutParams) qb0Var).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) qb0Var).topMargin + ((ViewGroup.MarginLayoutParams) qb0Var).bottomMargin, ((ViewGroup.MarginLayoutParams) qb0Var).height));
                        }
                    }
                }
            }
        }
        z = false;
        WeakHashMap weakHashMap22 = qt1.f501a;
        int d2 = zs1.d(this);
        childCount = getChildCount();
        boolean z22 = false;
        boolean z32 = false;
        while (i3 < childCount) {
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View d;
        if (!(parcelable instanceof rb0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        rb0 rb0Var = (rb0) parcelable;
        super.onRestoreInstanceState(rb0Var.c);
        int i = rb0Var.e;
        if (i != 0 && (d = d(i)) != null) {
            m(d);
        }
        int i2 = rb0Var.f;
        if (i2 != 3) {
            n(i2, 3);
        }
        int i3 = rb0Var.g;
        if (i3 != 3) {
            n(i3, 5);
        }
        int i4 = rb0Var.h;
        if (i4 != 3) {
            n(i4, 8388611);
        }
        int i5 = rb0Var.i;
        if (i5 != 3) {
            n(i5, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (H) {
            return;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        zs1.d(this);
        zs1.d(this);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        rb0 rb0Var = new rb0(super.onSaveInstanceState());
        rb0Var.e = 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            qb0 qb0Var = (qb0) getChildAt(i).getLayoutParams();
            int i2 = qb0Var.d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                rb0Var.e = qb0Var.f484a;
                break;
            }
        }
        rb0Var.f = this.p;
        rb0Var.g = this.q;
        rb0Var.h = this.r;
        rb0Var.i = this.s;
        return rb0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (g(r7) != 2) goto L20;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wt1 wt1Var = this.i;
        wt1Var.k(motionEvent);
        this.j.k(motionEvent);
        int action = motionEvent.getAction() & 255;
        boolean z = false;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.v = x;
            this.w = y;
            this.t = false;
        } else if (action == 1) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            View h = wt1Var.h((int) x2, (int) y2);
            if (h != null && j(h)) {
                float f = x2 - this.v;
                float f2 = y2 - this.w;
                int i = wt1Var.b;
                if ((f2 * f2) + (f * f) < i * i) {
                    View e = e();
                    if (e != null) {
                    }
                }
            }
            z = true;
            c(z);
        } else if (action == 3) {
            c(true);
            this.t = false;
        }
        return true;
    }

    public final void p(View view) {
        g0 g0Var = g0.l;
        qt1.l(view, g0Var.a());
        qt1.i(view, 0);
        if (!k(view) || g(view) == 2) {
            return;
        }
        qt1.m(view, g0Var, this.D);
    }

    public final void q(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || l(childAt)) && !(z && childAt == view)) {
                WeakHashMap weakHashMap = qt1.f501a;
                ys1.s(childAt, 4);
            } else {
                WeakHashMap weakHashMap2 = qt1.f501a;
                ys1.s(childAt, 1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.d = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (l(childAt)) {
                float f2 = this.d;
                WeakHashMap weakHashMap = qt1.f501a;
                et1.s(childAt, f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(pb0 pb0Var) {
        if (pb0Var != null) {
            if (this.u == null) {
                this.u = new ArrayList();
            }
            this.u.add(pb0Var);
        }
    }

    public void setDrawerLockMode(int i) {
        n(i, 3);
        n(i, 5);
    }

    public void setScrimColor(int i) {
        this.f = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        Drawable drawable;
        if (i != 0) {
            Context context = getContext();
            Object obj = gz.f201a;
            drawable = ez.b(context, i);
        } else {
            drawable = null;
        }
        this.x = drawable;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.x = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.x = new ColorDrawable(i);
        invalidate();
    }
}
