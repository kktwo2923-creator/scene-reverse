package androidx.recyclerview.widget;

import a.bc1;
import a.dc1;
import a.dl1;
import a.ec1;
import a.eu1;
import a.fc1;
import a.i0;
import a.jb1;
import a.lc1;
import a.qt1;
import a.rc1;
import a.uc1;
import a.vb1;
import a.vc1;
import a.wb1;
import a.wv;
import a.wy0;
import a.xs0;
import a.xv;
import a.ys1;
import a.zs1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class a {
    public xv c;
    public RecyclerView d;
    public final eu1 e;
    public final eu1 f;
    public wy0 g;
    public boolean h;
    public boolean i;
    public final boolean j;
    public final boolean k;
    public int l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public int q;

    public a() {
        dc1 dc1Var = new dc1(this, 0);
        dc1 dc1Var2 = new dc1(this, 1);
        this.e = new eu1(dc1Var);
        this.f = new eu1(dc1Var2);
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r6 == 1073741824) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int H(boolean z, int i, int i2, int i3, int i4) {
        int max = Math.max(0, i - i3);
        if (z) {
            if (i4 < 0) {
                if (i4 == -1) {
                    if (i2 != Integer.MIN_VALUE) {
                        if (i2 != 0) {
                        }
                    }
                    i4 = max;
                }
                i2 = 0;
                i4 = 0;
            }
            i2 = 1073741824;
        } else {
            if (i4 < 0) {
                if (i4 != -1) {
                    if (i4 == -2) {
                        if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                            i4 = max;
                            i2 = Integer.MIN_VALUE;
                        } else {
                            i4 = max;
                            i2 = 0;
                        }
                    }
                    i2 = 0;
                    i4 = 0;
                }
                i4 = max;
            }
            i2 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static int J(View view) {
        return view.getBottom() + ((fc1) view.getLayoutParams()).d.bottom;
    }

    public static int L(View view) {
        return view.getLeft() - ((fc1) view.getLayoutParams()).d.left;
    }

    public static int M(View view) {
        return view.getRight() + ((fc1) view.getLayoutParams()).d.right;
    }

    public static int N(View view) {
        return view.getTop() - ((fc1) view.getLayoutParams()).d.top;
    }

    public static int Q(View view) {
        return ((fc1) view.getLayoutParams()).c.e();
    }

    public static ec1 R(Context context, AttributeSet attributeSet, int i, int i2) {
        ec1 ec1Var = new ec1();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jb1.f276a, i, i2);
        ec1Var.f129a = obtainStyledAttributes.getInt(0, 1);
        ec1Var.b = obtainStyledAttributes.getInt(10, 1);
        ec1Var.c = obtainStyledAttributes.getBoolean(9, false);
        ec1Var.d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return ec1Var;
    }

    public static boolean V(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void W(View view, int i, int i2, int i3, int i4) {
        fc1 fc1Var = (fc1) view.getLayoutParams();
        Rect rect = fc1Var.d;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) fc1Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) fc1Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) fc1Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) fc1Var).bottomMargin);
    }

    public static int r(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    public final void A(lc1 lc1Var) {
        for (int G = G() - 1; G >= 0; G--) {
            View F = F(G);
            vc1 N = RecyclerView.N(F);
            if (N.s()) {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "ignoring view " + N);
                }
            } else if (!N.j() || N.l() || this.d.o.d) {
                F(G);
                this.c.c(G);
                lc1Var.j(F);
                this.d.i.l(N);
            } else {
                if (F(G) != null) {
                    this.c.k(G);
                }
                lc1Var.i(N);
            }
        }
    }

    public int A0(int i, lc1 lc1Var, rc1 rc1Var) {
        return 0;
    }

    public View B(int i) {
        int G = G();
        for (int i2 = 0; i2 < G; i2++) {
            View F = F(i2);
            vc1 N = RecyclerView.N(F);
            if (N != null && N.e() == i && !N.s() && (this.d.j0.g || !N.l())) {
                return F;
            }
        }
        return null;
    }

    public final void B0(RecyclerView recyclerView) {
        C0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public abstract fc1 C();

    public final void C0(int i, int i2) {
        this.p = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.n = mode;
        if (mode == 0 && !RecyclerView.H0) {
            this.p = 0;
        }
        this.q = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.o = mode2;
        if (mode2 != 0 || RecyclerView.H0) {
            return;
        }
        this.q = 0;
    }

    public fc1 D(Context context, AttributeSet attributeSet) {
        return new fc1(context, attributeSet);
    }

    public void D0(Rect rect, int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
        RecyclerView recyclerView = this.d;
        WeakHashMap weakHashMap = qt1.f501a;
        this.d.setMeasuredDimension(r(i, paddingRight, ys1.e(recyclerView)), r(i2, paddingBottom, ys1.d(this.d)));
    }

    public fc1 E(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof fc1 ? new fc1((fc1) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new fc1((ViewGroup.MarginLayoutParams) layoutParams) : new fc1(layoutParams);
    }

    public final void E0(int i, int i2) {
        int G = G();
        if (G == 0) {
            this.d.q(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < G; i7++) {
            View F = F(i7);
            Rect rect = this.d.l;
            K(F, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.d.l.set(i6, i4, i3, i5);
        D0(this.d.l, i, i2);
    }

    public final View F(int i) {
        xv xvVar = this.c;
        if (xvVar != null) {
            return xvVar.d(i);
        }
        return null;
    }

    public final void F0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.d = null;
            this.c = null;
            this.p = 0;
            this.q = 0;
        } else {
            this.d = recyclerView;
            this.c = recyclerView.h;
            this.p = recyclerView.getWidth();
            this.q = recyclerView.getHeight();
        }
        this.n = 1073741824;
        this.o = 1073741824;
    }

    public final int G() {
        xv xvVar = this.c;
        if (xvVar != null) {
            return xvVar.e();
        }
        return 0;
    }

    final boolean G0(View view, int i, int i2, fc1 fc1Var) {
        return (!view.isLayoutRequested() && this.j && V(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) fc1Var).width) && V(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) fc1Var).height)) ? false : true;
    }

    public boolean H0() {
        return false;
    }

    public int I(lc1 lc1Var, rc1 rc1Var) {
        return -1;
    }

    public final boolean I0(View view, int i, int i2, fc1 fc1Var) {
        return (this.j && V(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) fc1Var).width) && V(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) fc1Var).height)) ? false : true;
    }

    public abstract void J0(RecyclerView recyclerView, int i);

    public void K(View view, Rect rect) {
        boolean z = RecyclerView.D0;
        fc1 fc1Var = (fc1) view.getLayoutParams();
        Rect rect2 = fc1Var.d;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) fc1Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) fc1Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) fc1Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) fc1Var).bottomMargin);
    }

    public final void K0(wy0 wy0Var) {
        wy0 wy0Var2 = this.g;
        if (wy0Var2 != null && wy0Var != wy0Var2 && wy0Var2.e) {
            wy0Var2.h();
        }
        this.g = wy0Var;
        RecyclerView recyclerView = this.d;
        uc1 uc1Var = recyclerView.g0;
        uc1Var.i.removeCallbacks(uc1Var);
        uc1Var.e.abortAnimation();
        if (wy0Var.h) {
            Log.w("RecyclerView", "An instance of " + wy0Var.getClass().getSimpleName() + " was started more than once. Each instance of" + wy0Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        wy0Var.b = recyclerView;
        wy0Var.c = this;
        int i = wy0Var.f696a;
        if (i == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.j0.f507a = i;
        wy0Var.e = true;
        wy0Var.d = true;
        wy0Var.f = recyclerView.p.B(i);
        wy0Var.b.g0.b();
        wy0Var.h = true;
    }

    public boolean L0() {
        return false;
    }

    public final int O() {
        RecyclerView recyclerView = this.d;
        wb1 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.c();
        }
        return 0;
    }

    public final int P() {
        RecyclerView recyclerView = this.d;
        WeakHashMap weakHashMap = qt1.f501a;
        return zs1.d(recyclerView);
    }

    public int S(lc1 lc1Var, rc1 rc1Var) {
        return -1;
    }

    public final void T(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((fc1) view.getLayoutParams()).d;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.d != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.d.n;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean U() {
        return false;
    }

    public void X(int i) {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            int e = recyclerView.h.e();
            for (int i2 = 0; i2 < e; i2++) {
                recyclerView.h.d(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void Y(int i) {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            int e = recyclerView.h.e();
            for (int i2 = 0; i2 < e; i2++) {
                recyclerView.h.d(i2).offsetTopAndBottom(i);
            }
        }
    }

    public void Z() {
    }

    public void a0(RecyclerView recyclerView) {
    }

    public void b0(RecyclerView recyclerView) {
    }

    public View c0(View view, int i, lc1 lc1Var, rc1 rc1Var) {
        return null;
    }

    public void d0(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.d;
        lc1 lc1Var = recyclerView.e;
        rc1 rc1Var = recyclerView.j0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.d.canScrollVertically(-1) && !this.d.canScrollHorizontally(-1) && !this.d.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        wb1 wb1Var = this.d.o;
        if (wb1Var != null) {
            accessibilityEvent.setItemCount(wb1Var.c());
        }
    }

    public void e0(lc1 lc1Var, rc1 rc1Var, i0 i0Var) {
        if (this.d.canScrollVertically(-1) || this.d.canScrollHorizontally(-1)) {
            i0Var.a(8192);
            i0Var.h(true);
        }
        if (this.d.canScrollVertically(1) || this.d.canScrollHorizontally(1)) {
            i0Var.a(4096);
            i0Var.h(true);
        }
        i0Var.f230a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(S(lc1Var, rc1Var), I(lc1Var, rc1Var), false, 0));
    }

    public void f0(lc1 lc1Var, rc1 rc1Var, View view, i0 i0Var) {
    }

    public final void g0(View view, i0 i0Var) {
        vc1 N = RecyclerView.N(view);
        if (N == null || N.l() || this.c.c.contains(N.f642a)) {
            return;
        }
        RecyclerView recyclerView = this.d;
        f0(recyclerView.e, recyclerView.j0, view, i0Var);
    }

    public final int getPaddingBottom() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int getPaddingEnd() {
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        return zs1.e(recyclerView);
    }

    public final int getPaddingLeft() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int getPaddingRight() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int getPaddingStart() {
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        return zs1.f(recyclerView);
    }

    public final int getPaddingTop() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public void h0(int i, int i2) {
    }

    public void i0() {
    }

    public void j0(int i, int i2) {
    }

    public void k0(int i, int i2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(View view, int i, boolean z) {
        int b;
        vc1 N = RecyclerView.N(view);
        if (z || N.l()) {
            this.d.i.a(N);
        } else {
            this.d.i.l(N);
        }
        fc1 fc1Var = (fc1) view.getLayoutParams();
        if (N.t() || N.m()) {
            if (N.m()) {
                N.n.l(N);
            } else {
                N.j &= -33;
            }
            this.c.b(view, i, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.d) {
                xv xvVar = this.c;
                int indexOfChild = xvVar.f727a.f641a.indexOfChild(view);
                if (indexOfChild != -1) {
                    wv wvVar = xvVar.b;
                    if (!wvVar.d(indexOfChild)) {
                        b = indexOfChild - wvVar.b(indexOfChild);
                        if (i == -1) {
                            i = this.c.e();
                        }
                        if (b != -1) {
                            StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                            sb.append(this.d.indexOfChild(view));
                            throw new IllegalStateException(dl1.e(this.d, sb));
                        }
                        if (b != i) {
                            a aVar = this.d.p;
                            View F = aVar.F(b);
                            if (F == null) {
                                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + b + aVar.d.toString());
                            }
                            aVar.F(b);
                            aVar.c.c(b);
                            fc1 fc1Var2 = (fc1) F.getLayoutParams();
                            vc1 N2 = RecyclerView.N(F);
                            if (N2.l()) {
                                aVar.d.i.a(N2);
                            } else {
                                aVar.d.i.l(N2);
                            }
                            aVar.c.b(F, i, fc1Var2, N2.l());
                        }
                    }
                }
                b = -1;
                if (i == -1) {
                }
                if (b != -1) {
                }
            } else {
                this.c.a(view, i, false);
                fc1Var.e = true;
                wy0 wy0Var = this.g;
                if (wy0Var != null && wy0Var.e) {
                    wy0Var.b.getClass();
                    vc1 N3 = RecyclerView.N(view);
                    if ((N3 != null ? N3.e() : -1) == wy0Var.f696a) {
                        wy0Var.f = view;
                        if (RecyclerView.E0) {
                            Log.d("RecyclerView", "smooth scroll target view has been attached");
                        }
                    }
                }
            }
        }
        if (fc1Var.f) {
            if (RecyclerView.E0) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + fc1Var.c);
            }
            N.f642a.invalidate();
            fc1Var.f = false;
        }
    }

    public void l0(int i) {
    }

    public void m(String str) {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.k(str);
        }
    }

    public void m0(RecyclerView recyclerView, int i, int i2) {
        l0(i);
    }

    public final void n(View view, Rect rect) {
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.O(view));
        }
    }

    public abstract void n0(lc1 lc1Var, rc1 rc1Var);

    public abstract boolean o();

    public abstract void o0(rc1 rc1Var);

    public boolean p() {
        return false;
    }

    public void p0(Parcelable parcelable) {
    }

    public boolean q(fc1 fc1Var) {
        return fc1Var != null;
    }

    public Parcelable q0() {
        return null;
    }

    public void r0(int i) {
    }

    public void s(int i, int i2, rc1 rc1Var, xs0 xs0Var) {
    }

    public final void s0() {
        for (int G = G() - 1; G >= 0; G--) {
            this.c.k(G);
        }
    }

    public void t(int i, xs0 xs0Var) {
    }

    public final void t0(lc1 lc1Var) {
        for (int G = G() - 1; G >= 0; G--) {
            if (!RecyclerView.N(F(G)).s()) {
                View F = F(G);
                if (F(G) != null) {
                    this.c.k(G);
                }
                lc1Var.h(F);
            }
        }
    }

    public abstract int u(rc1 rc1Var);

    public final void u0(lc1 lc1Var) {
        ArrayList arrayList;
        int size = lc1Var.f343a.size();
        int i = size - 1;
        while (true) {
            arrayList = lc1Var.f343a;
            if (i < 0) {
                break;
            }
            View view = ((vc1) arrayList.get(i)).f642a;
            vc1 N = RecyclerView.N(view);
            if (!N.s()) {
                N.r(false);
                if (N.n()) {
                    this.d.removeDetachedView(view, false);
                }
                bc1 bc1Var = this.d.O;
                if (bc1Var != null) {
                    bc1Var.d(N);
                }
                N.r(true);
                vc1 N2 = RecyclerView.N(view);
                N2.n = null;
                N2.o = false;
                N2.j &= -33;
                lc1Var.i(N2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = lc1Var.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.d.invalidate();
        }
    }

    public abstract int v(rc1 rc1Var);

    public final void v0(View view, lc1 lc1Var) {
        xv xvVar = this.c;
        vb1 vb1Var = xvVar.f727a;
        int i = xvVar.d;
        if (i == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            xvVar.d = 1;
            xvVar.e = view;
            int indexOfChild = vb1Var.f641a.indexOfChild(view);
            if (indexOfChild >= 0) {
                if (xvVar.b.f(indexOfChild)) {
                    xvVar.l(view);
                }
                vb1Var.h(indexOfChild);
            }
            xvVar.d = 0;
            xvVar.e = null;
            lc1Var.h(view);
        } catch (Throwable th) {
            xvVar.d = 0;
            xvVar.e = null;
            throw th;
        }
    }

    public abstract int w(rc1 rc1Var);

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        if ((r5.bottom - r1) > r13) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean w0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = this.p - getPaddingRight();
        int paddingBottom = this.q - getPaddingBottom();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i = left - paddingLeft;
        int min = Math.min(0, i);
        int i2 = top - paddingTop;
        int min2 = Math.min(0, i2);
        int i3 = width - paddingRight;
        int max = Math.max(0, i3);
        int max2 = Math.max(0, height - paddingBottom);
        if (P() != 1) {
            if (min == 0) {
                min = Math.min(i, max);
            }
            max = min;
        } else if (max == 0) {
            max = Math.max(min, i3);
        }
        if (min2 == 0) {
            min2 = Math.min(i2, max2);
        }
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int paddingLeft2 = getPaddingLeft();
                int paddingTop2 = getPaddingTop();
                int paddingRight2 = this.p - getPaddingRight();
                int paddingBottom2 = this.q - getPaddingBottom();
                Rect rect2 = this.d.l;
                K(focusedChild, rect2);
                if (rect2.left - max < paddingRight2) {
                    if (rect2.right - max > paddingLeft2) {
                        if (rect2.top - min2 < paddingBottom2) {
                        }
                    }
                }
            }
            return false;
        }
        if (max != 0 || min2 != 0) {
            if (z) {
                recyclerView.scrollBy(max, min2);
            } else {
                recyclerView.k0(max, min2, false);
            }
            return true;
        }
        return false;
    }

    public int x(rc1 rc1Var) {
        return 0;
    }

    public final void x0() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public int y(rc1 rc1Var) {
        return 0;
    }

    public abstract int y0(int i, lc1 lc1Var, rc1 rc1Var);

    public int z(rc1 rc1Var) {
        return 0;
    }

    public abstract void z0(int i);
}
