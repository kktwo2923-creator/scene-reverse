package androidx.recyclerview.widget;

import a.ac1;
import a.aw0;
import a.bc1;
import a.cc1;
import a.dl1;
import a.du1;
import a.et1;
import a.eu1;
import a.fc1;
import a.g40;
import a.gc1;
import a.hc1;
import a.ht1;
import a.ic1;
import a.jb1;
import a.jc1;
import a.kc1;
import a.lc1;
import a.lq1;
import a.mc1;
import a.mq1;
import a.n61;
import a.nc1;
import a.oc1;
import a.of;
import a.p81;
import a.q30;
import a.qc1;
import a.qt1;
import a.r01;
import a.rc1;
import a.rf0;
import a.sc1;
import a.sk1;
import a.st1;
import a.tc1;
import a.u61;
import a.ub1;
import a.uc1;
import a.ut1;
import a.v61;
import a.vb1;
import a.vc1;
import a.wb1;
import a.wy0;
import a.x;
import a.xc1;
import a.xj;
import a.xk1;
import a.xs0;
import a.xv;
import a.y41;
import a.yb1;
import a.yj;
import a.ys1;
import a.yt1;
import a.z41;
import a.zb1;
import a.zs0;
import a.zs1;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements y41 {
    public static boolean D0 = false;
    public static boolean E0 = false;
    public static final int[] F0 = {R.attr.nestedScrollingEnabled};
    public static final float G0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean H0 = true;
    public static final boolean I0 = true;
    public static final boolean J0 = true;
    public static final Class[] K0;
    public static final ut1 L0;
    public static final sc1 M0;
    public boolean A;
    public int A0;
    public int B;
    public int B0;
    public boolean C;
    public final vb1 C0;
    public final AccessibilityManager D;
    public ArrayList E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public zb1 J;
    public EdgeEffect K;
    public EdgeEffect L;
    public EdgeEffect M;
    public EdgeEffect N;
    public bc1 O;
    public int P;
    public int Q;
    public VelocityTracker R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public gc1 a0;
    public final int b0;
    public final float c;
    public final int c0;
    public final nc1 d;
    public final float d0;
    public final lc1 e;
    public final float e0;
    public oc1 f;
    public boolean f0;
    public final yj g;
    public final uc1 g0;
    public final xv h;
    public zs0 h0;
    public final eu1 i;
    public final xs0 i0;
    public boolean j;
    public final rc1 j0;
    public final ub1 k;
    public ic1 k0;
    public final Rect l;
    public ArrayList l0;
    public final Rect m;
    public boolean m0;
    public final RectF n;
    public boolean n0;
    public wb1 o;
    public final vb1 o0;
    public a p;
    public boolean p0;
    public final ArrayList q;
    public xc1 q0;
    public final ArrayList r;
    public yb1 r0;
    public final ArrayList s;
    public final int[] s0;
    public hc1 t;
    public z41 t0;
    public boolean u;
    public final int[] u0;
    public boolean v;
    public final int[] v0;
    public boolean w;
    public final int[] w0;
    public int x;
    public final ArrayList x0;
    public boolean y;
    public final ub1 y0;
    public boolean z;
    public boolean z0;

    static {
        Class cls = Integer.TYPE;
        K0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        L0 = new ut1(3);
        M0 = new sc1();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.omarea.vtools.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        char c;
        boolean z;
        Constructor constructor;
        Object[] objArr;
        this.d = new nc1(this);
        this.e = new lc1(this);
        this.i = new eu1(0);
        this.k = new ub1(this, 0);
        this.l = new Rect();
        this.m = new Rect();
        this.n = new RectF();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = 0;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        this.J = M0;
        g40 g40Var = new g40();
        g40Var.f45a = null;
        g40Var.b = new ArrayList();
        g40Var.c = 120L;
        g40Var.d = 120L;
        g40Var.e = 250L;
        g40Var.f = 250L;
        int i3 = 1;
        g40Var.g = true;
        g40Var.h = new ArrayList();
        g40Var.i = new ArrayList();
        g40Var.j = new ArrayList();
        g40Var.k = new ArrayList();
        g40Var.l = new ArrayList();
        g40Var.m = new ArrayList();
        g40Var.n = new ArrayList();
        g40Var.o = new ArrayList();
        g40Var.p = new ArrayList();
        g40Var.q = new ArrayList();
        g40Var.r = new ArrayList();
        this.O = g40Var;
        this.P = 0;
        this.Q = -1;
        this.d0 = Float.MIN_VALUE;
        this.e0 = Float.MIN_VALUE;
        this.f0 = true;
        this.g0 = new uc1(this);
        this.i0 = J0 ? new xs0() : null;
        rc1 rc1Var = new rc1();
        rc1Var.f507a = -1;
        rc1Var.b = 0;
        rc1Var.c = 0;
        rc1Var.d = 1;
        rc1Var.e = 0;
        rc1Var.f = false;
        rc1Var.g = false;
        rc1Var.h = false;
        rc1Var.i = false;
        rc1Var.j = false;
        rc1Var.k = false;
        this.j0 = rc1Var;
        this.m0 = false;
        this.n0 = false;
        vb1 vb1Var = new vb1(this);
        this.o0 = vb1Var;
        this.p0 = false;
        this.s0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new int[2];
        this.w0 = new int[2];
        this.x0 = new ArrayList();
        this.y0 = new ub1(this, i3);
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = new vb1(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.W = viewConfiguration.getScaledTouchSlop();
        this.d0 = st1.a(viewConfiguration);
        this.e0 = st1.b(viewConfiguration);
        this.b0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.c = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.O.f45a = vb1Var;
        this.g = new yj(new vb1(this));
        this.h = new xv(new vb1(this));
        WeakHashMap weakHashMap = qt1.f501a;
        if (ht1.b(this) == 0) {
            ht1.l(this, 8);
        }
        if (ys1.c(this) == 0) {
            ys1.s(this, 1);
        }
        this.D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new xc1(this));
        int[] iArr = jb1.f276a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        qt1.n(this, context, iArr, attributeSet, obtainStyledAttributes, i);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.j = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(dl1.e(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            i2 = 4;
            c = 2;
            new rf0(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.omarea.vtools.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.omarea.vtools.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.omarea.vtools.R.dimen.fastscroll_margin));
        } else {
            i2 = 4;
            c = 2;
        }
        obtainStyledAttributes.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                try {
                    Class<? extends U> asSubclass = Class.forName(trim, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(a.class);
                    try {
                        constructor = asSubclass.getConstructor(K0);
                        Object[] objArr2 = new Object[i2];
                        objArr2[0] = context;
                        z = true;
                        try {
                            objArr2[1] = attributeSet;
                            objArr2[c] = Integer.valueOf(i);
                            objArr2[3] = 0;
                            objArr = objArr2;
                        } catch (NoSuchMethodException e) {
                            e = e;
                            NoSuchMethodException noSuchMethodException = e;
                            try {
                                constructor = asSubclass.getConstructor(new Class[0]);
                                objArr = null;
                                constructor.setAccessible(z);
                                setLayoutManager((a) constructor.newInstance(objArr));
                                int[] iArr2 = F0;
                                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
                                qt1.n(this, context, iArr2, attributeSet, obtainStyledAttributes2, i);
                                boolean z2 = obtainStyledAttributes2.getBoolean(0, z);
                                obtainStyledAttributes2.recycle();
                                setNestedScrollingEnabled(z2);
                                setTag(com.omarea.vtools.R.id.is_pooling_container_tag, Boolean.TRUE);
                            } catch (NoSuchMethodException e2) {
                                e2.initCause(noSuchMethodException);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + trim, e2);
                            }
                        }
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        z = true;
                    }
                    constructor.setAccessible(z);
                    setLayoutManager((a) constructor.newInstance(objArr));
                    int[] iArr22 = F0;
                    TypedArray obtainStyledAttributes22 = context.obtainStyledAttributes(attributeSet, iArr22, i, 0);
                    qt1.n(this, context, iArr22, attributeSet, obtainStyledAttributes22, i);
                    boolean z22 = obtainStyledAttributes22.getBoolean(0, z);
                    obtainStyledAttributes22.recycle();
                    setNestedScrollingEnabled(z22);
                    setTag(com.omarea.vtools.R.id.is_pooling_container_tag, Boolean.TRUE);
                } catch (ClassCastException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + trim, e4);
                } catch (ClassNotFoundException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + trim, e5);
                } catch (IllegalAccessException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + trim, e6);
                } catch (InstantiationException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + trim, e7);
                } catch (InvocationTargetException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + trim, e8);
                }
            }
        }
        z = true;
        int[] iArr222 = F0;
        TypedArray obtainStyledAttributes222 = context.obtainStyledAttributes(attributeSet, iArr222, i, 0);
        qt1.n(this, context, iArr222, attributeSet, obtainStyledAttributes222, i);
        boolean z222 = obtainStyledAttributes222.getBoolean(0, z);
        obtainStyledAttributes222.recycle();
        setNestedScrollingEnabled(z222);
        setTag(com.omarea.vtools.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public static RecyclerView I(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView I = I(viewGroup.getChildAt(i));
            if (I != null) {
                return I;
            }
        }
        return null;
    }

    public static vc1 N(View view) {
        if (view == null) {
            return null;
        }
        return ((fc1) view.getLayoutParams()).c;
    }

    private z41 getScrollingChildHelper() {
        if (this.t0 == null) {
            this.t0 = new z41(this);
        }
        return this.t0;
    }

    public static void l(vc1 vc1Var) {
        WeakReference weakReference = vc1Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == vc1Var.f642a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            vc1Var.b = null;
        }
    }

    public static int o(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && q30.U(edgeEffect) != 0.0f) {
            int round = Math.round(q30.X0(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (round != i) {
                edgeEffect.finish();
            }
            return i - round;
        }
        if (i >= 0 || edgeEffect2 == null || q30.U(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int round2 = Math.round(q30.X0(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (round2 != i) {
            edgeEffect2.finish();
        }
        return i - round2;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        D0 = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        E0 = z;
    }

    public final void A() {
        if (this.M != null) {
            return;
        }
        ((sc1) this.J).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.M = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void B() {
        if (this.L != null) {
            return;
        }
        ((sc1) this.J).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String C() {
        return " " + super.toString() + ", adapter:" + this.o + ", layout:" + this.p + ", context:" + getContext();
    }

    public final void D(rc1 rc1Var) {
        if (getScrollState() != 2) {
            rc1Var.getClass();
            return;
        }
        OverScroller overScroller = this.g0.e;
        overScroller.getFinalX();
        overScroller.getCurrX();
        rc1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View E(float f, float f2) {
        for (int e = this.h.e() - 1; e >= 0; e--) {
            View d = this.h.d(e);
            float translationX = d.getTranslationX();
            float translationY = d.getTranslationY();
            if (f >= d.getLeft() + translationX && f <= d.getRight() + translationX && f2 >= d.getTop() + translationY && f2 <= d.getBottom() + translationY) {
                return d;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View F(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    public final boolean G(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hc1 hc1Var = (hc1) arrayList.get(i);
            if (hc1Var.a(this, motionEvent) && action != 3) {
                this.t = hc1Var;
                return true;
            }
        }
        return false;
    }

    public final void H(int[] iArr) {
        int e = this.h.e();
        if (e == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < e; i3++) {
            vc1 N = N(this.h.d(i3));
            if (!N.s()) {
                int e2 = N.e();
                if (e2 < i) {
                    i = e2;
                }
                if (e2 > i2) {
                    i2 = e2;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final vc1 J(int i) {
        vc1 vc1Var = null;
        if (this.F) {
            return null;
        }
        int h = this.h.h();
        for (int i2 = 0; i2 < h; i2++) {
            vc1 N = N(this.h.g(i2));
            if (N != null && !N.l() && K(N) == i) {
                if (!this.h.j(N.f642a)) {
                    return N;
                }
                vc1Var = N;
            }
        }
        return vc1Var;
    }

    public final int K(vc1 vc1Var) {
        if (vc1Var.g(524) || !vc1Var.i()) {
            return -1;
        }
        yj yjVar = this.g;
        int i = vc1Var.c;
        ArrayList arrayList = yjVar.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            xj xjVar = (xj) arrayList.get(i2);
            int i3 = xjVar.f714a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = xjVar.b;
                    if (i4 <= i) {
                        int i5 = xjVar.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = xjVar.b;
                    if (i6 == i) {
                        i = xjVar.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (xjVar.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (xjVar.b <= i) {
                i += xjVar.d;
            }
        }
        return i;
    }

    public final long L(vc1 vc1Var) {
        return this.o.d ? vc1Var.e : vc1Var.c;
    }

    public final vc1 M(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return N(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect O(View view) {
        fc1 fc1Var = (fc1) view.getLayoutParams();
        boolean z = fc1Var.e;
        Rect rect = fc1Var.d;
        if (!z) {
            return rect;
        }
        if (this.j0.g && (fc1Var.c.o() || fc1Var.c.j())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.l;
            rect2.set(0, 0, 0, 0);
            ((cc1) arrayList.get(i)).d(rect2, view);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        fc1Var.e = false;
        return rect;
    }

    public final boolean P() {
        return !this.w || this.F || this.g.g();
    }

    public final boolean Q() {
        return this.H > 0;
    }

    public final void R(int i) {
        if (this.p == null) {
            return;
        }
        setScrollState(2);
        this.p.z0(i);
        awakenScrollBars();
    }

    public final void S() {
        int h = this.h.h();
        for (int i = 0; i < h; i++) {
            ((fc1) this.h.g(i).getLayoutParams()).e = true;
        }
        ArrayList arrayList = this.e.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fc1 fc1Var = (fc1) ((vc1) arrayList.get(i2)).f642a.getLayoutParams();
            if (fc1Var != null) {
                fc1Var.e = true;
            }
        }
    }

    public final void T(int i, int i2, boolean z) {
        int i3 = i + i2;
        int h = this.h.h();
        for (int i4 = 0; i4 < h; i4++) {
            vc1 N = N(this.h.g(i4));
            if (N != null && !N.s()) {
                int i5 = N.c;
                rc1 rc1Var = this.j0;
                if (i5 >= i3) {
                    if (E0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + N + " now at position " + (N.c - i2));
                    }
                    N.p(-i2, z);
                    rc1Var.f = true;
                } else if (i5 >= i) {
                    if (E0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + N + " now REMOVED");
                    }
                    N.b(8);
                    N.p(-i2, z);
                    N.c = i - 1;
                    rc1Var.f = true;
                }
            }
        }
        lc1 lc1Var = this.e;
        ArrayList arrayList = lc1Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vc1 vc1Var = (vc1) arrayList.get(size);
            if (vc1Var != null) {
                int i6 = vc1Var.c;
                if (i6 >= i3) {
                    if (E0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + vc1Var + " now at position " + (vc1Var.c - i2));
                    }
                    vc1Var.p(-i2, z);
                } else if (i6 >= i) {
                    vc1Var.b(8);
                    lc1Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void U() {
        this.H++;
    }

    public final void V(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.H - 1;
        this.H = i2;
        if (i2 < 1) {
            if (D0 && i2 < 0) {
                throw new IllegalStateException(dl1.e(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.H = 0;
            if (z) {
                int i3 = this.B;
                this.B = 0;
                if (i3 != 0 && (accessibilityManager = this.D) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    x.b(obtain, i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.x0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    vc1 vc1Var = (vc1) arrayList.get(size);
                    if (vc1Var.f642a.getParent() == this && !vc1Var.s() && (i = vc1Var.q) != -1) {
                        WeakHashMap weakHashMap = qt1.f501a;
                        ys1.s(vc1Var.f642a, i);
                        vc1Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void W(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Q) {
            int i = actionIndex == 0 ? 1 : 0;
            this.Q = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.U = x;
            this.S = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.V = y;
            this.T = y;
        }
    }

    public final void X() {
        if (this.p0 || !this.u) {
            return;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.m(this, this.y0);
        this.p0 = true;
    }

    public final void Y() {
        boolean z;
        boolean z2 = false;
        if (this.F) {
            yj yjVar = this.g;
            yjVar.l(yjVar.b);
            yjVar.l(yjVar.c);
            yjVar.f = 0;
            if (this.G) {
                this.p.i0();
            }
        }
        if (this.O == null || !this.p.L0()) {
            this.g.c();
        } else {
            this.g.j();
        }
        boolean z3 = this.m0 || this.n0;
        boolean z4 = this.w && this.O != null && ((z = this.F) || z3 || this.p.h) && (!z || this.o.d);
        rc1 rc1Var = this.j0;
        rc1Var.j = z4;
        if (z4 && z3 && !this.F && this.O != null && this.p.L0()) {
            z2 = true;
        }
        rc1Var.k = z2;
    }

    public final void Z(boolean z) {
        this.G = z | this.G;
        this.F = true;
        int h = this.h.h();
        for (int i = 0; i < h; i++) {
            vc1 N = N(this.h.g(i));
            if (N != null && !N.s()) {
                N.b(6);
            }
        }
        S();
        lc1 lc1Var = this.e;
        ArrayList arrayList = lc1Var.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vc1 vc1Var = (vc1) arrayList.get(i2);
            if (vc1Var != null) {
                vc1Var.b(6);
                vc1Var.a(null);
            }
        }
        wb1 wb1Var = lc1Var.h.o;
        if (wb1Var == null || !wb1Var.d) {
            lc1Var.f();
        }
    }

    public final void a0(vc1 vc1Var, ac1 ac1Var) {
        vc1Var.j &= -8193;
        boolean z = this.j0.h;
        eu1 eu1Var = this.i;
        if (z && vc1Var.o() && !vc1Var.l() && !vc1Var.s()) {
            ((r01) eu1Var.c).e(L(vc1Var), vc1Var);
        }
        eu1Var.c(vc1Var, ac1Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final int b0(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.K;
        float f2 = 0.0f;
        if (edgeEffect == null || q30.U(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.M;
            if (edgeEffect2 != null && q30.U(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.M.onRelease();
                } else {
                    float X0 = q30.X0(this.M, width, height);
                    if (q30.U(this.M) == 0.0f) {
                        this.M.onRelease();
                    }
                    f2 = X0;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.K.onRelease();
            } else {
                float f3 = -q30.X0(this.K, -width, 1.0f - height);
                if (q30.U(this.K) == 0.0f) {
                    this.K.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    public final int c0(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.L;
        float f2 = 0.0f;
        if (edgeEffect == null || q30.U(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.N;
            if (edgeEffect2 != null && q30.U(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.N.onRelease();
                } else {
                    float X0 = q30.X0(this.N, height, 1.0f - width);
                    if (q30.U(this.N) == 0.0f) {
                        this.N.onRelease();
                    }
                    f2 = X0;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.L.onRelease();
            } else {
                float f3 = -q30.X0(this.L, -height, width);
                if (q30.U(this.L) == 0.0f) {
                    this.L.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof fc1) && this.p.q((fc1) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        a aVar = this.p;
        if (aVar != null && aVar.o()) {
            return this.p.u(this.j0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        a aVar = this.p;
        if (aVar != null && aVar.o()) {
            return this.p.v(this.j0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        a aVar = this.p;
        if (aVar != null && aVar.o()) {
            return this.p.w(this.j0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        a aVar = this.p;
        if (aVar != null && aVar.p()) {
            return this.p.x(this.j0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        a aVar = this.p;
        if (aVar != null && aVar.p()) {
            return this.p.y(this.j0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        a aVar = this.p;
        if (aVar != null && aVar.p()) {
            return this.p.z(this.j0);
        }
        return 0;
    }

    public final void d0(cc1 cc1Var) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.m("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.r;
        arrayList.remove(cc1Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        S();
        requestLayout();
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().e(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((cc1) arrayList.get(i)).f(canvas, this, this.j0);
        }
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.j ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.K;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.j) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.L;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.M;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.j ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.M;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.N;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.j) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.N;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if ((z || this.O == null || arrayList.size() <= 0 || !this.O.f()) && !z) {
            return;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.k(this);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.l;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof fc1) {
            fc1 fc1Var = (fc1) layoutParams;
            if (!fc1Var.e) {
                int i = rect.left;
                Rect rect2 = fc1Var.d;
                rect.left = i - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.p.w0(this, view, this.l, !this.w, view2 == null);
    }

    public final void f0() {
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z = false;
        o0(0);
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.K.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.M;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.M.isFinished();
        }
        EdgeEffect edgeEffect4 = this.N;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.N.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.k(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i) {
        View view2;
        int i2;
        char c;
        boolean z;
        this.p.getClass();
        boolean z2 = (this.o == null || this.p == null || Q() || this.z) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        rc1 rc1Var = this.j0;
        lc1 lc1Var = this.e;
        if (z2 && (i == 2 || i == 1)) {
            if (this.p.p()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? 130 : 33) == null) {
                    z = true;
                    if (!z && this.p.o()) {
                        z = focusFinder.findNextFocus(this, view, !((this.p.P() != 1) ^ (i != 2)) ? 66 : 17) != null;
                    }
                    if (z) {
                        p();
                        if (F(view) == null) {
                            return null;
                        }
                        m0();
                        this.p.c0(view, i, lc1Var, rc1Var);
                        n0(false);
                    }
                    view2 = focusFinder.findNextFocus(this, view, i);
                }
            }
            z = false;
            if (!z) {
                if (focusFinder.findNextFocus(this, view, !((this.p.P() != 1) ^ (i != 2)) ? 66 : 17) != null) {
                }
            }
            if (z) {
            }
            view2 = focusFinder.findNextFocus(this, view, i);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i);
            if (findNextFocus == null && z2) {
                p();
                if (F(view) == null) {
                    return null;
                }
                m0();
                view2 = this.p.c0(view, i, lc1Var, rc1Var);
                n0(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 != null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            e0(view2, null);
            return view;
        }
        if (view2 != null && view2 != this && view2 != view && F(view2) != null) {
            if (view == null || F(view) == null) {
                return view2;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.l;
            rect.set(0, 0, width, height);
            int width2 = view2.getWidth();
            int height2 = view2.getHeight();
            Rect rect2 = this.m;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(view2, rect2);
            int i3 = this.p.P() == 1 ? -1 : 1;
            int i4 = rect.left;
            int i5 = rect2.left;
            if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
                i2 = 1;
            } else {
                int i6 = rect.right;
                int i7 = rect2.right;
                i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
            }
            int i8 = rect.top;
            int i9 = rect2.top;
            if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
                c = 1;
            } else {
                int i10 = rect.bottom;
                int i11 = rect2.bottom;
                c = ((i10 > i11 || i8 >= i11) && i8 > i9) ? (char) 65535 : (char) 0;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 17) {
                        if (i != 33) {
                            if (i != 66) {
                                if (i != 130) {
                                    StringBuilder sb = new StringBuilder("Invalid direction: ");
                                    sb.append(i);
                                    throw new IllegalArgumentException(dl1.e(this, sb));
                                }
                                if (c > 0) {
                                    return view2;
                                }
                            } else if (i2 > 0) {
                                return view2;
                            }
                        } else if (c < 0) {
                            return view2;
                        }
                    } else if (i2 < 0) {
                        return view2;
                    }
                } else {
                    if (c > 0) {
                        return view2;
                    }
                    if (c == 0 && i2 * i3 > 0) {
                        return view2;
                    }
                }
            } else {
                if (c < 0) {
                    return view2;
                }
                if (c == 0 && i2 * i3 < 0) {
                    return view2;
                }
            }
        }
        return super.focusSearch(view, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x010b, code lost:
    
        if (r3 == 0.0f) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g0(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        p();
        wb1 wb1Var = this.o;
        int[] iArr = this.w0;
        if (wb1Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            h0(i, i2, iArr);
            int i8 = iArr[0];
            int i9 = iArr[1];
            i4 = i8;
            i5 = i9;
            i6 = i - i8;
            i7 = i2 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.r.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        w(i4, i5, i6, i7, this.u0, i3, iArr);
        int i10 = iArr[0];
        int i11 = i6 - i10;
        int i12 = iArr[1];
        int i13 = i7 - i12;
        boolean z2 = (i10 == 0 && i12 == 0) ? false : true;
        int i14 = this.U;
        int[] iArr2 = this.u0;
        int i15 = iArr2[0];
        this.U = i14 - i15;
        int i16 = this.V;
        int i17 = iArr2[1];
        this.V = i16 - i17;
        int[] iArr3 = this.v0;
        iArr3[0] = iArr3[0] + i15;
        iArr3[1] = iArr3[1] + i17;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x = motionEvent.getX();
                float f = i11;
                float y = motionEvent.getY();
                float f2 = i13;
                if (f < 0.0f) {
                    z();
                    q30.X0(this.K, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else if (f > 0.0f) {
                    A();
                    q30.X0(this.M, f / getWidth(), y / getHeight());
                } else {
                    z = false;
                    if (f2 >= 0.0f) {
                        B();
                        q30.X0(this.L, (-f2) / getHeight(), x / getWidth());
                    } else if (f2 > 0.0f) {
                        y();
                        q30.X0(this.N, f2 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (!z) {
                        if (f == 0.0f) {
                        }
                    }
                    WeakHashMap weakHashMap = qt1.f501a;
                    ys1.k(this);
                }
                z = true;
                if (f2 >= 0.0f) {
                }
                WeakHashMap weakHashMap2 = qt1.f501a;
                ys1.k(this);
            }
            n(i, i2);
        }
        if (i4 != 0 || i5 != 0) {
            x(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i4 == 0 && i5 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        a aVar = this.p;
        if (aVar != null) {
            return aVar.C();
        }
        throw new IllegalStateException(dl1.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        a aVar = this.p;
        if (aVar != null) {
            return aVar.D(getContext(), attributeSet);
        }
        throw new IllegalStateException(dl1.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a aVar = this.p;
        if (aVar != null) {
            return aVar.E(layoutParams);
        }
        throw new IllegalStateException(dl1.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public wb1 getAdapter() {
        return this.o;
    }

    @Override // android.view.View
    public int getBaseline() {
        a aVar = this.p;
        if (aVar == null) {
            return super.getBaseline();
        }
        aVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        yb1 yb1Var = this.r0;
        if (yb1Var == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        aw0 aw0Var = (aw0) ((of) yb1Var).c;
        View view = aw0Var.v;
        if (view == null) {
            return i2;
        }
        int i3 = aw0Var.w;
        if (i3 == -1) {
            i3 = aw0Var.q.indexOfChild(view);
            aw0Var.w = i3;
        }
        return i2 == i + (-1) ? i3 : i2 < i3 ? i2 : i2 + 1;
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.j;
    }

    public xc1 getCompatAccessibilityDelegate() {
        return this.q0;
    }

    public zb1 getEdgeEffectFactory() {
        return this.J;
    }

    public bc1 getItemAnimator() {
        return this.O;
    }

    public int getItemDecorationCount() {
        return this.r.size();
    }

    public a getLayoutManager() {
        return this.p;
    }

    public int getMaxFlingVelocity() {
        return this.c0;
    }

    public int getMinFlingVelocity() {
        return this.b0;
    }

    public long getNanoTime() {
        if (J0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public gc1 getOnFlingListener() {
        return this.a0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f0;
    }

    public kc1 getRecycledViewPool() {
        return this.e.c();
    }

    public int getScrollState() {
        return this.P;
    }

    public final void h(vc1 vc1Var) {
        View view = vc1Var.f642a;
        boolean z = view.getParent() == this;
        this.e.l(M(view));
        if (vc1Var.n()) {
            this.h.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.h.a(view, -1, true);
            return;
        }
        xv xvVar = this.h;
        int indexOfChild = xvVar.f727a.f641a.indexOfChild(view);
        if (indexOfChild >= 0) {
            xvVar.b.h(indexOfChild);
            xvVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void h0(int i, int i2, int[] iArr) {
        vc1 vc1Var;
        m0();
        U();
        int i3 = mq1.f386a;
        lq1.a("RV Scroll");
        rc1 rc1Var = this.j0;
        D(rc1Var);
        lc1 lc1Var = this.e;
        int y0 = i != 0 ? this.p.y0(i, lc1Var, rc1Var) : 0;
        int A0 = i2 != 0 ? this.p.A0(i2, lc1Var, rc1Var) : 0;
        lq1.b();
        int e = this.h.e();
        for (int i4 = 0; i4 < e; i4++) {
            View d = this.h.d(i4);
            vc1 M = M(d);
            if (M != null && (vc1Var = M.i) != null) {
                int left = d.getLeft();
                int top = d.getTop();
                View view = vc1Var.f642a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        V(true);
        n0(false);
        if (iArr != null) {
            iArr[0] = y0;
            iArr[1] = A0;
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public final void i(cc1 cc1Var) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.m("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.r;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(cc1Var);
        S();
        requestLayout();
    }

    public final void i0(int i) {
        wy0 wy0Var;
        if (this.z) {
            return;
        }
        setScrollState(0);
        uc1 uc1Var = this.g0;
        uc1Var.i.removeCallbacks(uc1Var);
        uc1Var.e.abortAnimation();
        a aVar = this.p;
        if (aVar != null && (wy0Var = aVar.g) != null) {
            wy0Var.h();
        }
        a aVar2 = this.p;
        if (aVar2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            aVar2.z0(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.u;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.z;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j(ic1 ic1Var) {
        if (this.l0 == null) {
            this.l0 = new ArrayList();
        }
        this.l0.add(ic1Var);
    }

    public final boolean j0(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float U = q30.U(edgeEffect) * i2;
        float abs = Math.abs(-i) * 0.35f;
        float f = this.c * 0.015f;
        double log = Math.log(abs / f);
        double d = G0;
        return ((float) (Math.exp((d / (d - 1.0d)) * log) * ((double) f))) < U;
    }

    public final void k(String str) {
        if (Q()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(dl1.e(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.I > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(dl1.e(this, new StringBuilder(""))));
        }
    }

    public final void k0(int i, int i2, boolean z) {
        a aVar = this.p;
        if (aVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.z) {
            return;
        }
        if (!aVar.o()) {
            i = 0;
        }
        if (!this.p.p()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().h(i3, 1);
        }
        this.g0.c(i, i2, Integer.MIN_VALUE, null);
    }

    public final void l0(int i) {
        if (this.z) {
            return;
        }
        a aVar = this.p;
        if (aVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            aVar.J0(this, i);
        }
    }

    public final void m() {
        int h = this.h.h();
        for (int i = 0; i < h; i++) {
            vc1 N = N(this.h.g(i));
            if (!N.s()) {
                N.d = -1;
                N.g = -1;
            }
        }
        lc1 lc1Var = this.e;
        ArrayList arrayList = lc1Var.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vc1 vc1Var = (vc1) arrayList.get(i2);
            vc1Var.d = -1;
            vc1Var.g = -1;
        }
        ArrayList arrayList2 = lc1Var.f343a;
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            vc1 vc1Var2 = (vc1) arrayList2.get(i3);
            vc1Var2.d = -1;
            vc1Var2.g = -1;
        }
        ArrayList arrayList3 = lc1Var.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                vc1 vc1Var3 = (vc1) lc1Var.b.get(i4);
                vc1Var3.d = -1;
                vc1Var3.g = -1;
            }
        }
    }

    public final void m0() {
        int i = this.x + 1;
        this.x = i;
        if (i != 1 || this.z) {
            return;
        }
        this.y = false;
    }

    public final void n(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.K;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.K.onRelease();
            z = this.K.isFinished();
        }
        EdgeEffect edgeEffect2 = this.M;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.M.onRelease();
            z |= this.M.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.L.onRelease();
            z |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.N;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.N.onRelease();
            z |= this.N.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.k(this);
        }
    }

    public final void n0(boolean z) {
        if (this.x < 1) {
            if (D0) {
                throw new IllegalStateException(dl1.e(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.x = 1;
        }
        if (!z && !this.z) {
            this.y = false;
        }
        if (this.x == 1) {
            if (z && this.y && !this.z && this.p != null && this.o != null) {
                s();
            }
            if (!this.z) {
                this.y = false;
            }
        }
        this.x--;
    }

    public final void o0(int i) {
        getScrollingChildHelper().i(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        this.H = 0;
        this.u = true;
        this.w = this.w && !isLayoutRequested();
        this.e.d();
        a aVar = this.p;
        if (aVar != null) {
            aVar.i = true;
            aVar.a0(this);
        }
        this.p0 = false;
        if (J0) {
            ThreadLocal threadLocal = zs0.g;
            zs0 zs0Var = (zs0) threadLocal.get();
            this.h0 = zs0Var;
            if (zs0Var == null) {
                zs0 zs0Var2 = new zs0();
                zs0Var2.c = new ArrayList();
                zs0Var2.f = new ArrayList();
                this.h0 = zs0Var2;
                WeakHashMap weakHashMap = qt1.f501a;
                Display b = zs1.b(this);
                if (!isInEditMode() && b != null) {
                    f = b.getRefreshRate();
                }
                f = 60.0f;
                zs0 zs0Var3 = this.h0;
                zs0Var3.e = (long) (1.0E9f / f);
                threadLocal.set(zs0Var3);
            }
            zs0 zs0Var4 = this.h0;
            zs0Var4.getClass();
            boolean z = D0;
            ArrayList arrayList = zs0Var4.c;
            if (z && arrayList.contains(this)) {
                throw new IllegalStateException("RecyclerView already present in worker list!");
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        lc1 lc1Var;
        zs0 zs0Var;
        wy0 wy0Var;
        super.onDetachedFromWindow();
        bc1 bc1Var = this.O;
        if (bc1Var != null) {
            bc1Var.e();
        }
        int i = 0;
        setScrollState(0);
        uc1 uc1Var = this.g0;
        uc1Var.i.removeCallbacks(uc1Var);
        uc1Var.e.abortAnimation();
        a aVar = this.p;
        if (aVar != null && (wy0Var = aVar.g) != null) {
            wy0Var.h();
        }
        this.u = false;
        a aVar2 = this.p;
        if (aVar2 != null) {
            aVar2.i = false;
            aVar2.b0(this);
        }
        this.x0.clear();
        removeCallbacks(this.y0);
        this.i.getClass();
        while (du1.d.a() != null) {
        }
        int i2 = 0;
        while (true) {
            lc1Var = this.e;
            ArrayList arrayList = lc1Var.c;
            if (i2 >= arrayList.size()) {
                break;
            }
            xk1.q(((vc1) arrayList.get(i2)).f642a);
            i2++;
        }
        lc1Var.e(lc1Var.h.o, false);
        Iterator it = new yt1(i, this).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            p81 p81Var = (p81) view.getTag(com.omarea.vtools.R.id.pooling_container_listener_holder_tag);
            if (p81Var == null) {
                p81Var = new p81();
                view.setTag(com.omarea.vtools.R.id.pooling_container_listener_holder_tag, p81Var);
            }
            ArrayList arrayList2 = p81Var.f455a;
            int m0 = xk1.m0(arrayList2);
            if (-1 < m0) {
                dl1.t(arrayList2.get(m0));
                throw null;
            }
        }
        if (!J0 || (zs0Var = this.h0) == null) {
            return;
        }
        boolean remove = zs0Var.c.remove(this);
        if (D0 && !remove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
        this.h0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cc1) arrayList.get(i)).e(canvas, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        a aVar;
        if (this.p != null && !this.z && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.p.p() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.p.o()) {
                    f2 = motionEvent.getAxisValue(10);
                    if (f == 0.0f || f2 != 0.0f) {
                        int i = (int) (f2 * this.d0);
                        int i2 = (int) (f * this.e0);
                        aVar = this.p;
                        if (aVar == null) {
                            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        } else if (!this.z) {
                            int[] iArr = this.w0;
                            iArr[0] = 0;
                            iArr[1] = 0;
                            boolean o = aVar.o();
                            boolean p = this.p.p();
                            int i3 = p ? (o ? 1 : 0) | 2 : o ? 1 : 0;
                            float y = motionEvent.getY();
                            float x = motionEvent.getX();
                            int b0 = i - b0(i, y);
                            int c0 = i2 - c0(i2, x);
                            getScrollingChildHelper().h(i3, 1);
                            if (v(o ? b0 : 0, p ? c0 : 0, this.w0, this.u0, 1)) {
                                b0 -= iArr[0];
                                c0 -= iArr[1];
                            }
                            g0(o ? b0 : 0, p ? c0 : 0, motionEvent, 1);
                            zs0 zs0Var = this.h0;
                            if (zs0Var != null && (b0 != 0 || c0 != 0)) {
                                zs0Var.a(this, b0, c0);
                            }
                            o0(1);
                        }
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                int i4 = (int) (f2 * this.d0);
                int i22 = (int) (f * this.e0);
                aVar = this.p;
                if (aVar == null) {
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.p.p()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        int i42 = (int) (f2 * this.d0);
                        int i222 = (int) (f * this.e0);
                        aVar = this.p;
                        if (aVar == null) {
                        }
                    } else if (this.p.o()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        int i422 = (int) (f2 * this.d0);
                        int i2222 = (int) (f * this.e0);
                        aVar = this.p;
                        if (aVar == null) {
                        }
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                int i4222 = (int) (f2 * this.d0);
                int i22222 = (int) (f * this.e0);
                aVar = this.p;
                if (aVar == null) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d1, code lost:
    
        if (r0 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0197, code lost:
    
        if (r11.P != 2) goto L84;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.z) {
            return false;
        }
        this.t = null;
        if (G(motionEvent)) {
            f0();
            setScrollState(0);
            return true;
        }
        a aVar = this.p;
        if (aVar == null) {
            return false;
        }
        boolean o = aVar.o();
        boolean p = this.p.p();
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.A) {
                this.A = false;
            }
            this.Q = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.U = x;
            this.S = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.V = y;
            this.T = y;
            EdgeEffect edgeEffect = this.K;
            if (edgeEffect == null || q30.U(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                z = false;
            } else {
                q30.X0(this.K, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                z = true;
            }
            EdgeEffect edgeEffect2 = this.M;
            boolean z3 = z;
            if (edgeEffect2 != null) {
                z3 = z;
                if (q30.U(edgeEffect2) != 0.0f) {
                    z3 = z;
                    if (!canScrollHorizontally(1)) {
                        q30.X0(this.M, 0.0f, motionEvent.getY() / getHeight());
                        z3 = true;
                    }
                }
            }
            EdgeEffect edgeEffect3 = this.L;
            boolean z4 = z3;
            if (edgeEffect3 != null) {
                z4 = z3;
                if (q30.U(edgeEffect3) != 0.0f) {
                    z4 = z3;
                    if (!canScrollVertically(-1)) {
                        q30.X0(this.L, 0.0f, motionEvent.getX() / getWidth());
                        z4 = true;
                    }
                }
            }
            EdgeEffect edgeEffect4 = this.N;
            if (edgeEffect4 != null && q30.U(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                q30.X0(this.N, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            } else if (!z4) {
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            setScrollState(1);
            o0(1);
            int[] iArr = this.v0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = o;
            if (p) {
                i = (o ? 1 : 0) | 2;
            }
            getScrollingChildHelper().h(i, 0);
        } else if (actionMasked == 1) {
            this.R.clear();
            o0(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.Q);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.Q + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.P != 1) {
                int i2 = x2 - this.S;
                int i3 = y2 - this.T;
                if (o == 0 || Math.abs(i2) <= this.W) {
                    z2 = false;
                } else {
                    this.U = x2;
                    z2 = true;
                }
                if (p && Math.abs(i3) > this.W) {
                    this.V = y2;
                }
                setScrollState(1);
            }
        } else if (actionMasked == 3) {
            f0();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.Q = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.U = x3;
            this.S = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.V = y3;
            this.T = y3;
        } else if (actionMasked == 6) {
            W(motionEvent);
        }
        return this.P == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = mq1.f386a;
        lq1.a("RV OnLayout");
        s();
        lq1.b();
        this.w = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar = this.p;
        if (aVar == null) {
            q(i, i2);
            return;
        }
        boolean U = aVar.U();
        boolean z = false;
        rc1 rc1Var = this.j0;
        if (U) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.p.d.q(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.z0 = z;
            if (z || this.o == null) {
                return;
            }
            if (rc1Var.d == 1) {
                t();
            }
            this.p.C0(i, i2);
            rc1Var.i = true;
            u();
            this.p.E0(i, i2);
            if (this.p.H0()) {
                this.p.C0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                rc1Var.i = true;
                u();
                this.p.E0(i, i2);
            }
            this.A0 = getMeasuredWidth();
            this.B0 = getMeasuredHeight();
            return;
        }
        if (this.v) {
            this.p.d.q(i, i2);
            return;
        }
        if (this.C) {
            m0();
            U();
            Y();
            V(true);
            if (rc1Var.k) {
                rc1Var.g = true;
            } else {
                this.g.c();
                rc1Var.g = false;
            }
            this.C = false;
            n0(false);
        } else if (rc1Var.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        wb1 wb1Var = this.o;
        if (wb1Var != null) {
            rc1Var.e = wb1Var.c();
        } else {
            rc1Var.e = 0;
        }
        m0();
        this.p.d.q(i, i2);
        n0(false);
        rc1Var.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (Q()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof oc1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        oc1 oc1Var = (oc1) parcelable;
        this.f = oc1Var;
        super.onRestoreInstanceState(oc1Var.c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        oc1 oc1Var = new oc1(super.onSaveInstanceState());
        oc1 oc1Var2 = this.f;
        if (oc1Var2 != null) {
            oc1Var.e = oc1Var2.e;
        } else {
            a aVar = this.p;
            if (aVar != null) {
                oc1Var.e = aVar.q0();
            } else {
                oc1Var.e = null;
            }
        }
        return oc1Var;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.N = null;
        this.L = null;
        this.M = null;
        this.K = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RecyclerView recyclerView;
        boolean z;
        RecyclerView recyclerView2;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        int i;
        int i2;
        uc1 uc1Var;
        float f;
        float f2;
        uc1 uc1Var2;
        MotionEvent motionEvent4;
        int minFlingVelocity;
        boolean z2;
        int i3;
        PointF f3;
        uc1 uc1Var3;
        int i4;
        RecyclerView recyclerView3;
        boolean z3;
        int i5 = 0;
        if (this.z || this.A) {
            return false;
        }
        hc1 hc1Var = this.t;
        if (hc1Var != null) {
            recyclerView = this;
            z = true;
            hc1Var.b(recyclerView, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                recyclerView.t = null;
            }
        } else {
            if (motionEvent.getAction() == 0 || !G(motionEvent)) {
                a aVar = this.p;
                if (aVar == null) {
                    return false;
                }
                boolean o = aVar.o();
                boolean p = this.p.p();
                if (this.R == null) {
                    this.R = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.v0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked == 0) {
                    recyclerView2 = this;
                    motionEvent2 = obtain;
                    recyclerView2.Q = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    recyclerView2.U = x;
                    recyclerView2.S = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    recyclerView2.V = y;
                    recyclerView2.T = y;
                    int i6 = o;
                    if (p) {
                        i6 = (o ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().h(i6, 0);
                } else {
                    if (actionMasked == 1) {
                        this.R.addMovement(obtain);
                        VelocityTracker velocityTracker = this.R;
                        int i7 = this.c0;
                        velocityTracker.computeCurrentVelocity(1000, i7);
                        float f4 = o != 0 ? -this.R.getXVelocity(this.Q) : 0.0f;
                        float f5 = p ? -this.R.getYVelocity(this.Q) : 0.0f;
                        if (f4 == 0.0f && f5 == 0.0f) {
                            recyclerView3 = this;
                            i4 = 0;
                            motionEvent4 = obtain;
                        } else {
                            int i8 = (int) f4;
                            int i9 = (int) f5;
                            a aVar2 = this.p;
                            if (aVar2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.z) {
                                int o2 = aVar2.o();
                                boolean p2 = this.p.p();
                                int i10 = this.b0;
                                if (o2 == 0 || Math.abs(i8) < i10) {
                                    i8 = 0;
                                }
                                if (!p2 || Math.abs(i9) < i10) {
                                    i9 = 0;
                                }
                                if (i8 != 0 || i9 != 0) {
                                    if (i8 != 0) {
                                        EdgeEffect edgeEffect = this.K;
                                        if (edgeEffect == null || q30.U(edgeEffect) == 0.0f) {
                                            EdgeEffect edgeEffect2 = this.M;
                                            if (edgeEffect2 != null && q30.U(edgeEffect2) != 0.0f) {
                                                if (j0(this.M, i8, getWidth())) {
                                                    this.M.onAbsorb(i8);
                                                    i8 = 0;
                                                }
                                                i = i8;
                                                i8 = 0;
                                            }
                                        } else {
                                            int i11 = -i8;
                                            if (j0(this.K, i11, getWidth())) {
                                                this.K.onAbsorb(i11);
                                                i8 = 0;
                                            }
                                            i = i8;
                                            i8 = 0;
                                        }
                                        if (i9 != 0) {
                                            EdgeEffect edgeEffect3 = this.L;
                                            if (edgeEffect3 == null || q30.U(edgeEffect3) == 0.0f) {
                                                EdgeEffect edgeEffect4 = this.N;
                                                if (edgeEffect4 != null && q30.U(edgeEffect4) != 0.0f) {
                                                    if (j0(this.N, i9, getHeight())) {
                                                        this.N.onAbsorb(i9);
                                                        i9 = 0;
                                                    }
                                                    i2 = 0;
                                                }
                                            } else {
                                                int i12 = -i9;
                                                if (j0(this.L, i12, getHeight())) {
                                                    this.L.onAbsorb(i12);
                                                    i9 = 0;
                                                }
                                                i2 = 0;
                                            }
                                            uc1Var = this.g0;
                                            if (i == 0 || i9 != 0) {
                                                int i13 = -i7;
                                                i = Math.max(i13, Math.min(i, i7));
                                                i9 = Math.max(i13, Math.min(i9, i7));
                                                uc1Var.a(i, i9);
                                            }
                                            if (i8 == 0 || i2 != 0) {
                                                f = i8;
                                                f2 = i2;
                                                if (!dispatchNestedPreFling(f, f2)) {
                                                    boolean z4 = o2 != 0 || p2;
                                                    dispatchNestedFling(f, f2, z4);
                                                    gc1 gc1Var = this.a0;
                                                    if (gc1Var != null) {
                                                        v61 v61Var = (v61) gc1Var;
                                                        a layoutManager = v61Var.f636a.getLayoutManager();
                                                        if (layoutManager != 0 && v61Var.f636a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = v61Var.f636a.getMinFlingVelocity()) || Math.abs(i8) > minFlingVelocity) && ((z2 = layoutManager instanceof qc1)))) {
                                                            u61 u61Var = !z2 ? null : new u61(v61Var, v61Var.f636a.getContext(), i5);
                                                            if (u61Var != null) {
                                                                int O = layoutManager.O();
                                                                if (O != 0) {
                                                                    n61 e = layoutManager.p() ? v61Var.e(layoutManager) : layoutManager.o() ? v61Var.d(layoutManager) : null;
                                                                    if (e != null) {
                                                                        int G = layoutManager.G();
                                                                        motionEvent4 = obtain;
                                                                        int i14 = Integer.MIN_VALUE;
                                                                        int i15 = Integer.MAX_VALUE;
                                                                        int i16 = 0;
                                                                        View view = null;
                                                                        View view2 = null;
                                                                        while (i16 < G) {
                                                                            int i17 = G;
                                                                            View F = layoutManager.F(i16);
                                                                            if (F == null) {
                                                                                uc1Var3 = uc1Var;
                                                                            } else {
                                                                                uc1Var3 = uc1Var;
                                                                                int b = v61.b(F, e);
                                                                                if (b <= 0 && b > i14) {
                                                                                    view2 = F;
                                                                                    i14 = b;
                                                                                }
                                                                                if (b >= 0 && b < i15) {
                                                                                    view = F;
                                                                                    i15 = b;
                                                                                }
                                                                            }
                                                                            i16++;
                                                                            G = i17;
                                                                            uc1Var = uc1Var3;
                                                                        }
                                                                        uc1Var2 = uc1Var;
                                                                        boolean z5 = !layoutManager.o() ? i2 <= 0 : i8 <= 0;
                                                                        if (z5 && view != null) {
                                                                            i3 = a.Q(view);
                                                                        } else if (z5 || view2 == null) {
                                                                            if (z5) {
                                                                                view = view2;
                                                                            }
                                                                            if (view != null) {
                                                                                int Q = ((z2 && (f3 = ((qc1) layoutManager).f(layoutManager.O() - 1)) != null && ((f3.x > 0.0f ? 1 : (f3.x == 0.0f ? 0 : -1)) < 0 || (f3.y > 0.0f ? 1 : (f3.y == 0.0f ? 0 : -1)) < 0)) == z5 ? -1 : 1) + a.Q(view);
                                                                                if (Q >= 0 && Q < O) {
                                                                                    i3 = Q;
                                                                                }
                                                                            }
                                                                            i3 = -1;
                                                                        } else {
                                                                            i3 = a.Q(view2);
                                                                        }
                                                                        if (i3 != -1) {
                                                                            u61Var.f696a = i3;
                                                                            layoutManager.K0(u61Var);
                                                                        }
                                                                        if (z4) {
                                                                            if (p2) {
                                                                                o2 = (o2 == true ? 1 : 0) | 2;
                                                                            }
                                                                            getScrollingChildHelper().h(o2, 1);
                                                                            int i18 = -i7;
                                                                            uc1Var2.a(Math.max(i18, Math.min(i8, i7)), Math.max(i18, Math.min(i2, i7)));
                                                                        }
                                                                        i4 = 0;
                                                                        recyclerView3 = this;
                                                                    }
                                                                }
                                                                uc1Var2 = uc1Var;
                                                                motionEvent4 = obtain;
                                                                i3 = -1;
                                                                if (i3 != -1) {
                                                                }
                                                                if (z4) {
                                                                }
                                                                i4 = 0;
                                                                recyclerView3 = this;
                                                            }
                                                        }
                                                    }
                                                    uc1Var2 = uc1Var;
                                                    motionEvent4 = obtain;
                                                    if (z4) {
                                                    }
                                                    i4 = 0;
                                                    recyclerView3 = this;
                                                }
                                            } else if (i != 0 || i9 != 0) {
                                                motionEvent4 = obtain;
                                            }
                                            f0();
                                            motionEvent3 = motionEvent4;
                                            motionEvent3.recycle();
                                            return true;
                                        }
                                        i2 = i9;
                                        i9 = 0;
                                        uc1Var = this.g0;
                                        if (i == 0) {
                                        }
                                        int i132 = -i7;
                                        i = Math.max(i132, Math.min(i, i7));
                                        i9 = Math.max(i132, Math.min(i9, i7));
                                        uc1Var.a(i, i9);
                                        if (i8 == 0) {
                                        }
                                        f = i8;
                                        f2 = i2;
                                        if (!dispatchNestedPreFling(f, f2)) {
                                        }
                                    }
                                    i = 0;
                                    if (i9 != 0) {
                                    }
                                    i2 = i9;
                                    i9 = 0;
                                    uc1Var = this.g0;
                                    if (i == 0) {
                                    }
                                    int i1322 = -i7;
                                    i = Math.max(i1322, Math.min(i, i7));
                                    i9 = Math.max(i1322, Math.min(i9, i7));
                                    uc1Var.a(i, i9);
                                    if (i8 == 0) {
                                    }
                                    f = i8;
                                    f2 = i2;
                                    if (!dispatchNestedPreFling(f, f2)) {
                                    }
                                }
                            }
                            motionEvent4 = obtain;
                            i4 = 0;
                            recyclerView3 = this;
                        }
                        recyclerView3.setScrollState(i4);
                        f0();
                        motionEvent3 = motionEvent4;
                        motionEvent3.recycle();
                        return true;
                    }
                    if (actionMasked == 2) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.Q);
                        if (findPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.Q + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                        int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                        int i19 = this.U - x2;
                        int i20 = this.V - y2;
                        if (this.P != 1) {
                            if (o != 0) {
                                i19 = i19 > 0 ? Math.max(0, i19 - this.W) : Math.min(0, i19 + this.W);
                                if (i19 != 0) {
                                    z3 = true;
                                    if (p) {
                                        i20 = i20 > 0 ? Math.max(0, i20 - this.W) : Math.min(0, i20 + this.W);
                                        if (i20 != 0) {
                                            z3 = true;
                                        }
                                    }
                                    if (z3) {
                                        setScrollState(1);
                                    }
                                }
                            }
                            z3 = false;
                            if (p) {
                            }
                            if (z3) {
                            }
                        }
                        if (this.P == 1) {
                            int[] iArr2 = this.w0;
                            iArr2[0] = 0;
                            iArr2[1] = 0;
                            int b0 = i19 - b0(i19, motionEvent.getY());
                            int c0 = i20 - c0(i20, motionEvent.getX());
                            boolean v = v(o != 0 ? b0 : 0, p ? c0 : 0, this.w0, this.u0, 0);
                            int[] iArr3 = this.u0;
                            if (v) {
                                b0 -= iArr2[0];
                                c0 -= iArr2[1];
                                iArr[0] = iArr[0] + iArr3[0];
                                iArr[1] = iArr[1] + iArr3[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i21 = b0;
                            int i22 = c0;
                            this.U = x2 - iArr3[0];
                            this.V = y2 - iArr3[1];
                            if (g0(o != 0 ? i21 : 0, p ? i22 : 0, motionEvent, 0)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            zs0 zs0Var = this.h0;
                            if (zs0Var != null && (i21 != 0 || i22 != 0)) {
                                zs0Var.a(this, i21, i22);
                            }
                        }
                    } else if (actionMasked == 3) {
                        f0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.Q = motionEvent.getPointerId(actionIndex);
                        int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.U = x3;
                        this.S = x3;
                        int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.V = y3;
                        this.T = y3;
                    } else if (actionMasked == 6) {
                        W(motionEvent);
                    }
                    recyclerView2 = this;
                    motionEvent2 = obtain;
                }
                motionEvent3 = motionEvent2;
                recyclerView2.R.addMovement(motionEvent3);
                motionEvent3.recycle();
                return true;
            }
            recyclerView = this;
            z = true;
        }
        f0();
        recyclerView.setScrollState(0);
        return z;
    }

    public final void p() {
        if (!this.w || this.F) {
            int i = mq1.f386a;
            lq1.a("RV FullInvalidate");
            s();
            lq1.b();
            return;
        }
        if (this.g.g()) {
            yj yjVar = this.g;
            int i2 = yjVar.f;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (yjVar.g()) {
                    int i3 = mq1.f386a;
                    lq1.a("RV FullInvalidate");
                    s();
                    lq1.b();
                    return;
                }
                return;
            }
            int i4 = mq1.f386a;
            lq1.a("RV PartialInvalidate");
            m0();
            U();
            this.g.j();
            if (!this.y) {
                int e = this.h.e();
                int i5 = 0;
                while (true) {
                    if (i5 < e) {
                        vc1 N = N(this.h.d(i5));
                        if (N != null && !N.s() && N.o()) {
                            s();
                            break;
                        }
                        i5++;
                    } else {
                        this.g.b();
                        break;
                    }
                }
            }
            n0(true);
            V(true);
            lq1.b();
        }
    }

    public final void q(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = qt1.f501a;
        setMeasuredDimension(a.r(i, paddingRight, ys1.e(this)), a.r(i2, getPaddingBottom() + getPaddingTop(), ys1.d(this)));
    }

    public final void r(View view) {
        vc1 N = N(view);
        wb1 wb1Var = this.o;
        if (wb1Var != null && N != null) {
            wb1Var.n(N);
        }
        ArrayList arrayList = this.E;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                aw0 aw0Var = (aw0) this.E.get(size);
                aw0Var.p(view);
                vc1 M = aw0Var.q.M(view);
                if (M != null) {
                    vc1 vc1Var = aw0Var.c;
                    if (vc1Var == null || M != vc1Var) {
                        aw0Var.k(M, false);
                        if (aw0Var.f34a.remove(M.f642a)) {
                            aw0Var.m.a(aw0Var.q, M);
                        }
                    } else {
                        aw0Var.q(null, 0);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        vc1 N = N(view);
        if (N != null) {
            if (N.n()) {
                N.j &= -257;
            } else if (!N.s()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(N);
                throw new IllegalArgumentException(dl1.e(this, sb));
            }
        } else if (D0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(dl1.e(this, sb2));
        }
        view.clearAnimation();
        r(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        wy0 wy0Var = this.p.g;
        if ((wy0Var == null || !wy0Var.e) && !Q() && view2 != null) {
            e0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.p.w0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((hc1) arrayList.get(i)).c(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.x != 0 || this.z) {
            this.y = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0322, code lost:
    
        if (r18.h.c.contains(getFocusedChild()) == false) goto L221;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03c8  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [a.vc1] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s() {
        View view;
        ?? r12;
        View findViewById;
        boolean z;
        ac1 ac1Var;
        int i;
        if (this.o == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.p == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        rc1 rc1Var = this.j0;
        boolean z2 = false;
        rc1Var.i = false;
        boolean z3 = this.z0 && !(this.A0 == getWidth() && this.B0 == getHeight());
        this.A0 = 0;
        this.B0 = 0;
        this.z0 = false;
        if (rc1Var.d == 1) {
            t();
            this.p.B0(this);
            u();
        } else {
            yj yjVar = this.g;
            if ((yjVar.c.isEmpty() || yjVar.b.isEmpty()) && !z3 && this.p.p == getWidth() && this.p.q == getHeight()) {
                this.p.B0(this);
            } else {
                this.p.B0(this);
                u();
            }
        }
        rc1Var.a(4);
        m0();
        U();
        rc1Var.d = 1;
        boolean z4 = rc1Var.j;
        Long l = null;
        lc1 lc1Var = this.e;
        eu1 eu1Var = this.i;
        if (z4) {
            int e = this.h.e() - 1;
            while (e >= 0) {
                vc1 N = N(this.h.d(e));
                if (!N.s()) {
                    long L = L(N);
                    this.O.getClass();
                    ac1 ac1Var2 = new ac1();
                    ac1Var2.a(N);
                    vc1 vc1Var = (vc1) ((r01) eu1Var.c).d(L, l);
                    if (vc1Var == null || vc1Var.s()) {
                        eu1Var.b(N, ac1Var2);
                    } else {
                        du1 du1Var = (du1) ((sk1) eu1Var.b).getOrDefault(vc1Var, l);
                        boolean z5 = (du1Var == null || (du1Var.f118a & 1) == 0) ? z2 : true;
                        du1 du1Var2 = (du1) ((sk1) eu1Var.b).getOrDefault(N, l);
                        boolean z6 = (du1Var2 == null || (du1Var2.f118a & 1) == 0) ? false : true;
                        if (z5 && vc1Var == N) {
                            eu1Var.b(N, ac1Var2);
                        } else {
                            ac1 k = eu1Var.k(vc1Var, 4);
                            eu1Var.b(N, ac1Var2);
                            ac1 k2 = eu1Var.k(N, 8);
                            if (k == null) {
                                int e2 = this.h.e();
                                for (int i2 = 0; i2 < e2; i2++) {
                                    vc1 N2 = N(this.h.d(i2));
                                    if (N2 != N && L(N2) == L) {
                                        wb1 wb1Var = this.o;
                                        if (wb1Var == null || !wb1Var.d) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(N2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(N);
                                            throw new IllegalStateException(dl1.e(this, sb));
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(N2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(N);
                                        throw new IllegalStateException(dl1.e(this, sb2));
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + vc1Var + " cannot be found but it is necessary for " + N + C());
                            } else {
                                vc1Var.r(false);
                                if (z5) {
                                    h(vc1Var);
                                }
                                if (vc1Var != N) {
                                    if (z6) {
                                        h(N);
                                    }
                                    vc1Var.h = N;
                                    h(vc1Var);
                                    lc1Var.l(vc1Var);
                                    N.r(false);
                                    N.i = vc1Var;
                                }
                                if (this.O.a(vc1Var, N, k, k2)) {
                                    X();
                                }
                            }
                        }
                    }
                }
                e--;
                z2 = false;
                l = null;
            }
            for (int i3 = ((sk1) eu1Var.b).e - 1; i3 >= 0; i3--) {
                vc1 vc1Var2 = (vc1) ((sk1) eu1Var.b).h(i3);
                du1 du1Var3 = (du1) ((sk1) eu1Var.b).i(i3);
                int i4 = du1Var3.f118a;
                int i5 = i4 & 3;
                vb1 vb1Var = this.C0;
                if (i5 == 3) {
                    RecyclerView recyclerView = vb1Var.f641a;
                    recyclerView.p.v0(vc1Var2.f642a, recyclerView.e);
                } else if ((i4 & 1) != 0) {
                    ac1 ac1Var3 = du1Var3.b;
                    if (ac1Var3 == null) {
                        RecyclerView recyclerView2 = vb1Var.f641a;
                        recyclerView2.p.v0(vc1Var2.f642a, recyclerView2.e);
                    } else {
                        vb1Var.g(vc1Var2, ac1Var3, du1Var3.c);
                    }
                } else if ((i4 & 14) == 14) {
                    vb1Var.f(vc1Var2, du1Var3.b, du1Var3.c);
                } else if ((i4 & 12) == 12) {
                    ac1 ac1Var4 = du1Var3.b;
                    ac1 ac1Var5 = du1Var3.c;
                    vb1Var.getClass();
                    vc1Var2.r(false);
                    RecyclerView recyclerView3 = vb1Var.f641a;
                    if (!recyclerView3.F) {
                        g40 g40Var = (g40) recyclerView3.O;
                        g40Var.getClass();
                        int i6 = ac1Var4.f20a;
                        int i7 = ac1Var5.f20a;
                        if (i6 == i7 && ac1Var4.b == ac1Var5.b) {
                            g40Var.c(vc1Var2);
                        } else if (g40Var.g(vc1Var2, i6, ac1Var4.b, i7, ac1Var5.b)) {
                            recyclerView3.X();
                        }
                    } else if (recyclerView3.O.a(vc1Var2, vc1Var2, ac1Var4, ac1Var5)) {
                        recyclerView3.X();
                    }
                } else {
                    if ((i4 & 4) != 0) {
                        ac1Var = null;
                        vb1Var.g(vc1Var2, du1Var3.b, null);
                    } else {
                        ac1Var = null;
                        if ((i4 & 8) != 0) {
                            vb1Var.f(vc1Var2, du1Var3.b, du1Var3.c);
                        }
                    }
                    i = 0;
                    du1Var3.f118a = i;
                    du1Var3.b = ac1Var;
                    du1Var3.c = ac1Var;
                    du1.d.b(du1Var3);
                }
                i = 0;
                ac1Var = null;
                du1Var3.f118a = i;
                du1Var3.b = ac1Var;
                du1Var3.c = ac1Var;
                du1.d.b(du1Var3);
            }
            view = null;
        } else {
            view = null;
        }
        this.p.u0(lc1Var);
        rc1Var.b = rc1Var.e;
        this.F = false;
        this.G = false;
        rc1Var.j = false;
        rc1Var.k = false;
        this.p.h = false;
        ArrayList arrayList = lc1Var.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        a aVar = this.p;
        if (aVar.m) {
            aVar.l = 0;
            aVar.m = false;
            lc1Var.m();
        }
        this.p.o0(rc1Var);
        V(true);
        n0(false);
        eu1Var.d();
        int[] iArr = this.s0;
        int i8 = iArr[0];
        int i9 = iArr[1];
        H(iArr);
        if (iArr[0] != i8 || iArr[1] != i9) {
            x(0, 0);
        }
        if (this.f0 && this.o != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j = rc1Var.m;
            if (j != -1 && (z = this.o.d) && z) {
                int h = this.h.h();
                r12 = view;
                int i10 = 0;
                while (true) {
                    if (i10 >= h) {
                        break;
                    }
                    vc1 N3 = N(this.h.g(i10));
                    if (N3 != null && !N3.l() && N3.e == j) {
                        if (!this.h.c.contains(N3.f642a)) {
                            r12 = N3;
                            break;
                        }
                        r12 = N3;
                    }
                    i10++;
                    r12 = r12;
                }
            } else {
                r12 = view;
            }
            if (r12 != 0) {
                ArrayList arrayList2 = this.h.c;
                View view2 = r12.f642a;
                if (!arrayList2.contains(view2) && view2.hasFocusable()) {
                    view = view2;
                    if (view != null) {
                        int i11 = rc1Var.n;
                        if (i11 != -1 && (findViewById = view.findViewById(i11)) != null && findViewById.isFocusable()) {
                            view = findViewById;
                        }
                        view.requestFocus();
                    }
                }
            }
            if (this.h.e() > 0) {
                int i12 = rc1Var.l;
                if (i12 == -1) {
                    i12 = 0;
                }
                int b = rc1Var.b();
                for (int i13 = i12; i13 < b; i13++) {
                    vc1 J = J(i13);
                    if (J == null) {
                        break;
                    }
                    View view3 = J.f642a;
                    if (view3.hasFocusable()) {
                        view = view3;
                        break;
                    }
                }
                int min = Math.min(b, i12) - 1;
                while (true) {
                    if (min < 0) {
                        break;
                    }
                    vc1 J2 = J(min);
                    if (J2 == null) {
                        break;
                    }
                    View view4 = J2.f642a;
                    if (view4.hasFocusable()) {
                        view = view4;
                        break;
                    }
                    min--;
                }
            }
            if (view != null) {
            }
        }
        rc1Var.m = -1L;
        rc1Var.l = -1;
        rc1Var.n = -1;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        a aVar = this.p;
        if (aVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.z) {
            return;
        }
        boolean o = aVar.o();
        boolean p = this.p.p();
        if (o || p) {
            if (!o) {
                i = 0;
            }
            if (!p) {
                i2 = 0;
            }
            g0(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!Q()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int a2 = accessibilityEvent != null ? x.a(accessibilityEvent) : 0;
            this.B |= a2 != 0 ? a2 : 0;
        }
    }

    public void setAccessibilityDelegateCompat(xc1 xc1Var) {
        this.q0 = xc1Var;
        qt1.o(this, xc1Var);
    }

    public void setAdapter(wb1 wb1Var) {
        setLayoutFrozen(false);
        wb1 wb1Var2 = this.o;
        nc1 nc1Var = this.d;
        if (wb1Var2 != null) {
            wb1Var2.c.unregisterObserver(nc1Var);
            this.o.l(this);
        }
        bc1 bc1Var = this.O;
        if (bc1Var != null) {
            bc1Var.e();
        }
        a aVar = this.p;
        lc1 lc1Var = this.e;
        if (aVar != null) {
            aVar.t0(lc1Var);
            this.p.u0(lc1Var);
        }
        lc1Var.f343a.clear();
        lc1Var.f();
        yj yjVar = this.g;
        yjVar.l(yjVar.b);
        yjVar.l(yjVar.c);
        yjVar.f = 0;
        wb1 wb1Var3 = this.o;
        this.o = wb1Var;
        if (wb1Var != null) {
            wb1Var.c.registerObserver(nc1Var);
            wb1Var.h(this);
        }
        a aVar2 = this.p;
        if (aVar2 != null) {
            aVar2.Z();
        }
        wb1 wb1Var4 = this.o;
        lc1Var.f343a.clear();
        lc1Var.f();
        lc1Var.e(wb1Var3, true);
        kc1 c = lc1Var.c();
        if (wb1Var3 != null) {
            c.b--;
        }
        if (c.b == 0) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = c.f309a;
                if (i >= sparseArray.size()) {
                    break;
                }
                jc1 jc1Var = (jc1) sparseArray.valueAt(i);
                Iterator it = jc1Var.f277a.iterator();
                while (it.hasNext()) {
                    xk1.q(((vc1) it.next()).f642a);
                }
                jc1Var.f277a.clear();
                i++;
            }
        }
        if (wb1Var4 != null) {
            c.b++;
        }
        lc1Var.d();
        this.j0.f = true;
        Z(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(yb1 yb1Var) {
        if (yb1Var == this.r0) {
            return;
        }
        this.r0 = yb1Var;
        setChildrenDrawingOrderEnabled(yb1Var != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.j) {
            this.N = null;
            this.L = null;
            this.M = null;
            this.K = null;
        }
        this.j = z;
        super.setClipToPadding(z);
        if (this.w) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(zb1 zb1Var) {
        zb1Var.getClass();
        this.J = zb1Var;
        this.N = null;
        this.L = null;
        this.M = null;
        this.K = null;
    }

    public void setHasFixedSize(boolean z) {
        this.v = z;
    }

    public void setItemAnimator(bc1 bc1Var) {
        bc1 bc1Var2 = this.O;
        if (bc1Var2 != null) {
            bc1Var2.e();
            this.O.f45a = null;
        }
        this.O = bc1Var;
        if (bc1Var != null) {
            bc1Var.f45a = this.o0;
        }
    }

    public void setItemViewCacheSize(int i) {
        lc1 lc1Var = this.e;
        lc1Var.e = i;
        lc1Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(a aVar) {
        vb1 vb1Var;
        wy0 wy0Var;
        if (aVar == this.p) {
            return;
        }
        setScrollState(0);
        uc1 uc1Var = this.g0;
        uc1Var.i.removeCallbacks(uc1Var);
        uc1Var.e.abortAnimation();
        a aVar2 = this.p;
        if (aVar2 != null && (wy0Var = aVar2.g) != null) {
            wy0Var.h();
        }
        a aVar3 = this.p;
        lc1 lc1Var = this.e;
        if (aVar3 != null) {
            bc1 bc1Var = this.O;
            if (bc1Var != null) {
                bc1Var.e();
            }
            this.p.t0(lc1Var);
            this.p.u0(lc1Var);
            lc1Var.f343a.clear();
            lc1Var.f();
            if (this.u) {
                a aVar4 = this.p;
                aVar4.i = false;
                aVar4.b0(this);
            }
            this.p.F0(null);
            this.p = null;
        } else {
            lc1Var.f343a.clear();
            lc1Var.f();
        }
        xv xvVar = this.h;
        xvVar.b.g();
        ArrayList arrayList = xvVar.c;
        int size = arrayList.size() - 1;
        while (true) {
            vb1Var = xvVar.f727a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            vb1Var.getClass();
            vc1 N = N(view);
            if (N != null) {
                int i = N.p;
                RecyclerView recyclerView = vb1Var.f641a;
                if (recyclerView.Q()) {
                    N.q = i;
                    recyclerView.x0.add(N);
                } else {
                    WeakHashMap weakHashMap = qt1.f501a;
                    ys1.s(N.f642a, i);
                }
                N.p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView2 = vb1Var.f641a;
        int childCount = recyclerView2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView2.getChildAt(i2);
            recyclerView2.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView2.removeAllViews();
        this.p = aVar;
        if (aVar != null) {
            if (aVar.d != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(aVar);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(dl1.e(aVar.d, sb));
            }
            aVar.F0(this);
            if (this.u) {
                a aVar5 = this.p;
                aVar5.i = true;
                aVar5.a0(this);
            }
        }
        lc1Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        z41 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            WeakHashMap weakHashMap = qt1.f501a;
            et1.z(scrollingChildHelper.c);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(gc1 gc1Var) {
        this.a0 = gc1Var;
    }

    @Deprecated
    public void setOnScrollListener(ic1 ic1Var) {
        this.k0 = ic1Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f0 = z;
    }

    public void setRecycledViewPool(kc1 kc1Var) {
        lc1 lc1Var = this.e;
        RecyclerView recyclerView = lc1Var.h;
        lc1Var.e(recyclerView.o, false);
        if (lc1Var.g != null) {
            r2.b--;
        }
        lc1Var.g = kc1Var;
        if (kc1Var != null && recyclerView.getAdapter() != null) {
            lc1Var.g.b++;
        }
        lc1Var.d();
    }

    @Deprecated
    public void setRecyclerListener(mc1 mc1Var) {
    }

    public void setScrollState(int i) {
        wy0 wy0Var;
        if (i == this.P) {
            return;
        }
        if (E0) {
            Log.d("RecyclerView", "setting scroll state to " + i + " from " + this.P, new Exception());
        }
        this.P = i;
        if (i != 2) {
            uc1 uc1Var = this.g0;
            uc1Var.i.removeCallbacks(uc1Var);
            uc1Var.e.abortAnimation();
            a aVar = this.p;
            if (aVar != null && (wy0Var = aVar.g) != null) {
                wy0Var.h();
            }
        }
        a aVar2 = this.p;
        if (aVar2 != null) {
            aVar2.r0(i);
        }
        ic1 ic1Var = this.k0;
        if (ic1Var != null) {
            ic1Var.a(this, i);
        }
        ArrayList arrayList = this.l0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ic1) this.l0.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.W = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.W = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(tc1 tc1Var) {
        this.e.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().h(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        wy0 wy0Var;
        if (z != this.z) {
            k("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.z = false;
                if (this.y && this.p != null && this.o != null) {
                    requestLayout();
                }
                this.y = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.z = true;
            this.A = true;
            setScrollState(0);
            uc1 uc1Var = this.g0;
            uc1Var.i.removeCallbacks(uc1Var);
            uc1Var.e.abortAnimation();
            a aVar = this.p;
            if (aVar == null || (wy0Var = aVar.g) == null) {
                return;
            }
            wy0Var.h();
        }
    }

    public final void t() {
        View F;
        du1 du1Var;
        rc1 rc1Var = this.j0;
        rc1Var.a(1);
        D(rc1Var);
        rc1Var.i = false;
        m0();
        eu1 eu1Var = this.i;
        eu1Var.d();
        U();
        Y();
        View focusedChild = (this.f0 && hasFocus() && this.o != null) ? getFocusedChild() : null;
        vc1 M = (focusedChild == null || (F = F(focusedChild)) == null) ? null : M(F);
        if (M == null) {
            rc1Var.m = -1L;
            rc1Var.l = -1;
            rc1Var.n = -1;
        } else {
            rc1Var.m = this.o.d ? M.e : -1L;
            rc1Var.l = this.F ? -1 : M.l() ? M.d : M.c();
            View view = M.f642a;
            int id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id = view.getId();
                }
            }
            rc1Var.n = id;
        }
        rc1Var.h = rc1Var.j && this.n0;
        this.n0 = false;
        this.m0 = false;
        rc1Var.g = rc1Var.k;
        rc1Var.e = this.o.c();
        H(this.s0);
        if (rc1Var.j) {
            int e = this.h.e();
            for (int i = 0; i < e; i++) {
                vc1 N = N(this.h.d(i));
                if (!N.s() && (!N.j() || this.o.d)) {
                    bc1 bc1Var = this.O;
                    bc1.b(N);
                    N.f();
                    bc1Var.getClass();
                    ac1 ac1Var = new ac1();
                    ac1Var.a(N);
                    eu1Var.c(N, ac1Var);
                    if (rc1Var.h && N.o() && !N.l() && !N.s() && !N.j()) {
                        ((r01) eu1Var.c).e(L(N), N);
                    }
                }
            }
        }
        if (rc1Var.k) {
            int h = this.h.h();
            for (int i2 = 0; i2 < h; i2++) {
                vc1 N2 = N(this.h.g(i2));
                if (D0 && N2.c == -1 && !N2.l()) {
                    throw new IllegalStateException(dl1.e(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                }
                if (!N2.s() && N2.d == -1) {
                    N2.d = N2.c;
                }
            }
            boolean z = rc1Var.f;
            rc1Var.f = false;
            this.p.n0(this.e, rc1Var);
            rc1Var.f = z;
            for (int i3 = 0; i3 < this.h.e(); i3++) {
                vc1 N3 = N(this.h.d(i3));
                if (!N3.s() && ((du1Var = (du1) ((sk1) eu1Var.b).getOrDefault(N3, null)) == null || (du1Var.f118a & 4) == 0)) {
                    bc1.b(N3);
                    boolean g = N3.g(8192);
                    bc1 bc1Var2 = this.O;
                    N3.f();
                    bc1Var2.getClass();
                    ac1 ac1Var2 = new ac1();
                    ac1Var2.a(N3);
                    if (g) {
                        a0(N3, ac1Var2);
                    } else {
                        du1 du1Var2 = (du1) ((sk1) eu1Var.b).getOrDefault(N3, null);
                        if (du1Var2 == null) {
                            du1Var2 = du1.a();
                            ((sk1) eu1Var.b).put(N3, du1Var2);
                        }
                        du1Var2.f118a |= 2;
                        du1Var2.b = ac1Var2;
                    }
                }
            }
            m();
        } else {
            m();
        }
        V(true);
        n0(false);
        rc1Var.d = 2;
    }

    public final void u() {
        m0();
        U();
        rc1 rc1Var = this.j0;
        rc1Var.a(6);
        this.g.c();
        rc1Var.e = this.o.c();
        rc1Var.c = 0;
        if (this.f != null) {
            wb1 wb1Var = this.o;
            int C = dl1.C(wb1Var.e);
            if (C == 1 ? wb1Var.c() > 0 : C != 2) {
                Parcelable parcelable = this.f.e;
                if (parcelable != null) {
                    this.p.p0(parcelable);
                }
                this.f = null;
            }
        }
        rc1Var.g = false;
        this.p.n0(this.e, rc1Var);
        rc1Var.f = false;
        rc1Var.j = rc1Var.j && this.O != null;
        rc1Var.d = 4;
        V(true);
        n0(false);
    }

    public final boolean v(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().c(i, i2, iArr, iArr2, i3);
    }

    public final void w(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().e(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void x(int i, int i2) {
        this.I++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        ic1 ic1Var = this.k0;
        if (ic1Var != null) {
            ic1Var.b(this, i, i2);
        }
        ArrayList arrayList = this.l0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ic1) this.l0.get(size)).b(this, i, i2);
            }
        }
        this.I--;
    }

    public final void y() {
        if (this.N != null) {
            return;
        }
        ((sc1) this.J).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.N = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void z() {
        if (this.K != null) {
            return;
        }
        ((sc1) this.J).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.K = edgeEffect;
        if (this.j) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }
}
