package androidx.recyclerview.widget;

import a.ec1;
import a.eu1;
import a.fc1;
import a.lc1;
import a.m61;
import a.ml1;
import a.n61;
import a.nf0;
import a.nl1;
import a.pl1;
import a.q30;
import a.qc1;
import a.ql1;
import a.qt1;
import a.rc1;
import a.wx0;
import a.wy0;
import a.xs0;
import a.ys1;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends a implements qc1 {
    public final BitSet A;
    public final eu1 D;
    public final int E;
    public boolean F;
    public boolean G;
    public pl1 H;
    public final Rect I;
    public final ml1 J;
    public final boolean K;
    public int[] L;
    public final nf0 M;
    public final int r;
    public final ql1[] s;
    public final n61 t;
    public final n61 u;
    public final int v;
    public int w;
    public final wx0 x;
    public boolean y;
    public boolean z = false;
    public int B = -1;
    public int C = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = -1;
        this.y = false;
        eu1 eu1Var = new eu1(1);
        this.D = eu1Var;
        this.E = 2;
        this.I = new Rect();
        this.J = new ml1(this);
        this.K = true;
        this.M = new nf0(2, this);
        ec1 R = a.R(context, attributeSet, i, i2);
        int i3 = R.f129a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        m(null);
        if (i3 != this.v) {
            this.v = i3;
            n61 n61Var = this.t;
            this.t = this.u;
            this.u = n61Var;
            x0();
        }
        int i4 = R.b;
        m(null);
        if (i4 != this.r) {
            eu1Var.d();
            x0();
            this.r = i4;
            this.A = new BitSet(this.r);
            this.s = new ql1[this.r];
            for (int i5 = 0; i5 < this.r; i5++) {
                this.s[i5] = new ql1(this, i5);
            }
            x0();
        }
        boolean z = R.c;
        m(null);
        pl1 pl1Var = this.H;
        if (pl1Var != null && pl1Var.j != z) {
            pl1Var.j = z;
        }
        this.y = z;
        x0();
        wx0 wx0Var = new wx0();
        wx0Var.f695a = true;
        wx0Var.f = 0;
        wx0Var.g = 0;
        this.x = wx0Var;
        this.t = n61.b(this, this.v);
        this.u = n61.b(this, 1 - this.v);
    }

    public static int p1(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.a
    public final int A0(int i, lc1 lc1Var, rc1 rc1Var) {
        return l1(i, lc1Var, rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 C() {
        return this.v == 0 ? new nl1(-2, -1) : new nl1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 D(Context context, AttributeSet attributeSet) {
        return new nl1(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.a
    public final void D0(Rect rect, int i, int i2) {
        int r;
        int r2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.v == 1) {
            int height = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.d;
            WeakHashMap weakHashMap = qt1.f501a;
            r2 = a.r(i2, height, ys1.d(recyclerView));
            r = a.r(i, (this.w * this.r) + paddingRight, ys1.e(this.d));
        } else {
            int width = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.d;
            WeakHashMap weakHashMap2 = qt1.f501a;
            r = a.r(i, width, ys1.e(recyclerView2));
            r2 = a.r(i2, (this.w * this.r) + paddingBottom, ys1.d(this.d));
        }
        this.d.setMeasuredDimension(r, r2);
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 E(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new nl1((ViewGroup.MarginLayoutParams) layoutParams) : new nl1(layoutParams);
    }

    @Override // androidx.recyclerview.widget.a
    public final void J0(RecyclerView recyclerView, int i) {
        wy0 wy0Var = new wy0(recyclerView.getContext());
        wy0Var.f696a = i;
        K0(wy0Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean L0() {
        return this.H == null;
    }

    public final int M0(int i) {
        if (G() == 0) {
            return this.z ? 1 : -1;
        }
        return (i < W0()) != this.z ? -1 : 1;
    }

    public final boolean N0() {
        int W0;
        if (G() != 0 && this.E != 0 && this.i) {
            if (this.z) {
                W0 = X0();
                W0();
            } else {
                W0 = W0();
                X0();
            }
            eu1 eu1Var = this.D;
            if (W0 == 0 && b1() != null) {
                eu1Var.d();
                this.h = true;
                x0();
                return true;
            }
        }
        return false;
    }

    public final int O0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        n61 n61Var = this.t;
        boolean z = this.K;
        return q30.x(rc1Var, n61Var, T0(!z), S0(!z), this, this.K);
    }

    public final int P0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        n61 n61Var = this.t;
        boolean z = this.K;
        return q30.y(rc1Var, n61Var, T0(!z), S0(!z), this, this.K, this.z);
    }

    public final int Q0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        n61 n61Var = this.t;
        boolean z = this.K;
        return q30.z(rc1Var, n61Var, T0(!z), S0(!z), this, this.K);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int R0(lc1 lc1Var, wx0 wx0Var, rc1 rc1Var) {
        ql1 ql1Var;
        ?? r6;
        int i;
        int h;
        int e;
        int i2;
        int e2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        int i8 = 1;
        this.A.set(0, this.r, true);
        wx0 wx0Var2 = this.x;
        int i9 = wx0Var2.i ? wx0Var.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : wx0Var.e == 1 ? wx0Var.g + wx0Var.b : wx0Var.f - wx0Var.b;
        int i10 = wx0Var.e;
        for (int i11 = 0; i11 < this.r; i11++) {
            if (!this.s[i11].f494a.isEmpty()) {
                o1(this.s[i11], i10, i9);
            }
        }
        int h2 = this.z ? this.t.h() : this.t.i();
        boolean z = false;
        while (true) {
            int i12 = wx0Var.c;
            if (((i12 < 0 || i12 >= rc1Var.b()) ? i7 : i8) == 0 || (!wx0Var2.i && this.A.isEmpty())) {
                break;
            }
            View view = lc1Var.k(wx0Var.c, Long.MAX_VALUE).f642a;
            wx0Var.c += wx0Var.d;
            nl1 nl1Var = (nl1) view.getLayoutParams();
            int e3 = nl1Var.c.e();
            eu1 eu1Var = this.D;
            int[] iArr = (int[]) eu1Var.b;
            int i13 = (iArr == null || e3 >= iArr.length) ? -1 : iArr[e3];
            if (i13 == -1) {
                if (f1(wx0Var.e)) {
                    i6 = this.r - i8;
                    i5 = -1;
                    i4 = -1;
                } else {
                    i4 = i8;
                    i5 = this.r;
                    i6 = i7;
                }
                ql1 ql1Var2 = null;
                if (wx0Var.e == i8) {
                    int i14 = this.t.i();
                    int i15 = Integer.MAX_VALUE;
                    while (i6 != i5) {
                        ql1 ql1Var3 = this.s[i6];
                        int f = ql1Var3.f(i14);
                        if (f < i15) {
                            i15 = f;
                            ql1Var2 = ql1Var3;
                        }
                        i6 += i4;
                    }
                } else {
                    int h3 = this.t.h();
                    int i16 = Integer.MIN_VALUE;
                    while (i6 != i5) {
                        ql1 ql1Var4 = this.s[i6];
                        int h4 = ql1Var4.h(h3);
                        if (h4 > i16) {
                            ql1Var2 = ql1Var4;
                            i16 = h4;
                        }
                        i6 += i4;
                    }
                }
                ql1Var = ql1Var2;
                eu1Var.e(e3);
                ((int[]) eu1Var.b)[e3] = ql1Var.e;
            } else {
                ql1Var = this.s[i13];
            }
            nl1Var.g = ql1Var;
            if (wx0Var.e == 1) {
                r6 = 0;
                l(view, -1, false);
            } else {
                r6 = 0;
                l(view, 0, false);
            }
            if (this.v == 1) {
                i = 1;
                d1(view, a.H(r6, this.w, this.n, r6, ((ViewGroup.MarginLayoutParams) nl1Var).width), a.H(true, this.q, this.o, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) nl1Var).height));
            } else {
                i = 1;
                d1(view, a.H(true, this.p, this.n, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) nl1Var).width), a.H(false, this.w, this.o, 0, ((ViewGroup.MarginLayoutParams) nl1Var).height));
            }
            if (wx0Var.e == i) {
                e = ql1Var.f(h2);
                h = this.t.e(view) + e;
            } else {
                h = ql1Var.h(h2);
                e = h - this.t.e(view);
            }
            if (wx0Var.e == 1) {
                ql1 ql1Var5 = nl1Var.g;
                ql1Var5.getClass();
                nl1 nl1Var2 = (nl1) view.getLayoutParams();
                nl1Var2.g = ql1Var5;
                ArrayList arrayList = ql1Var5.f494a;
                arrayList.add(view);
                ql1Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    ql1Var5.b = Integer.MIN_VALUE;
                }
                if (nl1Var2.c.l() || nl1Var2.c.o()) {
                    ql1Var5.d = ql1Var5.f.t.e(view) + ql1Var5.d;
                }
            } else {
                ql1 ql1Var6 = nl1Var.g;
                ql1Var6.getClass();
                nl1 nl1Var3 = (nl1) view.getLayoutParams();
                nl1Var3.g = ql1Var6;
                ArrayList arrayList2 = ql1Var6.f494a;
                arrayList2.add(0, view);
                ql1Var6.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    ql1Var6.c = Integer.MIN_VALUE;
                }
                if (nl1Var3.c.l() || nl1Var3.c.o()) {
                    ql1Var6.d = ql1Var6.f.t.e(view) + ql1Var6.d;
                }
            }
            if (c1() && this.v == 1) {
                e2 = this.u.h() - (((this.r - 1) - ql1Var.e) * this.w);
                i2 = e2 - this.u.e(view);
            } else {
                i2 = this.u.i() + (ql1Var.e * this.w);
                e2 = this.u.e(view) + i2;
            }
            if (this.v == 1) {
                a.W(view, i2, e, e2, h);
            } else {
                a.W(view, e, i2, h, e2);
            }
            o1(ql1Var, wx0Var2.e, i9);
            h1(lc1Var, wx0Var2);
            if (wx0Var2.h && view.hasFocusable()) {
                i3 = 0;
                this.A.set(ql1Var.e, false);
            } else {
                i3 = 0;
            }
            i7 = i3;
            i8 = 1;
            z = true;
        }
        int i17 = i7;
        if (!z) {
            h1(lc1Var, wx0Var2);
        }
        int i18 = wx0Var2.e == -1 ? this.t.i() - Z0(this.t.i()) : Y0(this.t.h()) - this.t.h();
        return i18 > 0 ? Math.min(wx0Var.b, i18) : i17;
    }

    public final View S0(boolean z) {
        int i = this.t.i();
        int h = this.t.h();
        View view = null;
        for (int G = G() - 1; G >= 0; G--) {
            View F = F(G);
            int f = this.t.f(F);
            int d = this.t.d(F);
            if (d > i && f < h) {
                if (d <= h || !z) {
                    return F;
                }
                if (view == null) {
                    view = F;
                }
            }
        }
        return view;
    }

    public final View T0(boolean z) {
        int i = this.t.i();
        int h = this.t.h();
        int G = G();
        View view = null;
        for (int i2 = 0; i2 < G; i2++) {
            View F = F(i2);
            int f = this.t.f(F);
            if (this.t.d(F) > i && f < h) {
                if (f >= i || !z) {
                    return F;
                }
                if (view == null) {
                    view = F;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean U() {
        return this.E != 0;
    }

    public final void U0(lc1 lc1Var, rc1 rc1Var, boolean z) {
        int h;
        int Y0 = Y0(Integer.MIN_VALUE);
        if (Y0 != Integer.MIN_VALUE && (h = this.t.h() - Y0) > 0) {
            int i = h - (-l1(-h, lc1Var, rc1Var));
            if (!z || i <= 0) {
                return;
            }
            this.t.n(i);
        }
    }

    public final void V0(lc1 lc1Var, rc1 rc1Var, boolean z) {
        int i;
        int Z0 = Z0(Integer.MAX_VALUE);
        if (Z0 != Integer.MAX_VALUE && (i = Z0 - this.t.i()) > 0) {
            int l1 = i - l1(i, lc1Var, rc1Var);
            if (!z || l1 <= 0) {
                return;
            }
            this.t.n(-l1);
        }
    }

    public final int W0() {
        if (G() == 0) {
            return 0;
        }
        return a.Q(F(0));
    }

    @Override // androidx.recyclerview.widget.a
    public final void X(int i) {
        super.X(i);
        for (int i2 = 0; i2 < this.r; i2++) {
            ql1 ql1Var = this.s[i2];
            int i3 = ql1Var.b;
            if (i3 != Integer.MIN_VALUE) {
                ql1Var.b = i3 + i;
            }
            int i4 = ql1Var.c;
            if (i4 != Integer.MIN_VALUE) {
                ql1Var.c = i4 + i;
            }
        }
    }

    public final int X0() {
        int G = G();
        if (G == 0) {
            return 0;
        }
        return a.Q(F(G - 1));
    }

    @Override // androidx.recyclerview.widget.a
    public final void Y(int i) {
        super.Y(i);
        for (int i2 = 0; i2 < this.r; i2++) {
            ql1 ql1Var = this.s[i2];
            int i3 = ql1Var.b;
            if (i3 != Integer.MIN_VALUE) {
                ql1Var.b = i3 + i;
            }
            int i4 = ql1Var.c;
            if (i4 != Integer.MIN_VALUE) {
                ql1Var.c = i4 + i;
            }
        }
    }

    public final int Y0(int i) {
        int f = this.s[0].f(i);
        for (int i2 = 1; i2 < this.r; i2++) {
            int f2 = this.s[i2].f(i);
            if (f2 > f) {
                f = f2;
            }
        }
        return f;
    }

    @Override // androidx.recyclerview.widget.a
    public final void Z() {
        this.D.d();
        for (int i = 0; i < this.r; i++) {
            this.s[i].b();
        }
    }

    public final int Z0(int i) {
        int h = this.s[0].h(i);
        for (int i2 = 1; i2 < this.r; i2++) {
            int h2 = this.s[i2].h(i);
            if (h2 < h) {
                h = h2;
            }
        }
        return h;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(int i, int i2, int i3) {
        int i4;
        int i5;
        int X0 = this.z ? X0() : W0();
        if (i3 != 8) {
            i4 = i + i2;
        } else {
            if (i >= i2) {
                i4 = i + 1;
                i5 = i2;
                eu1 eu1Var = this.D;
                eu1Var.g(i5);
                if (i3 != 1) {
                    eu1Var.i(i, i2);
                } else if (i3 == 2) {
                    eu1Var.j(i, i2);
                } else if (i3 == 8) {
                    eu1Var.j(i, 1);
                    eu1Var.i(i2, 1);
                }
                if (i4 > X0) {
                    return;
                }
                if (i5 <= (this.z ? W0() : X0())) {
                    x0();
                    return;
                }
                return;
            }
            i4 = i2 + 1;
        }
        i5 = i;
        eu1 eu1Var2 = this.D;
        eu1Var2.g(i5);
        if (i3 != 1) {
        }
        if (i4 > X0) {
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void b0(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.M);
        }
        for (int i = 0; i < this.r; i++) {
            this.s[i].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View b1() {
        int G = G();
        int i = G - 1;
        BitSet bitSet = new BitSet(this.r);
        bitSet.set(0, this.r, true);
        char c = (this.v == 1 && c1()) ? (char) 1 : (char) 65535;
        if (this.z) {
            G = -1;
        } else {
            i = 0;
        }
        int i2 = i < G ? 1 : -1;
        while (i != G) {
            View F = F(i);
            nl1 nl1Var = (nl1) F.getLayoutParams();
            if (bitSet.get(nl1Var.g.e)) {
                ql1 ql1Var = nl1Var.g;
                if (this.z) {
                    int i3 = ql1Var.c;
                    if (i3 == Integer.MIN_VALUE) {
                        ql1Var.a();
                        i3 = ql1Var.c;
                    }
                    if (i3 < this.t.h()) {
                        ArrayList arrayList = ql1Var.f494a;
                        ((nl1) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return F;
                    }
                    bitSet.clear(nl1Var.g.e);
                } else {
                    int i4 = ql1Var.b;
                    if (i4 == Integer.MIN_VALUE) {
                        View view = (View) ql1Var.f494a.get(0);
                        nl1 nl1Var2 = (nl1) view.getLayoutParams();
                        ql1Var.b = ql1Var.f.t.f(view);
                        nl1Var2.getClass();
                        i4 = ql1Var.b;
                    }
                    if (i4 > this.t.i()) {
                        ((nl1) ((View) ql1Var.f494a.get(0)).getLayoutParams()).getClass();
                        return F;
                    }
                    bitSet.clear(nl1Var.g.e);
                }
            }
            i += i2;
            if (i != G) {
                View F2 = F(i);
                if (this.z) {
                    int d = this.t.d(F);
                    int d2 = this.t.d(F2);
                    if (d < d2) {
                        return F;
                    }
                    if (d == d2) {
                        if ((nl1Var.g.e - ((nl1) F2.getLayoutParams()).g.e >= 0) == (c >= 0)) {
                            return F;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int f = this.t.f(F);
                    int f2 = this.t.f(F2);
                    if (f > f2) {
                        return F;
                    }
                    if (f == f2) {
                        if ((nl1Var.g.e - ((nl1) F2.getLayoutParams()).g.e >= 0) == (c >= 0)) {
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x004b, code lost:
    
        if (r8.v == 1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0050, code lost:
    
        if (r8.v == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x005d, code lost:
    
        if (c1() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x006a, code lost:
    
        if (c1() == false) goto L46;
     */
    @Override // androidx.recyclerview.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View c0(View view, int i, lc1 lc1Var, rc1 rc1Var) {
        View F;
        int i2;
        if (G() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView == null || (F = recyclerView.F(view)) == null || this.c.j(F)) {
            F = null;
        }
        if (F == null) {
            return null;
        }
        k1();
        if (i == 1) {
            if (this.v != 1) {
            }
            i2 = -1;
        } else if (i == 2) {
            if (this.v != 1) {
            }
            i2 = 1;
        } else if (i != 17) {
            if (i != 33) {
                if (i == 66) {
                }
            }
            i2 = Integer.MIN_VALUE;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        nl1 nl1Var = (nl1) F.getLayoutParams();
        nl1Var.getClass();
        ql1 ql1Var = nl1Var.g;
        int X0 = i2 == 1 ? X0() : W0();
        n1(X0, rc1Var);
        m1(i2);
        wx0 wx0Var = this.x;
        wx0Var.c = wx0Var.d + X0;
        wx0Var.b = (int) (this.t.j() * 0.33333334f);
        wx0Var.h = true;
        wx0Var.f695a = false;
        R0(lc1Var, wx0Var, rc1Var);
        this.F = this.z;
        View g = ql1Var.g(X0, i2);
        if (g != null && g != F) {
            return g;
        }
        if (f1(i2)) {
            for (int i3 = this.r - 1; i3 >= 0; i3--) {
                View g2 = this.s[i3].g(X0, i2);
                if (g2 != null && g2 != F) {
                    return g2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.r; i4++) {
                View g3 = this.s[i4].g(X0, i2);
                if (g3 != null && g3 != F) {
                    return g3;
                }
            }
        }
        boolean z = (this.y ^ true) == (i2 == -1);
        View B = B(z ? ql1Var.c() : ql1Var.d());
        if (B != null && B != F) {
            return B;
        }
        if (f1(i2)) {
            for (int i5 = this.r - 1; i5 >= 0; i5--) {
                if (i5 != ql1Var.e) {
                    View B2 = B(z ? this.s[i5].c() : this.s[i5].d());
                    if (B2 != null && B2 != F) {
                        return B2;
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < this.r; i6++) {
                View B3 = B(z ? this.s[i6].c() : this.s[i6].d());
                if (B3 != null && B3 != F) {
                    return B3;
                }
            }
        }
        return null;
    }

    public final boolean c1() {
        return P() == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(AccessibilityEvent accessibilityEvent) {
        super.d0(accessibilityEvent);
        if (G() > 0) {
            View T0 = T0(false);
            View S0 = S0(false);
            if (T0 == null || S0 == null) {
                return;
            }
            int Q = a.Q(T0);
            int Q2 = a.Q(S0);
            if (Q < Q2) {
                accessibilityEvent.setFromIndex(Q);
                accessibilityEvent.setToIndex(Q2);
            } else {
                accessibilityEvent.setFromIndex(Q2);
                accessibilityEvent.setToIndex(Q);
            }
        }
    }

    public final void d1(View view, int i, int i2) {
        Rect rect = this.I;
        n(view, rect);
        nl1 nl1Var = (nl1) view.getLayoutParams();
        int p1 = p1(i, ((ViewGroup.MarginLayoutParams) nl1Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) nl1Var).rightMargin + rect.right);
        int p12 = p1(i2, ((ViewGroup.MarginLayoutParams) nl1Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) nl1Var).bottomMargin + rect.bottom);
        if (G0(view, p1, p12, nl1Var)) {
            view.measure(p1, p12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:267:0x0429, code lost:
    
        if (N0() != false) goto L262;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(lc1 lc1Var, rc1 rc1Var, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        pl1 pl1Var;
        int i5;
        int i6;
        pl1 pl1Var2 = this.H;
        ml1 ml1Var = this.J;
        if (!(pl1Var2 == null && this.B == -1) && rc1Var.b() == 0) {
            t0(lc1Var);
            ml1Var.a();
            return;
        }
        boolean z2 = true;
        boolean z3 = (ml1Var.e && this.B == -1 && this.H == null) ? false : true;
        eu1 eu1Var = this.D;
        StaggeredGridLayoutManager staggeredGridLayoutManager = ml1Var.g;
        if (z3) {
            ml1Var.a();
            pl1 pl1Var3 = this.H;
            if (pl1Var3 != null) {
                int i7 = pl1Var3.e;
                if (i7 > 0) {
                    if (i7 == this.r) {
                        for (int i8 = 0; i8 < this.r; i8++) {
                            this.s[i8].b();
                            pl1 pl1Var4 = this.H;
                            int i9 = pl1Var4.f[i8];
                            if (i9 != Integer.MIN_VALUE) {
                                i9 += pl1Var4.k ? this.t.h() : this.t.i();
                            }
                            ql1 ql1Var = this.s[i8];
                            ql1Var.b = i9;
                            ql1Var.c = i9;
                        }
                    } else {
                        pl1Var3.f = null;
                        pl1Var3.e = 0;
                        pl1Var3.g = 0;
                        pl1Var3.h = null;
                        pl1Var3.i = null;
                        pl1Var3.c = pl1Var3.d;
                    }
                }
                pl1 pl1Var5 = this.H;
                this.G = pl1Var5.l;
                boolean z4 = pl1Var5.j;
                m(null);
                pl1 pl1Var6 = this.H;
                if (pl1Var6 != null && pl1Var6.j != z4) {
                    pl1Var6.j = z4;
                }
                this.y = z4;
                x0();
                k1();
                pl1 pl1Var7 = this.H;
                int i10 = pl1Var7.c;
                if (i10 != -1) {
                    this.B = i10;
                    ml1Var.c = pl1Var7.k;
                } else {
                    ml1Var.c = this.z;
                }
                if (pl1Var7.g > 1) {
                    eu1Var.b = pl1Var7.h;
                    eu1Var.c = pl1Var7.i;
                }
            } else {
                k1();
                ml1Var.c = this.z;
            }
            if (!rc1Var.g && (i6 = this.B) != -1) {
                if (i6 < 0 || i6 >= rc1Var.b()) {
                    this.B = -1;
                    this.C = Integer.MIN_VALUE;
                } else {
                    pl1 pl1Var8 = this.H;
                    if (pl1Var8 == null || pl1Var8.c == -1 || pl1Var8.e < 1) {
                        View B = B(this.B);
                        if (B != null) {
                            ml1Var.f381a = this.z ? X0() : W0();
                            if (this.C != Integer.MIN_VALUE) {
                                if (ml1Var.c) {
                                    ml1Var.b = (this.t.h() - this.C) - this.t.d(B);
                                } else {
                                    ml1Var.b = (this.t.i() + this.C) - this.t.f(B);
                                }
                            } else if (this.t.e(B) > this.t.j()) {
                                ml1Var.b = ml1Var.c ? this.t.h() : this.t.i();
                            } else {
                                int f = this.t.f(B) - this.t.i();
                                if (f < 0) {
                                    ml1Var.b = -f;
                                } else {
                                    int h = this.t.h() - this.t.d(B);
                                    if (h < 0) {
                                        ml1Var.b = h;
                                    } else {
                                        ml1Var.b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        } else {
                            int i11 = this.B;
                            ml1Var.f381a = i11;
                            int i12 = this.C;
                            if (i12 == Integer.MIN_VALUE) {
                                boolean z5 = M0(i11) == 1;
                                ml1Var.c = z5;
                                ml1Var.b = z5 ? staggeredGridLayoutManager.t.h() : staggeredGridLayoutManager.t.i();
                            } else if (ml1Var.c) {
                                ml1Var.b = staggeredGridLayoutManager.t.h() - i12;
                            } else {
                                ml1Var.b = staggeredGridLayoutManager.t.i() + i12;
                            }
                            ml1Var.d = true;
                        }
                    } else {
                        ml1Var.b = Integer.MIN_VALUE;
                        ml1Var.f381a = this.B;
                    }
                    ml1Var.e = true;
                }
            }
            if (this.F) {
                int b = rc1Var.b();
                for (int G = G() - 1; G >= 0; G--) {
                    i5 = a.Q(F(G));
                    if (i5 >= 0 && i5 < b) {
                        break;
                    }
                }
                i5 = 0;
                ml1Var.f381a = i5;
                ml1Var.b = Integer.MIN_VALUE;
                ml1Var.e = true;
            } else {
                int b2 = rc1Var.b();
                int G2 = G();
                for (int i13 = 0; i13 < G2; i13++) {
                    int Q = a.Q(F(i13));
                    if (Q >= 0 && Q < b2) {
                        i5 = Q;
                        break;
                    }
                }
                i5 = 0;
                ml1Var.f381a = i5;
                ml1Var.b = Integer.MIN_VALUE;
                ml1Var.e = true;
            }
        }
        if (this.H == null && this.B == -1 && (ml1Var.c != this.F || c1() != this.G)) {
            eu1Var.d();
            ml1Var.d = true;
        }
        if (G() > 0 && ((pl1Var = this.H) == null || pl1Var.e < 1)) {
            if (ml1Var.d) {
                for (int i14 = 0; i14 < this.r; i14++) {
                    this.s[i14].b();
                    int i15 = ml1Var.b;
                    if (i15 != Integer.MIN_VALUE) {
                        ql1 ql1Var2 = this.s[i14];
                        ql1Var2.b = i15;
                        ql1Var2.c = i15;
                    }
                }
            } else if (z3 || ml1Var.f == null) {
                for (int i16 = 0; i16 < this.r; i16++) {
                    ql1 ql1Var3 = this.s[i16];
                    boolean z6 = this.z;
                    int i17 = ml1Var.b;
                    int f2 = z6 ? ql1Var3.f(Integer.MIN_VALUE) : ql1Var3.h(Integer.MIN_VALUE);
                    ql1Var3.b();
                    if (f2 != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = ql1Var3.f;
                        if ((!z6 || f2 >= staggeredGridLayoutManager2.t.h()) && (z6 || f2 <= staggeredGridLayoutManager2.t.i())) {
                            if (i17 != Integer.MIN_VALUE) {
                                f2 += i17;
                            }
                            ql1Var3.c = f2;
                            ql1Var3.b = f2;
                        }
                    }
                }
                ql1[] ql1VarArr = this.s;
                int length = ql1VarArr.length;
                int[] iArr = ml1Var.f;
                if (iArr == null || iArr.length < length) {
                    ml1Var.f = new int[staggeredGridLayoutManager.s.length];
                }
                for (int i18 = 0; i18 < length; i18++) {
                    ml1Var.f[i18] = ql1VarArr[i18].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i19 = 0; i19 < this.r; i19++) {
                    ql1 ql1Var4 = this.s[i19];
                    ql1Var4.b();
                    int i20 = ml1Var.f[i19];
                    ql1Var4.b = i20;
                    ql1Var4.c = i20;
                }
            }
        }
        A(lc1Var);
        wx0 wx0Var = this.x;
        wx0Var.f695a = false;
        int j = this.u.j();
        this.w = j / this.r;
        m61 m61Var = (m61) this.u;
        int i21 = m61Var.d;
        a aVar = m61Var.f404a;
        switch (i21) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i = aVar.n;
                break;
            default:
                i = aVar.o;
                break;
        }
        View.MeasureSpec.makeMeasureSpec(j, i);
        n1(ml1Var.f381a, rc1Var);
        if (ml1Var.c) {
            m1(-1);
            R0(lc1Var, wx0Var, rc1Var);
            m1(1);
            wx0Var.c = ml1Var.f381a + wx0Var.d;
            R0(lc1Var, wx0Var, rc1Var);
        } else {
            m1(1);
            R0(lc1Var, wx0Var, rc1Var);
            m1(-1);
            wx0Var.c = ml1Var.f381a + wx0Var.d;
            R0(lc1Var, wx0Var, rc1Var);
        }
        m61 m61Var2 = (m61) this.u;
        int i22 = m61Var2.d;
        a aVar2 = m61Var2.f404a;
        switch (i22) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i2 = aVar2.n;
                break;
            default:
                i2 = aVar2.o;
                break;
        }
        if (i2 != 1073741824) {
            int G3 = G();
            float f3 = 0.0f;
            for (int i23 = 0; i23 < G3; i23++) {
                View F = F(i23);
                float e = this.u.e(F);
                if (e >= f3) {
                    ((nl1) F.getLayoutParams()).getClass();
                    f3 = Math.max(f3, e);
                }
            }
            int i24 = this.w;
            int round = Math.round(f3 * this.r);
            n61 n61Var = this.u;
            m61 m61Var3 = (m61) n61Var;
            int i25 = m61Var3.d;
            a aVar3 = m61Var3.f404a;
            switch (i25) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    i3 = aVar3.n;
                    break;
                default:
                    i3 = aVar3.o;
                    break;
            }
            if (i3 == Integer.MIN_VALUE) {
                round = Math.min(round, n61Var.j());
            }
            this.w = round / this.r;
            m61 m61Var4 = (m61) this.u;
            int i26 = m61Var4.d;
            a aVar4 = m61Var4.f404a;
            switch (i26) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    i4 = aVar4.n;
                    break;
                default:
                    i4 = aVar4.o;
                    break;
            }
            View.MeasureSpec.makeMeasureSpec(round, i4);
            if (this.w != i24) {
                for (int i27 = 0; i27 < G3; i27++) {
                    View F2 = F(i27);
                    nl1 nl1Var = (nl1) F2.getLayoutParams();
                    nl1Var.getClass();
                    if (c1() && this.v == 1) {
                        int i28 = -((this.r - 1) - nl1Var.g.e);
                        F2.offsetLeftAndRight((this.w * i28) - (i28 * i24));
                    } else {
                        int i29 = nl1Var.g.e;
                        int i30 = this.w * i29;
                        int i31 = i29 * i24;
                        if (this.v == 1) {
                            F2.offsetLeftAndRight(i30 - i31);
                        } else {
                            F2.offsetTopAndBottom(i30 - i31);
                        }
                    }
                }
            }
        }
        if (G() > 0) {
            if (this.z) {
                U0(lc1Var, rc1Var, true);
                V0(lc1Var, rc1Var, false);
            } else {
                V0(lc1Var, rc1Var, true);
                U0(lc1Var, rc1Var, false);
            }
        }
        if (z && !rc1Var.g && this.E != 0 && G() > 0 && b1() != null) {
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.M);
            }
        }
        z2 = false;
        if (rc1Var.g) {
            ml1Var.a();
        }
        this.F = ml1Var.c;
        this.G = c1();
        if (z2) {
            ml1Var.a();
            e1(lc1Var, rc1Var, false);
        }
    }

    @Override // a.qc1
    public final PointF f(int i) {
        int M0 = M0(i);
        PointF pointF = new PointF();
        if (M0 == 0) {
            return null;
        }
        if (this.v == 0) {
            pointF.x = M0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = M0;
        }
        return pointF;
    }

    public final boolean f1(int i) {
        if (this.v == 0) {
            return (i == -1) != this.z;
        }
        return ((i == -1) == this.z) == c1();
    }

    public final void g1(int i, rc1 rc1Var) {
        int W0;
        int i2;
        if (i > 0) {
            W0 = X0();
            i2 = 1;
        } else {
            W0 = W0();
            i2 = -1;
        }
        wx0 wx0Var = this.x;
        wx0Var.f695a = true;
        n1(W0, rc1Var);
        m1(i2);
        wx0Var.c = W0 + wx0Var.d;
        wx0Var.b = Math.abs(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final void h0(int i, int i2) {
        a1(i, i2, 1);
    }

    public final void h1(lc1 lc1Var, wx0 wx0Var) {
        if (!wx0Var.f695a || wx0Var.i) {
            return;
        }
        if (wx0Var.b == 0) {
            if (wx0Var.e == -1) {
                i1(wx0Var.g, lc1Var);
                return;
            } else {
                j1(wx0Var.f, lc1Var);
                return;
            }
        }
        int i = 1;
        if (wx0Var.e == -1) {
            int i2 = wx0Var.f;
            int h = this.s[0].h(i2);
            while (i < this.r) {
                int h2 = this.s[i].h(i2);
                if (h2 > h) {
                    h = h2;
                }
                i++;
            }
            int i3 = i2 - h;
            i1(i3 < 0 ? wx0Var.g : wx0Var.g - Math.min(i3, wx0Var.b), lc1Var);
            return;
        }
        int i4 = wx0Var.g;
        int f = this.s[0].f(i4);
        while (i < this.r) {
            int f2 = this.s[i].f(i4);
            if (f2 < f) {
                f = f2;
            }
            i++;
        }
        int i5 = f - wx0Var.g;
        j1(i5 < 0 ? wx0Var.f : Math.min(i5, wx0Var.b) + wx0Var.f, lc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void i0() {
        this.D.d();
        x0();
    }

    public final void i1(int i, lc1 lc1Var) {
        for (int G = G() - 1; G >= 0; G--) {
            View F = F(G);
            if (this.t.f(F) < i || this.t.m(F) < i) {
                return;
            }
            nl1 nl1Var = (nl1) F.getLayoutParams();
            nl1Var.getClass();
            if (nl1Var.g.f494a.size() == 1) {
                return;
            }
            ql1 ql1Var = nl1Var.g;
            ArrayList arrayList = ql1Var.f494a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            nl1 nl1Var2 = (nl1) view.getLayoutParams();
            nl1Var2.g = null;
            if (nl1Var2.c.l() || nl1Var2.c.o()) {
                ql1Var.d -= ql1Var.f.t.e(view);
            }
            if (size == 1) {
                ql1Var.b = Integer.MIN_VALUE;
            }
            ql1Var.c = Integer.MIN_VALUE;
            v0(F, lc1Var);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(int i, int i2) {
        a1(i, i2, 8);
    }

    public final void j1(int i, lc1 lc1Var) {
        while (G() > 0) {
            View F = F(0);
            if (this.t.d(F) > i || this.t.l(F) > i) {
                return;
            }
            nl1 nl1Var = (nl1) F.getLayoutParams();
            nl1Var.getClass();
            if (nl1Var.g.f494a.size() == 1) {
                return;
            }
            ql1 ql1Var = nl1Var.g;
            ArrayList arrayList = ql1Var.f494a;
            View view = (View) arrayList.remove(0);
            nl1 nl1Var2 = (nl1) view.getLayoutParams();
            nl1Var2.g = null;
            if (arrayList.size() == 0) {
                ql1Var.c = Integer.MIN_VALUE;
            }
            if (nl1Var2.c.l() || nl1Var2.c.o()) {
                ql1Var.d -= ql1Var.f.t.e(view);
            }
            ql1Var.b = Integer.MIN_VALUE;
            v0(F, lc1Var);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void k0(int i, int i2) {
        a1(i, i2, 2);
    }

    public final void k1() {
        if (this.v == 1 || !c1()) {
            this.z = this.y;
        } else {
            this.z = !this.y;
        }
    }

    public final int l1(int i, lc1 lc1Var, rc1 rc1Var) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        g1(i, rc1Var);
        wx0 wx0Var = this.x;
        int R0 = R0(lc1Var, wx0Var, rc1Var);
        if (wx0Var.b >= R0) {
            i = i < 0 ? -R0 : R0;
        }
        this.t.n(-i);
        this.F = this.z;
        wx0Var.b = 0;
        h1(lc1Var, wx0Var);
        return i;
    }

    @Override // androidx.recyclerview.widget.a
    public final void m(String str) {
        if (this.H == null) {
            super.m(str);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void m0(RecyclerView recyclerView, int i, int i2) {
        a1(i, i2, 4);
    }

    public final void m1(int i) {
        wx0 wx0Var = this.x;
        wx0Var.e = i;
        wx0Var.d = this.z != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void n0(lc1 lc1Var, rc1 rc1Var) {
        e1(lc1Var, rc1Var, true);
    }

    public final void n1(int i, rc1 rc1Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        wx0 wx0Var = this.x;
        boolean z = false;
        wx0Var.b = 0;
        wx0Var.c = i;
        wy0 wy0Var = this.g;
        if (!(wy0Var != null && wy0Var.e) || (i5 = rc1Var.f507a) == -1) {
            i2 = 0;
            i3 = 0;
        } else {
            if (this.z == (i5 < i)) {
                i2 = this.t.j();
                i3 = 0;
            } else {
                i3 = this.t.j();
                i2 = 0;
            }
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView == null || !recyclerView.j) {
            wx0Var.g = this.t.g() + i2;
            wx0Var.f = -i3;
        } else {
            wx0Var.f = this.t.i() - i3;
            wx0Var.g = this.t.h() + i2;
        }
        wx0Var.h = false;
        wx0Var.f695a = true;
        n61 n61Var = this.t;
        m61 m61Var = (m61) n61Var;
        int i6 = m61Var.d;
        a aVar = m61Var.f404a;
        switch (i6) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i4 = aVar.n;
                break;
            default:
                i4 = aVar.o;
                break;
        }
        if (i4 == 0 && n61Var.g() == 0) {
            z = true;
        }
        wx0Var.i = z;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        return this.v == 0;
    }

    @Override // androidx.recyclerview.widget.a
    public final void o0(rc1 rc1Var) {
        this.B = -1;
        this.C = Integer.MIN_VALUE;
        this.H = null;
        this.J.a();
    }

    public final void o1(ql1 ql1Var, int i, int i2) {
        int i3 = ql1Var.d;
        int i4 = ql1Var.e;
        if (i != -1) {
            int i5 = ql1Var.c;
            if (i5 == Integer.MIN_VALUE) {
                ql1Var.a();
                i5 = ql1Var.c;
            }
            if (i5 - i3 >= i2) {
                this.A.set(i4, false);
                return;
            }
            return;
        }
        int i6 = ql1Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ql1Var.f494a.get(0);
            nl1 nl1Var = (nl1) view.getLayoutParams();
            ql1Var.b = ql1Var.f.t.f(view);
            nl1Var.getClass();
            i6 = ql1Var.b;
        }
        if (i6 + i3 <= i2) {
            this.A.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean p() {
        return this.v == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void p0(Parcelable parcelable) {
        if (parcelable instanceof pl1) {
            pl1 pl1Var = (pl1) parcelable;
            this.H = pl1Var;
            if (this.B != -1) {
                pl1Var.f = null;
                pl1Var.e = 0;
                pl1Var.c = -1;
                pl1Var.d = -1;
                pl1Var.f = null;
                pl1Var.e = 0;
                pl1Var.g = 0;
                pl1Var.h = null;
                pl1Var.i = null;
            }
            x0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean q(fc1 fc1Var) {
        return fc1Var instanceof nl1;
    }

    @Override // androidx.recyclerview.widget.a
    public final Parcelable q0() {
        int h;
        int i;
        int[] iArr;
        pl1 pl1Var = this.H;
        if (pl1Var != null) {
            pl1 pl1Var2 = new pl1();
            pl1Var2.e = pl1Var.e;
            pl1Var2.c = pl1Var.c;
            pl1Var2.d = pl1Var.d;
            pl1Var2.f = pl1Var.f;
            pl1Var2.g = pl1Var.g;
            pl1Var2.h = pl1Var.h;
            pl1Var2.j = pl1Var.j;
            pl1Var2.k = pl1Var.k;
            pl1Var2.l = pl1Var.l;
            pl1Var2.i = pl1Var.i;
            return pl1Var2;
        }
        pl1 pl1Var3 = new pl1();
        pl1Var3.j = this.y;
        pl1Var3.k = this.F;
        pl1Var3.l = this.G;
        eu1 eu1Var = this.D;
        if (eu1Var == null || (iArr = (int[]) eu1Var.b) == null) {
            pl1Var3.g = 0;
        } else {
            pl1Var3.h = iArr;
            pl1Var3.g = iArr.length;
            pl1Var3.i = (List) eu1Var.c;
        }
        if (G() > 0) {
            pl1Var3.c = this.F ? X0() : W0();
            View S0 = this.z ? S0(true) : T0(true);
            pl1Var3.d = S0 != null ? a.Q(S0) : -1;
            int i2 = this.r;
            pl1Var3.e = i2;
            pl1Var3.f = new int[i2];
            for (int i3 = 0; i3 < this.r; i3++) {
                if (this.F) {
                    h = this.s[i3].f(Integer.MIN_VALUE);
                    if (h != Integer.MIN_VALUE) {
                        i = this.t.h();
                        h -= i;
                        pl1Var3.f[i3] = h;
                    } else {
                        pl1Var3.f[i3] = h;
                    }
                } else {
                    h = this.s[i3].h(Integer.MIN_VALUE);
                    if (h != Integer.MIN_VALUE) {
                        i = this.t.i();
                        h -= i;
                        pl1Var3.f[i3] = h;
                    } else {
                        pl1Var3.f[i3] = h;
                    }
                }
            }
        } else {
            pl1Var3.c = -1;
            pl1Var3.d = -1;
            pl1Var3.e = 0;
        }
        return pl1Var3;
    }

    @Override // androidx.recyclerview.widget.a
    public final void r0(int i) {
        if (i == 0) {
            N0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void s(int i, int i2, rc1 rc1Var, xs0 xs0Var) {
        wx0 wx0Var;
        int f;
        int i3;
        if (this.v != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        g1(i, rc1Var);
        int[] iArr = this.L;
        if (iArr == null || iArr.length < this.r) {
            this.L = new int[this.r];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.r;
            wx0Var = this.x;
            if (i4 >= i6) {
                break;
            }
            if (wx0Var.d == -1) {
                f = wx0Var.f;
                i3 = this.s[i4].h(f);
            } else {
                f = this.s[i4].f(wx0Var.g);
                i3 = wx0Var.g;
            }
            int i7 = f - i3;
            if (i7 >= 0) {
                this.L[i5] = i7;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.L, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = wx0Var.c;
            if (i9 < 0 || i9 >= rc1Var.b()) {
                return;
            }
            xs0Var.a(wx0Var.c, this.L[i8]);
            wx0Var.c += wx0Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(rc1 rc1Var) {
        return O0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int v(rc1 rc1Var) {
        return P0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int w(rc1 rc1Var) {
        return Q0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int x(rc1 rc1Var) {
        return O0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int y(rc1 rc1Var) {
        return P0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int y0(int i, lc1 lc1Var, rc1 rc1Var) {
        return l1(i, lc1Var, rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int z(rc1 rc1Var) {
        return Q0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void z0(int i) {
        pl1 pl1Var = this.H;
        if (pl1Var != null && pl1Var.c != i) {
            pl1Var.f = null;
            pl1Var.e = 0;
            pl1Var.c = -1;
            pl1Var.d = -1;
        }
        this.B = i;
        this.C = Integer.MIN_VALUE;
        x0();
    }
}
