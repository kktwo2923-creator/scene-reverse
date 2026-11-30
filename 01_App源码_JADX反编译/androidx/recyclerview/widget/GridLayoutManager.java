package androidx.recyclerview.widget;

import a.fc1;
import a.i0;
import a.lc1;
import a.m61;
import a.qt1;
import a.rc1;
import a.ry0;
import a.st0;
import a.sy0;
import a.tt0;
import a.ty0;
import a.ut0;
import a.wk1;
import a.xs0;
import a.ys1;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean G;
    public int H;
    public int[] I;
    public View[] J;
    public final SparseIntArray K;
    public final SparseIntArray L;
    public ut0 M;
    public final Rect N;

    public GridLayoutManager(int i) {
        super(1);
        this.G = false;
        this.H = -1;
        this.K = new SparseIntArray();
        this.L = new SparseIntArray();
        this.M = new st0();
        this.N = new Rect();
        z1(i);
    }

    public GridLayoutManager(int i, int i2) {
        super(1);
        this.G = false;
        this.H = -1;
        this.K = new SparseIntArray();
        this.L = new SparseIntArray();
        this.M = new st0();
        this.N = new Rect();
        z1(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.G = false;
        this.H = -1;
        this.K = new SparseIntArray();
        this.L = new SparseIntArray();
        this.M = new st0();
        this.N = new Rect();
        z1(a.R(context, attributeSet, i, i2).b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int A0(int i, lc1 lc1Var, rc1 rc1Var) {
        A1();
        t1();
        return super.A0(i, lc1Var, rc1Var);
    }

    public final void A1() {
        int paddingBottom;
        int paddingTop;
        if (this.r == 1) {
            paddingBottom = this.p - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            paddingBottom = this.q - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        s1(paddingBottom - paddingTop);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final fc1 C() {
        return this.r == 0 ? new tt0(-2, -1) : new tt0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 D(Context context, AttributeSet attributeSet) {
        tt0 tt0Var = new tt0(context, attributeSet);
        tt0Var.g = -1;
        tt0Var.h = 0;
        return tt0Var;
    }

    @Override // androidx.recyclerview.widget.a
    public final void D0(Rect rect, int i, int i2) {
        int r;
        int r2;
        if (this.I == null) {
            super.D0(rect, i, i2);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.r == 1) {
            int height = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.d;
            WeakHashMap weakHashMap = qt1.f501a;
            r2 = a.r(i2, height, ys1.d(recyclerView));
            int[] iArr = this.I;
            r = a.r(i, iArr[iArr.length - 1] + paddingRight, ys1.e(this.d));
        } else {
            int width = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.d;
            WeakHashMap weakHashMap2 = qt1.f501a;
            r = a.r(i, width, ys1.e(recyclerView2));
            int[] iArr2 = this.I;
            r2 = a.r(i2, iArr2[iArr2.length - 1] + paddingBottom, ys1.d(this.d));
        }
        this.d.setMeasuredDimension(r, r2);
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 E(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            tt0 tt0Var = new tt0((ViewGroup.MarginLayoutParams) layoutParams);
            tt0Var.g = -1;
            tt0Var.h = 0;
            return tt0Var;
        }
        tt0 tt0Var2 = new tt0(layoutParams);
        tt0Var2.g = -1;
        tt0Var2.h = 0;
        return tt0Var2;
    }

    @Override // androidx.recyclerview.widget.a
    public final int I(lc1 lc1Var, rc1 rc1Var) {
        if (this.r == 1) {
            return this.H;
        }
        if (rc1Var.b() < 1) {
            return 0;
        }
        return v1(rc1Var.b() - 1, lc1Var, rc1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final boolean L0() {
        return this.B == null && !this.G;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void N0(rc1 rc1Var, ty0 ty0Var, xs0 xs0Var) {
        int i;
        int i2 = this.H;
        for (int i3 = 0; i3 < this.H && (i = ty0Var.d) >= 0 && i < rc1Var.b() && i2 > 0; i3++) {
            int i4 = ty0Var.d;
            xs0Var.a(i4, Math.max(0, ty0Var.g));
            i2 -= this.M.c(i4);
            ty0Var.d += ty0Var.e;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int S(lc1 lc1Var, rc1 rc1Var) {
        if (this.r == 0) {
            return this.H;
        }
        if (rc1Var.b() < 1) {
            return 0;
        }
        return v1(rc1Var.b() - 1, lc1Var, rc1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View a1(lc1 lc1Var, rc1 rc1Var, boolean z, boolean z2) {
        int i;
        int i2;
        int G = G();
        int i3 = 1;
        if (z2) {
            i2 = G() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = G;
            i2 = 0;
        }
        int b = rc1Var.b();
        S0();
        int i4 = this.t.i();
        int h = this.t.h();
        View view = null;
        View view2 = null;
        while (i2 != i) {
            View F = F(i2);
            int Q = a.Q(F);
            if (Q >= 0 && Q < b && w1(Q, lc1Var, rc1Var) == 0) {
                if (((fc1) F.getLayoutParams()).c.l()) {
                    if (view2 == null) {
                        view2 = F;
                    }
                } else {
                    if (this.t.f(F) < h && this.t.d(F) >= i4) {
                        return F;
                    }
                    if (view == null) {
                        view = F;
                    }
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x010b, code lost:
    
        if (r13 == (r2 > r8 ? r9 : false)) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x001e, code lost:
    
        if (r22.c.j(r3) != false) goto L5;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View c0(View view, int i, lc1 lc1Var, rc1 rc1Var) {
        View F;
        int G;
        int i2;
        int i3;
        View view2;
        View view3;
        int i4;
        boolean z;
        boolean z2;
        lc1 lc1Var2 = lc1Var;
        rc1 rc1Var2 = rc1Var;
        RecyclerView recyclerView = this.d;
        View view4 = null;
        if (recyclerView != null) {
            F = recyclerView.F(view);
            if (F != null) {
            }
        }
        F = null;
        if (F == null) {
            return null;
        }
        tt0 tt0Var = (tt0) F.getLayoutParams();
        int i5 = tt0Var.g;
        int i6 = tt0Var.h + i5;
        if (super.c0(view, i, lc1Var, rc1Var) == null) {
            return null;
        }
        if ((R0(i) == 1) != this.w) {
            i3 = G() - 1;
            G = -1;
            i2 = -1;
        } else {
            G = G();
            i2 = 1;
            i3 = 0;
        }
        boolean z3 = this.r == 1 && f1();
        int v1 = v1(i3, lc1Var2, rc1Var2);
        int i7 = -1;
        int i8 = -1;
        int i9 = i2;
        int i10 = 0;
        int i11 = 0;
        int i12 = i3;
        View view5 = null;
        while (i12 != G) {
            int i13 = G;
            int v12 = v1(i12, lc1Var2, rc1Var2);
            View F2 = F(i12);
            if (F2 == F) {
                break;
            }
            if (!F2.hasFocusable() || v12 == v1) {
                tt0 tt0Var2 = (tt0) F2.getLayoutParams();
                int i14 = tt0Var2.g;
                view2 = F;
                int i15 = tt0Var2.h + i14;
                if (F2.hasFocusable() && i14 == i5 && i15 == i6) {
                    return F2;
                }
                if (!(F2.hasFocusable() && view4 == null) && (F2.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int min = Math.min(i15, i6) - Math.max(i14, i5);
                    if (F2.hasFocusable()) {
                        if (min <= i10) {
                            if (min == i10) {
                            }
                        }
                    } else if (view4 == null) {
                        i4 = i10;
                        if (this.e.h(F2) && this.f.h(F2)) {
                            z = true;
                            z2 = true;
                        } else {
                            z = true;
                            z2 = false;
                        }
                        if (!z2) {
                            if (min <= i11) {
                                if (min == i11) {
                                }
                            }
                            if (F2.hasFocusable()) {
                                int i16 = tt0Var2.g;
                                i11 = Math.min(i15, i6) - Math.max(i14, i5);
                                i7 = i16;
                                view5 = F2;
                            } else {
                                int i17 = tt0Var2.g;
                                i4 = Math.min(i15, i6) - Math.max(i14, i5);
                                i8 = i17;
                                view5 = view3;
                                view4 = F2;
                            }
                            i12 += i9;
                            lc1Var2 = lc1Var;
                            rc1Var2 = rc1Var;
                            G = i13;
                            F = view2;
                            i10 = i4;
                        }
                        view5 = view3;
                        i12 += i9;
                        lc1Var2 = lc1Var;
                        rc1Var2 = rc1Var;
                        G = i13;
                        F = view2;
                        i10 = i4;
                    }
                } else {
                    view3 = view5;
                }
                i4 = i10;
                if (F2.hasFocusable()) {
                }
                i12 += i9;
                lc1Var2 = lc1Var;
                rc1Var2 = rc1Var;
                G = i13;
                F = view2;
                i10 = i4;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = F;
                view3 = view5;
            }
            i4 = i10;
            view5 = view3;
            i12 += i9;
            lc1Var2 = lc1Var;
            rc1Var2 = rc1Var;
            G = i13;
            F = view2;
            i10 = i4;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.a
    public final void e0(lc1 lc1Var, rc1 rc1Var, i0 i0Var) {
        super.e0(lc1Var, rc1Var, i0Var);
        i0Var.g(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.a
    public final void f0(lc1 lc1Var, rc1 rc1Var, View view, i0 i0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof tt0)) {
            g0(view, i0Var);
            return;
        }
        tt0 tt0Var = (tt0) layoutParams;
        int v1 = v1(tt0Var.c.e(), lc1Var, rc1Var);
        int i = this.r;
        AccessibilityNodeInfo accessibilityNodeInfo = i0Var.f230a;
        if (i == 0) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(tt0Var.g, tt0Var.h, v1, 1, false, false));
        } else {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(v1, 1, tt0Var.g, tt0Var.h, false, false));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a7, code lost:
    
        r22.b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a9, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(lc1 lc1Var, rc1 rc1Var, ty0 ty0Var, sy0 sy0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int H;
        int i9;
        boolean z;
        int i10;
        View b;
        m61 m61Var = this.t;
        int i11 = m61Var.d;
        a aVar = m61Var.f404a;
        switch (i11) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i = aVar.o;
                break;
            default:
                i = aVar.n;
                break;
        }
        boolean z2 = i != 1073741824;
        int i12 = G() > 0 ? this.I[this.H] : 0;
        if (z2) {
            A1();
        }
        boolean z3 = ty0Var.e == 1;
        int i13 = this.H;
        if (!z3) {
            i13 = w1(ty0Var.d, lc1Var, rc1Var) + x1(ty0Var.d, lc1Var, rc1Var);
        }
        int i14 = 0;
        while (i14 < this.H && (i10 = ty0Var.d) >= 0 && i10 < rc1Var.b() && i13 > 0) {
            int i15 = ty0Var.d;
            int x1 = x1(i15, lc1Var, rc1Var);
            if (x1 > this.H) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + x1 + " spans but GridLayoutManager has only " + this.H + " spans.");
            }
            i13 -= x1;
            if (i13 >= 0 && (b = ty0Var.b(lc1Var)) != null) {
                this.J[i14] = b;
                i14++;
            }
        }
        if (z3) {
            i4 = 1;
            i3 = i14;
            i2 = 0;
        } else {
            i2 = i14 - 1;
            i3 = -1;
            i4 = -1;
        }
        int i16 = 0;
        while (i2 != i3) {
            View view = this.J[i2];
            tt0 tt0Var = (tt0) view.getLayoutParams();
            int x12 = x1(a.Q(view), lc1Var, rc1Var);
            tt0Var.h = x12;
            tt0Var.g = i16;
            i16 += x12;
            i2 += i4;
        }
        float f = 0.0f;
        int i17 = 0;
        for (int i18 = 0; i18 < i14; i18++) {
            View view2 = this.J[i18];
            if (ty0Var.k != null) {
                z = false;
                if (z3) {
                    l(view2, -1, true);
                } else {
                    l(view2, 0, true);
                }
            } else if (z3) {
                z = false;
                l(view2, -1, false);
            } else {
                z = false;
                l(view2, 0, false);
            }
            n(view2, this.N);
            y1(view2, i, z);
            int e = this.t.e(view2);
            if (e > i17) {
                i17 = e;
            }
            float o = (this.t.o(view2) * 1.0f) / ((tt0) view2.getLayoutParams()).h;
            if (o > f) {
                f = o;
            }
        }
        if (z2) {
            s1(Math.max(Math.round(f * this.H), i12));
            i17 = 0;
            for (int i19 = 0; i19 < i14; i19++) {
                View view3 = this.J[i19];
                y1(view3, 1073741824, true);
                int e2 = this.t.e(view3);
                if (e2 > i17) {
                    i17 = e2;
                }
            }
        }
        for (int i20 = 0; i20 < i14; i20++) {
            View view4 = this.J[i20];
            if (this.t.e(view4) != i17) {
                tt0 tt0Var2 = (tt0) view4.getLayoutParams();
                Rect rect = tt0Var2.d;
                int i21 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) tt0Var2).topMargin + ((ViewGroup.MarginLayoutParams) tt0Var2).bottomMargin;
                int i22 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) tt0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) tt0Var2).rightMargin;
                int u1 = u1(tt0Var2.g, tt0Var2.h);
                if (this.r == 1) {
                    i9 = a.H(false, u1, 1073741824, i22, ((ViewGroup.MarginLayoutParams) tt0Var2).width);
                    H = View.MeasureSpec.makeMeasureSpec(i17 - i21, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - i22, 1073741824);
                    H = a.H(false, u1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) tt0Var2).height);
                    i9 = makeMeasureSpec;
                }
                if (I0(view4, i9, H, (fc1) view4.getLayoutParams())) {
                    view4.measure(i9, H);
                }
            }
        }
        sy0Var.f565a = i17;
        if (this.r != 1) {
            if (ty0Var.f == -1) {
                int i23 = ty0Var.b;
                i6 = i23 - i17;
                i5 = i23;
            } else {
                int i24 = ty0Var.b;
                i5 = i24 + i17;
                i6 = i24;
            }
            i7 = 0;
            i8 = 0;
        } else if (ty0Var.f == -1) {
            i8 = ty0Var.b;
            i7 = i8 - i17;
            i6 = 0;
            i5 = 0;
        } else {
            int i25 = ty0Var.b;
            i7 = i25;
            i5 = 0;
            i8 = i25 + i17;
            i6 = 0;
        }
        for (int i26 = 0; i26 < i14; i26++) {
            View view5 = this.J[i26];
            tt0 tt0Var3 = (tt0) view5.getLayoutParams();
            if (this.r != 1) {
                i7 = getPaddingTop() + this.I[tt0Var3.g];
                i8 = this.t.o(view5) + i7;
            } else if (f1()) {
                int paddingLeft = getPaddingLeft() + this.I[this.H - tt0Var3.g];
                i5 = paddingLeft;
                i6 = paddingLeft - this.t.o(view5);
            } else {
                i6 = getPaddingLeft() + this.I[tt0Var3.g];
                i5 = this.t.o(view5) + i6;
            }
            a.W(view5, i6, i7, i5, i8);
            if (tt0Var3.c.l() || tt0Var3.c.o()) {
                sy0Var.c = true;
            }
            sy0Var.d = view5.hasFocusable() | sy0Var.d;
        }
        Arrays.fill(this.J, (Object) null);
    }

    @Override // androidx.recyclerview.widget.a
    public final void h0(int i, int i2) {
        this.M.d();
        this.M.b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void h1(lc1 lc1Var, rc1 rc1Var, ry0 ry0Var, int i) {
        A1();
        if (rc1Var.b() > 0 && !rc1Var.g) {
            boolean z = i == 1;
            int w1 = w1(ry0Var.b, lc1Var, rc1Var);
            if (z) {
                while (w1 > 0) {
                    int i2 = ry0Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    ry0Var.b = i3;
                    w1 = w1(i3, lc1Var, rc1Var);
                }
            } else {
                int b = rc1Var.b() - 1;
                int i4 = ry0Var.b;
                while (i4 < b) {
                    int i5 = i4 + 1;
                    int w12 = w1(i5, lc1Var, rc1Var);
                    if (w12 <= w1) {
                        break;
                    }
                    i4 = i5;
                    w1 = w12;
                }
                ry0Var.b = i4;
            }
        }
        t1();
    }

    @Override // androidx.recyclerview.widget.a
    public final void i0() {
        this.M.d();
        this.M.b.clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(int i, int i2) {
        this.M.d();
        this.M.b.clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final void k0(int i, int i2) {
        this.M.d();
        this.M.b.clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final void m0(RecyclerView recyclerView, int i, int i2) {
        this.M.d();
        this.M.b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void n0(lc1 lc1Var, rc1 rc1Var) {
        boolean z = rc1Var.g;
        SparseIntArray sparseIntArray = this.L;
        SparseIntArray sparseIntArray2 = this.K;
        if (z) {
            int G = G();
            for (int i = 0; i < G; i++) {
                tt0 tt0Var = (tt0) F(i).getLayoutParams();
                int e = tt0Var.c.e();
                sparseIntArray2.put(e, tt0Var.h);
                sparseIntArray.put(e, tt0Var.g);
            }
        }
        super.n0(lc1Var, rc1Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void o0(rc1 rc1Var) {
        super.o0(rc1Var);
        this.G = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void o1(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.o1(false);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean q(fc1 fc1Var) {
        return fc1Var instanceof tt0;
    }

    public final void s1(int i) {
        int i2;
        int[] iArr = this.I;
        int i3 = this.H;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.I = iArr;
    }

    public final void t1() {
        View[] viewArr = this.J;
        if (viewArr == null || viewArr.length != this.H) {
            this.J = new View[this.H];
        }
    }

    public final int u1(int i, int i2) {
        if (this.r != 1 || !f1()) {
            int[] iArr = this.I;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.I;
        int i3 = this.H;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int v(rc1 rc1Var) {
        return P0(rc1Var);
    }

    public final int v1(int i, lc1 lc1Var, rc1 rc1Var) {
        if (!rc1Var.g) {
            return this.M.a(i, this.H);
        }
        int b = lc1Var.b(i);
        if (b != -1) {
            return this.M.a(b, this.H);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int w(rc1 rc1Var) {
        return Q0(rc1Var);
    }

    public final int w1(int i, lc1 lc1Var, rc1 rc1Var) {
        if (!rc1Var.g) {
            return this.M.b(i, this.H);
        }
        int i2 = this.L.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = lc1Var.b(i);
        if (b != -1) {
            return this.M.b(b, this.H);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final int x1(int i, lc1 lc1Var, rc1 rc1Var) {
        if (!rc1Var.g) {
            return this.M.c(i);
        }
        int i2 = this.K.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = lc1Var.b(i);
        if (b != -1) {
            return this.M.c(b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int y(rc1 rc1Var) {
        return P0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int y0(int i, lc1 lc1Var, rc1 rc1Var) {
        A1();
        t1();
        return super.y0(i, lc1Var, rc1Var);
    }

    public final void y1(View view, int i, boolean z) {
        int i2;
        int i3;
        tt0 tt0Var = (tt0) view.getLayoutParams();
        Rect rect = tt0Var.d;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) tt0Var).topMargin + ((ViewGroup.MarginLayoutParams) tt0Var).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) tt0Var).leftMargin + ((ViewGroup.MarginLayoutParams) tt0Var).rightMargin;
        int u1 = u1(tt0Var.g, tt0Var.h);
        if (this.r == 1) {
            i3 = a.H(false, u1, i, i5, ((ViewGroup.MarginLayoutParams) tt0Var).width);
            i2 = a.H(true, this.t.j(), this.o, i4, ((ViewGroup.MarginLayoutParams) tt0Var).height);
        } else {
            int H = a.H(false, u1, i, i4, ((ViewGroup.MarginLayoutParams) tt0Var).height);
            int H2 = a.H(true, this.t.j(), this.n, i5, ((ViewGroup.MarginLayoutParams) tt0Var).width);
            i2 = H;
            i3 = H2;
        }
        fc1 fc1Var = (fc1) view.getLayoutParams();
        if (z ? I0(view, i3, i2, fc1Var) : G0(view, i3, i2, fc1Var)) {
            view.measure(i3, i2);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final int z(rc1 rc1Var) {
        return Q0(rc1Var);
    }

    public final void z1(int i) {
        if (i == this.H) {
            return;
        }
        this.G = true;
        if (i < 1) {
            throw new IllegalArgumentException(wk1.d("Span count should be at least 1. Provided ", i));
        }
        this.H = i;
        this.M.d();
        x0();
    }
}
