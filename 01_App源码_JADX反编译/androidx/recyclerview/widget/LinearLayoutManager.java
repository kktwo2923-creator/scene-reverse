package androidx.recyclerview.widget;

import a.ec1;
import a.fc1;
import a.lc1;
import a.m61;
import a.n61;
import a.q30;
import a.qc1;
import a.rc1;
import a.ry0;
import a.sy0;
import a.ty0;
import a.uy0;
import a.vc1;
import a.wk1;
import a.wy0;
import a.xs0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends a implements qc1 {
    public int A;
    public uy0 B;
    public final ry0 C;
    public final sy0 D;
    public final int E;
    public final int[] F;
    public int r;
    public ty0 s;
    public m61 t;
    public boolean u;
    public final boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    public LinearLayoutManager(int i) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = null;
        this.C = new ry0();
        this.D = new sy0();
        this.E = 2;
        this.F = new int[2];
        n1(i);
        m(null);
        if (this.v) {
            this.v = false;
            x0();
        }
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.r = 1;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = true;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = null;
        this.C = new ry0();
        this.D = new sy0();
        this.E = 2;
        this.F = new int[2];
        ec1 R = a.R(context, attributeSet, i, i2);
        n1(R.f129a);
        boolean z = R.c;
        m(null);
        if (z != this.v) {
            this.v = z;
            x0();
        }
        o1(R.d);
    }

    @Override // androidx.recyclerview.widget.a
    public int A0(int i, lc1 lc1Var, rc1 rc1Var) {
        if (this.r == 0) {
            return 0;
        }
        return l1(i, lc1Var, rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final View B(int i) {
        int G = G();
        if (G == 0) {
            return null;
        }
        int Q = i - a.Q(F(0));
        if (Q >= 0 && Q < G) {
            View F = F(Q);
            if (a.Q(F) == i) {
                return F;
            }
        }
        return super.B(i);
    }

    @Override // androidx.recyclerview.widget.a
    public fc1 C() {
        return new fc1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean H0() {
        if (this.o == 1073741824 || this.n == 1073741824) {
            return false;
        }
        int G = G();
        for (int i = 0; i < G; i++) {
            ViewGroup.LayoutParams layoutParams = F(i).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.a
    public void J0(RecyclerView recyclerView, int i) {
        wy0 wy0Var = new wy0(recyclerView.getContext());
        wy0Var.f696a = i;
        K0(wy0Var);
    }

    @Override // androidx.recyclerview.widget.a
    public boolean L0() {
        return this.B == null && this.u == this.x;
    }

    public void M0(rc1 rc1Var, int[] iArr) {
        int i;
        int j = rc1Var.f507a != -1 ? this.t.j() : 0;
        if (this.s.f == -1) {
            i = 0;
        } else {
            i = j;
            j = 0;
        }
        iArr[0] = j;
        iArr[1] = i;
    }

    public void N0(rc1 rc1Var, ty0 ty0Var, xs0 xs0Var) {
        int i = ty0Var.d;
        if (i < 0 || i >= rc1Var.b()) {
            return;
        }
        xs0Var.a(i, Math.max(0, ty0Var.g));
    }

    public final int O0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        S0();
        return q30.x(rc1Var, this.t, V0(!this.y), U0(!this.y), this, this.y);
    }

    public final int P0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        S0();
        return q30.y(rc1Var, this.t, V0(!this.y), U0(!this.y), this, this.y, this.w);
    }

    public final int Q0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        S0();
        return q30.z(rc1Var, this.t, V0(!this.y), U0(!this.y), this, this.y);
    }

    public final int R0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.r == 1) ? 1 : Integer.MIN_VALUE : this.r == 0 ? 1 : Integer.MIN_VALUE : this.r == 1 ? -1 : Integer.MIN_VALUE : this.r == 0 ? -1 : Integer.MIN_VALUE : (this.r != 1 && f1()) ? -1 : 1 : (this.r != 1 && f1()) ? 1 : -1;
    }

    public final void S0() {
        if (this.s == null) {
            ty0 ty0Var = new ty0();
            ty0Var.f601a = true;
            ty0Var.h = 0;
            ty0Var.i = 0;
            ty0Var.k = null;
            this.s = ty0Var;
        }
    }

    public final int T0(lc1 lc1Var, ty0 ty0Var, rc1 rc1Var, boolean z) {
        int i;
        int i2 = ty0Var.c;
        int i3 = ty0Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                ty0Var.g = i3 + i2;
            }
            i1(lc1Var, ty0Var);
        }
        int i4 = ty0Var.c + ty0Var.h;
        while (true) {
            if ((!ty0Var.l && i4 <= 0) || (i = ty0Var.d) < 0 || i >= rc1Var.b()) {
                break;
            }
            sy0 sy0Var = this.D;
            sy0Var.f565a = 0;
            sy0Var.b = false;
            sy0Var.c = false;
            sy0Var.d = false;
            g1(lc1Var, rc1Var, ty0Var, sy0Var);
            if (!sy0Var.b) {
                int i5 = ty0Var.b;
                int i6 = sy0Var.f565a;
                ty0Var.b = (ty0Var.f * i6) + i5;
                if (!sy0Var.c || ty0Var.k != null || !rc1Var.g) {
                    ty0Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = ty0Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    ty0Var.g = i8;
                    int i9 = ty0Var.c;
                    if (i9 < 0) {
                        ty0Var.g = i8 + i9;
                    }
                    i1(lc1Var, ty0Var);
                }
                if (z && sy0Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - ty0Var.c;
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean U() {
        return true;
    }

    public final View U0(boolean z) {
        return this.w ? Z0(0, G(), z) : Z0(G() - 1, -1, z);
    }

    public final View V0(boolean z) {
        return this.w ? Z0(G() - 1, -1, z) : Z0(0, G(), z);
    }

    public final int W0() {
        View Z0 = Z0(0, G(), false);
        if (Z0 == null) {
            return -1;
        }
        return a.Q(Z0);
    }

    public final int X0() {
        View Z0 = Z0(G() - 1, -1, false);
        if (Z0 == null) {
            return -1;
        }
        return a.Q(Z0);
    }

    public final View Y0(int i, int i2) {
        int i3;
        int i4;
        S0();
        if (i2 <= i && i2 >= i) {
            return F(i);
        }
        if (this.t.f(F(i)) < this.t.i()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.r == 0 ? this.e.f(i, i2, i3, i4) : this.f.f(i, i2, i3, i4);
    }

    public final View Z0(int i, int i2, boolean z) {
        S0();
        int i3 = z ? 24579 : 320;
        return this.r == 0 ? this.e.f(i, i2, i3, 320) : this.f.f(i, i2, i3, 320);
    }

    public View a1(lc1 lc1Var, rc1 rc1Var, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        S0();
        int G = G();
        if (z2) {
            i2 = G() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = G;
            i2 = 0;
            i3 = 1;
        }
        int b = rc1Var.b();
        int i4 = this.t.i();
        int h = this.t.h();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i2 != i) {
            View F = F(i2);
            int Q = a.Q(F);
            int f = this.t.f(F);
            int d = this.t.d(F);
            if (Q >= 0 && Q < b) {
                if (!((fc1) F.getLayoutParams()).c.l()) {
                    boolean z3 = d <= i4 && f < i4;
                    boolean z4 = f >= h && d > h;
                    if (!z3 && !z4) {
                        return F;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = F;
                        }
                        view2 = F;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = F;
                        }
                        view2 = F;
                    }
                } else if (view3 == null) {
                    view3 = F;
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.a
    public final void b0(RecyclerView recyclerView) {
    }

    public final int b1(int i, lc1 lc1Var, rc1 rc1Var, boolean z) {
        int h;
        int h2 = this.t.h() - i;
        if (h2 <= 0) {
            return 0;
        }
        int i2 = -l1(-h2, lc1Var, rc1Var);
        int i3 = i + i2;
        if (!z || (h = this.t.h() - i3) <= 0) {
            return i2;
        }
        this.t.n(h);
        return h + i2;
    }

    @Override // androidx.recyclerview.widget.a
    public View c0(View view, int i, lc1 lc1Var, rc1 rc1Var) {
        int R0;
        k1();
        if (G() == 0 || (R0 = R0(i)) == Integer.MIN_VALUE) {
            return null;
        }
        S0();
        p1(R0, (int) (this.t.j() * 0.33333334f), false, rc1Var);
        ty0 ty0Var = this.s;
        ty0Var.g = Integer.MIN_VALUE;
        ty0Var.f601a = false;
        T0(lc1Var, ty0Var, rc1Var, true);
        View Y0 = R0 == -1 ? this.w ? Y0(G() - 1, -1) : Y0(0, G()) : this.w ? Y0(0, G()) : Y0(G() - 1, -1);
        View e1 = R0 == -1 ? e1() : d1();
        if (!e1.hasFocusable()) {
            return Y0;
        }
        if (Y0 == null) {
            return null;
        }
        return e1;
    }

    public final int c1(int i, lc1 lc1Var, rc1 rc1Var, boolean z) {
        int i2;
        int i3 = i - this.t.i();
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -l1(i3, lc1Var, rc1Var);
        int i5 = i + i4;
        if (!z || (i2 = i5 - this.t.i()) <= 0) {
            return i4;
        }
        this.t.n(-i2);
        return i4 - i2;
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(AccessibilityEvent accessibilityEvent) {
        super.d0(accessibilityEvent);
        if (G() > 0) {
            accessibilityEvent.setFromIndex(W0());
            accessibilityEvent.setToIndex(X0());
        }
    }

    public final View d1() {
        return F(this.w ? 0 : G() - 1);
    }

    public final View e1() {
        return F(this.w ? G() - 1 : 0);
    }

    @Override // a.qc1
    public final PointF f(int i) {
        if (G() == 0) {
            return null;
        }
        int i2 = (i < a.Q(F(0))) != this.w ? -1 : 1;
        return this.r == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final boolean f1() {
        return P() == 1;
    }

    public void g1(lc1 lc1Var, rc1 rc1Var, ty0 ty0Var, sy0 sy0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        View b = ty0Var.b(lc1Var);
        if (b == null) {
            sy0Var.b = true;
            return;
        }
        fc1 fc1Var = (fc1) b.getLayoutParams();
        if (ty0Var.k == null) {
            if (this.w == (ty0Var.f == -1)) {
                l(b, -1, false);
            } else {
                l(b, 0, false);
            }
        } else {
            if (this.w == (ty0Var.f == -1)) {
                l(b, -1, true);
            } else {
                l(b, 0, true);
            }
        }
        fc1 fc1Var2 = (fc1) b.getLayoutParams();
        Rect O = this.d.O(b);
        int i5 = O.left + O.right;
        int i6 = O.top + O.bottom;
        int H = a.H(o(), this.p, this.n, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fc1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) fc1Var2).rightMargin + i5, ((ViewGroup.MarginLayoutParams) fc1Var2).width);
        int H2 = a.H(p(), this.q, this.o, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) fc1Var2).topMargin + ((ViewGroup.MarginLayoutParams) fc1Var2).bottomMargin + i6, ((ViewGroup.MarginLayoutParams) fc1Var2).height);
        if (G0(b, H, H2, fc1Var2)) {
            b.measure(H, H2);
        }
        sy0Var.f565a = this.t.e(b);
        if (this.r == 1) {
            if (f1()) {
                i4 = this.p - getPaddingRight();
                i = i4 - this.t.o(b);
            } else {
                i = getPaddingLeft();
                i4 = this.t.o(b) + i;
            }
            if (ty0Var.f == -1) {
                i2 = ty0Var.b;
                i3 = i2 - sy0Var.f565a;
            } else {
                i3 = ty0Var.b;
                i2 = sy0Var.f565a + i3;
            }
        } else {
            int paddingTop = getPaddingTop();
            int o = this.t.o(b) + paddingTop;
            if (ty0Var.f == -1) {
                int i7 = ty0Var.b;
                int i8 = i7 - sy0Var.f565a;
                i4 = i7;
                i2 = o;
                i = i8;
                i3 = paddingTop;
            } else {
                int i9 = ty0Var.b;
                int i10 = sy0Var.f565a + i9;
                i = i9;
                i2 = o;
                i3 = paddingTop;
                i4 = i10;
            }
        }
        a.W(b, i, i3, i4, i2);
        if (fc1Var.c.l() || fc1Var.c.o()) {
            sy0Var.c = true;
        }
        sy0Var.d = b.hasFocusable();
    }

    public void h1(lc1 lc1Var, rc1 rc1Var, ry0 ry0Var, int i) {
    }

    public final void i1(lc1 lc1Var, ty0 ty0Var) {
        if (!ty0Var.f601a || ty0Var.l) {
            return;
        }
        int i = ty0Var.g;
        int i2 = ty0Var.i;
        if (ty0Var.f == -1) {
            int G = G();
            if (i < 0) {
                return;
            }
            int g = (this.t.g() - i) + i2;
            if (this.w) {
                for (int i3 = 0; i3 < G; i3++) {
                    View F = F(i3);
                    if (this.t.f(F) < g || this.t.m(F) < g) {
                        j1(lc1Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = G - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View F2 = F(i5);
                if (this.t.f(F2) < g || this.t.m(F2) < g) {
                    j1(lc1Var, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int G2 = G();
        if (!this.w) {
            for (int i7 = 0; i7 < G2; i7++) {
                View F3 = F(i7);
                if (this.t.d(F3) > i6 || this.t.l(F3) > i6) {
                    j1(lc1Var, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = G2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View F4 = F(i9);
            if (this.t.d(F4) > i6 || this.t.l(F4) > i6) {
                j1(lc1Var, i8, i9);
                return;
            }
        }
    }

    public final void j1(lc1 lc1Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View F = F(i);
                if (F(i) != null) {
                    this.c.k(i);
                }
                lc1Var.h(F);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View F2 = F(i3);
            if (F(i3) != null) {
                this.c.k(i3);
            }
            lc1Var.h(F2);
        }
    }

    public final void k1() {
        if (this.r == 1 || !f1()) {
            this.w = this.v;
        } else {
            this.w = !this.v;
        }
    }

    public final int l1(int i, lc1 lc1Var, rc1 rc1Var) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        S0();
        this.s.f601a = true;
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        p1(i2, abs, true, rc1Var);
        ty0 ty0Var = this.s;
        int T0 = T0(lc1Var, ty0Var, rc1Var, false) + ty0Var.g;
        if (T0 < 0) {
            return 0;
        }
        if (abs > T0) {
            i = i2 * T0;
        }
        this.t.n(-i);
        this.s.j = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.a
    public final void m(String str) {
        if (this.B == null) {
            super.m(str);
        }
    }

    public final void m1(int i, int i2) {
        this.z = i;
        this.A = i2;
        uy0 uy0Var = this.B;
        if (uy0Var != null) {
            uy0Var.c = -1;
        }
        x0();
    }

    @Override // androidx.recyclerview.widget.a
    public void n0(lc1 lc1Var, rc1 rc1Var) {
        View focusedChild;
        View focusedChild2;
        View a1;
        int i;
        int paddingRight;
        int i2;
        int i3;
        int i4;
        List list;
        int i5;
        int i6;
        int b1;
        int i7;
        View B;
        int f;
        int i8;
        int i9;
        int i10 = -1;
        if (!(this.B == null && this.z == -1) && rc1Var.b() == 0) {
            t0(lc1Var);
            return;
        }
        uy0 uy0Var = this.B;
        if (uy0Var != null && (i9 = uy0Var.c) >= 0) {
            this.z = i9;
        }
        S0();
        this.s.f601a = false;
        k1();
        RecyclerView recyclerView = this.d;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.c.j(focusedChild)) {
            focusedChild = null;
        }
        ry0 ry0Var = this.C;
        if (!ry0Var.e || this.z != -1 || this.B != null) {
            ry0Var.d();
            ry0Var.d = this.w ^ this.x;
            if (!rc1Var.g && (i = this.z) != -1) {
                if (i < 0 || i >= rc1Var.b()) {
                    this.z = -1;
                    this.A = Integer.MIN_VALUE;
                } else {
                    int i11 = this.z;
                    ry0Var.b = i11;
                    uy0 uy0Var2 = this.B;
                    if (uy0Var2 != null && uy0Var2.c >= 0) {
                        boolean z = uy0Var2.e;
                        ry0Var.d = z;
                        if (z) {
                            ry0Var.c = this.t.h() - this.B.d;
                        } else {
                            ry0Var.c = this.t.i() + this.B.d;
                        }
                    } else if (this.A == Integer.MIN_VALUE) {
                        View B2 = B(i11);
                        if (B2 == null) {
                            if (G() > 0) {
                                ry0Var.d = (this.z < a.Q(F(0))) == this.w;
                            }
                            ry0Var.a();
                        } else if (this.t.e(B2) > this.t.j()) {
                            ry0Var.a();
                        } else if (this.t.f(B2) - this.t.i() < 0) {
                            ry0Var.c = this.t.i();
                            ry0Var.d = false;
                        } else if (this.t.h() - this.t.d(B2) < 0) {
                            ry0Var.c = this.t.h();
                            ry0Var.d = true;
                        } else {
                            ry0Var.c = ry0Var.d ? this.t.k() + this.t.d(B2) : this.t.f(B2);
                        }
                    } else {
                        boolean z2 = this.w;
                        ry0Var.d = z2;
                        if (z2) {
                            ry0Var.c = this.t.h() - this.A;
                        } else {
                            ry0Var.c = this.t.i() + this.A;
                        }
                    }
                    ry0Var.e = true;
                }
            }
            if (G() != 0) {
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 == null || (focusedChild2 = recyclerView2.getFocusedChild()) == null || this.c.j(focusedChild2)) {
                    focusedChild2 = null;
                }
                if (focusedChild2 != null) {
                    fc1 fc1Var = (fc1) focusedChild2.getLayoutParams();
                    if (!fc1Var.c.l() && fc1Var.c.e() >= 0 && fc1Var.c.e() < rc1Var.b()) {
                        ry0Var.c(focusedChild2, a.Q(focusedChild2));
                        ry0Var.e = true;
                    }
                }
                boolean z3 = this.u;
                boolean z4 = this.x;
                if (z3 == z4 && (a1 = a1(lc1Var, rc1Var, ry0Var.d, z4)) != null) {
                    ry0Var.b(a1, a.Q(a1));
                    if (!rc1Var.g && L0()) {
                        int f2 = this.t.f(a1);
                        int d = this.t.d(a1);
                        int i12 = this.t.i();
                        int h = this.t.h();
                        boolean z5 = d <= i12 && f2 < i12;
                        boolean z6 = f2 >= h && d > h;
                        if (z5 || z6) {
                            if (ry0Var.d) {
                                i12 = h;
                            }
                            ry0Var.c = i12;
                        }
                    }
                    ry0Var.e = true;
                }
            }
            ry0Var.a();
            ry0Var.b = this.x ? rc1Var.b() - 1 : 0;
            ry0Var.e = true;
        } else if (focusedChild != null && (this.t.f(focusedChild) >= this.t.h() || this.t.d(focusedChild) <= this.t.i())) {
            ry0Var.c(focusedChild, a.Q(focusedChild));
        }
        ty0 ty0Var = this.s;
        ty0Var.f = ty0Var.j >= 0 ? 1 : -1;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        M0(rc1Var, iArr);
        int i13 = this.t.i() + Math.max(0, iArr[0]);
        int max = Math.max(0, iArr[1]);
        m61 m61Var = this.t;
        int i14 = m61Var.d;
        a aVar = m61Var.f404a;
        switch (i14) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                paddingRight = aVar.getPaddingRight();
                break;
            default:
                paddingRight = aVar.getPaddingBottom();
                break;
        }
        int i15 = paddingRight + max;
        if (rc1Var.g && (i7 = this.z) != -1 && this.A != Integer.MIN_VALUE && (B = B(i7)) != null) {
            if (this.w) {
                i8 = this.t.h() - this.t.d(B);
                f = this.A;
            } else {
                f = this.t.f(B) - this.t.i();
                i8 = this.A;
            }
            int i16 = i8 - f;
            if (i16 > 0) {
                i13 += i16;
            } else {
                i15 -= i16;
            }
        }
        if (!ry0Var.d ? !this.w : this.w) {
            i10 = 1;
        }
        h1(lc1Var, rc1Var, ry0Var, i10);
        A(lc1Var);
        ty0 ty0Var2 = this.s;
        m61 m61Var2 = this.t;
        int i17 = m61Var2.d;
        a aVar2 = m61Var2.f404a;
        switch (i17) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i2 = aVar2.n;
                break;
            default:
                i2 = aVar2.o;
                break;
        }
        ty0Var2.l = i2 == 0 && m61Var2.g() == 0;
        this.s.getClass();
        this.s.i = 0;
        if (ry0Var.d) {
            r1(ry0Var.b, ry0Var.c);
            ty0 ty0Var3 = this.s;
            ty0Var3.h = i13;
            T0(lc1Var, ty0Var3, rc1Var, false);
            ty0 ty0Var4 = this.s;
            i4 = ty0Var4.b;
            int i18 = ty0Var4.d;
            int i19 = ty0Var4.c;
            if (i19 > 0) {
                i15 += i19;
            }
            q1(ry0Var.b, ry0Var.c);
            ty0 ty0Var5 = this.s;
            ty0Var5.h = i15;
            ty0Var5.d += ty0Var5.e;
            T0(lc1Var, ty0Var5, rc1Var, false);
            ty0 ty0Var6 = this.s;
            i3 = ty0Var6.b;
            int i20 = ty0Var6.c;
            if (i20 > 0) {
                r1(i18, i4);
                ty0 ty0Var7 = this.s;
                ty0Var7.h = i20;
                T0(lc1Var, ty0Var7, rc1Var, false);
                i4 = this.s.b;
            }
        } else {
            q1(ry0Var.b, ry0Var.c);
            ty0 ty0Var8 = this.s;
            ty0Var8.h = i15;
            T0(lc1Var, ty0Var8, rc1Var, false);
            ty0 ty0Var9 = this.s;
            i3 = ty0Var9.b;
            int i21 = ty0Var9.d;
            int i22 = ty0Var9.c;
            if (i22 > 0) {
                i13 += i22;
            }
            r1(ry0Var.b, ry0Var.c);
            ty0 ty0Var10 = this.s;
            ty0Var10.h = i13;
            ty0Var10.d += ty0Var10.e;
            T0(lc1Var, ty0Var10, rc1Var, false);
            ty0 ty0Var11 = this.s;
            int i23 = ty0Var11.b;
            int i24 = ty0Var11.c;
            if (i24 > 0) {
                q1(i21, i3);
                ty0 ty0Var12 = this.s;
                ty0Var12.h = i24;
                T0(lc1Var, ty0Var12, rc1Var, false);
                i3 = this.s.b;
            }
            i4 = i23;
        }
        if (G() > 0) {
            if (this.w ^ this.x) {
                int b12 = b1(i3, lc1Var, rc1Var, true);
                i5 = i4 + b12;
                i6 = i3 + b12;
                b1 = c1(i5, lc1Var, rc1Var, false);
            } else {
                int c1 = c1(i4, lc1Var, rc1Var, true);
                i5 = i4 + c1;
                i6 = i3 + c1;
                b1 = b1(i6, lc1Var, rc1Var, false);
            }
            i4 = i5 + b1;
            i3 = i6 + b1;
        }
        if (rc1Var.k && G() != 0 && !rc1Var.g && L0()) {
            List list2 = lc1Var.d;
            int size = list2.size();
            int Q = a.Q(F(0));
            int i25 = 0;
            int i26 = 0;
            for (int i27 = 0; i27 < size; i27++) {
                vc1 vc1Var = (vc1) list2.get(i27);
                if (!vc1Var.l()) {
                    boolean z7 = vc1Var.e() < Q;
                    boolean z8 = this.w;
                    View view = vc1Var.f642a;
                    if (z7 != z8) {
                        i25 += this.t.e(view);
                    } else {
                        i26 += this.t.e(view);
                    }
                }
            }
            this.s.k = list2;
            if (i25 > 0) {
                r1(a.Q(e1()), i4);
                ty0 ty0Var13 = this.s;
                ty0Var13.h = i25;
                ty0Var13.c = 0;
                ty0Var13.a(null);
                T0(lc1Var, this.s, rc1Var, false);
            }
            if (i26 > 0) {
                q1(a.Q(d1()), i3);
                ty0 ty0Var14 = this.s;
                ty0Var14.h = i26;
                ty0Var14.c = 0;
                list = null;
                ty0Var14.a(null);
                T0(lc1Var, this.s, rc1Var, false);
            } else {
                list = null;
            }
            this.s.k = list;
        }
        if (rc1Var.g) {
            ry0Var.d();
        } else {
            m61 m61Var3 = this.t;
            m61Var3.b = m61Var3.j();
        }
        this.u = this.x;
    }

    public final void n1(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(wk1.d("invalid orientation:", i));
        }
        m(null);
        if (i != this.r || this.t == null) {
            m61 b = n61.b(this, i);
            this.t = b;
            this.C.f529a = b;
            this.r = i;
            x0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        return this.r == 0;
    }

    @Override // androidx.recyclerview.widget.a
    public void o0(rc1 rc1Var) {
        this.B = null;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.C.d();
    }

    public void o1(boolean z) {
        m(null);
        if (this.x == z) {
            return;
        }
        this.x = z;
        x0();
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean p() {
        return this.r == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void p0(Parcelable parcelable) {
        if (parcelable instanceof uy0) {
            uy0 uy0Var = (uy0) parcelable;
            this.B = uy0Var;
            if (this.z != -1) {
                uy0Var.c = -1;
            }
            x0();
        }
    }

    public final void p1(int i, int i2, boolean z, rc1 rc1Var) {
        int i3;
        int i4;
        int paddingRight;
        ty0 ty0Var = this.s;
        m61 m61Var = this.t;
        int i5 = m61Var.d;
        a aVar = m61Var.f404a;
        switch (i5) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i3 = aVar.n;
                break;
            default:
                i3 = aVar.o;
                break;
        }
        ty0Var.l = i3 == 0 && m61Var.g() == 0;
        this.s.f = i;
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        M0(rc1Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        ty0 ty0Var2 = this.s;
        int i6 = z2 ? max2 : max;
        ty0Var2.h = i6;
        if (!z2) {
            max = max2;
        }
        ty0Var2.i = max;
        if (z2) {
            m61 m61Var2 = this.t;
            int i7 = m61Var2.d;
            a aVar2 = m61Var2.f404a;
            switch (i7) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    paddingRight = aVar2.getPaddingRight();
                    break;
                default:
                    paddingRight = aVar2.getPaddingBottom();
                    break;
            }
            ty0Var2.h = paddingRight + i6;
            View d1 = d1();
            ty0 ty0Var3 = this.s;
            ty0Var3.e = this.w ? -1 : 1;
            int Q = a.Q(d1);
            ty0 ty0Var4 = this.s;
            ty0Var3.d = Q + ty0Var4.e;
            ty0Var4.b = this.t.d(d1);
            i4 = this.t.d(d1) - this.t.h();
        } else {
            View e1 = e1();
            ty0 ty0Var5 = this.s;
            ty0Var5.h = this.t.i() + ty0Var5.h;
            ty0 ty0Var6 = this.s;
            ty0Var6.e = this.w ? 1 : -1;
            int Q2 = a.Q(e1);
            ty0 ty0Var7 = this.s;
            ty0Var6.d = Q2 + ty0Var7.e;
            ty0Var7.b = this.t.f(e1);
            i4 = (-this.t.f(e1)) + this.t.i();
        }
        ty0 ty0Var8 = this.s;
        ty0Var8.c = i2;
        if (z) {
            ty0Var8.c = i2 - i4;
        }
        ty0Var8.g = i4;
    }

    @Override // androidx.recyclerview.widget.a
    public final Parcelable q0() {
        uy0 uy0Var = this.B;
        if (uy0Var != null) {
            uy0 uy0Var2 = new uy0();
            uy0Var2.c = uy0Var.c;
            uy0Var2.d = uy0Var.d;
            uy0Var2.e = uy0Var.e;
            return uy0Var2;
        }
        uy0 uy0Var3 = new uy0();
        if (G() > 0) {
            S0();
            boolean z = this.u ^ this.w;
            uy0Var3.e = z;
            if (z) {
                View d1 = d1();
                uy0Var3.d = this.t.h() - this.t.d(d1);
                uy0Var3.c = a.Q(d1);
            } else {
                View e1 = e1();
                uy0Var3.c = a.Q(e1);
                uy0Var3.d = this.t.f(e1) - this.t.i();
            }
        } else {
            uy0Var3.c = -1;
        }
        return uy0Var3;
    }

    public final void q1(int i, int i2) {
        this.s.c = this.t.h() - i2;
        ty0 ty0Var = this.s;
        ty0Var.e = this.w ? -1 : 1;
        ty0Var.d = i;
        ty0Var.f = 1;
        ty0Var.b = i2;
        ty0Var.g = Integer.MIN_VALUE;
    }

    public final void r1(int i, int i2) {
        this.s.c = i2 - this.t.i();
        ty0 ty0Var = this.s;
        ty0Var.d = i;
        ty0Var.e = this.w ? 1 : -1;
        ty0Var.f = -1;
        ty0Var.b = i2;
        ty0Var.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.a
    public final void s(int i, int i2, rc1 rc1Var, xs0 xs0Var) {
        if (this.r != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        S0();
        p1(i > 0 ? 1 : -1, Math.abs(i), true, rc1Var);
        N0(rc1Var, this.s, xs0Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void t(int i, xs0 xs0Var) {
        boolean z;
        int i2;
        uy0 uy0Var = this.B;
        if (uy0Var == null || (i2 = uy0Var.c) < 0) {
            k1();
            z = this.w;
            i2 = this.z;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = uy0Var.e;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.E && i2 >= 0 && i2 < i; i4++) {
            xs0Var.a(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(rc1 rc1Var) {
        return O0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int v(rc1 rc1Var) {
        return P0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int w(rc1 rc1Var) {
        return Q0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int x(rc1 rc1Var) {
        return O0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int y(rc1 rc1Var) {
        return P0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int y0(int i, lc1 lc1Var, rc1 rc1Var) {
        if (this.r == 1) {
            return 0;
        }
        return l1(i, lc1Var, rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public int z(rc1 rc1Var) {
        return Q0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void z0(int i) {
        this.z = i;
        this.A = Integer.MIN_VALUE;
        uy0 uy0Var = this.B;
        if (uy0Var != null) {
            uy0Var.c = -1;
        }
        x0();
    }
}
