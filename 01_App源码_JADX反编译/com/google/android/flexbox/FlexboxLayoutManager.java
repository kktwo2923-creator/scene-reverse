package com.google.android.flexbox;

import a.bh0;
import a.ch0;
import a.dh0;
import a.ec1;
import a.eh0;
import a.fc1;
import a.lc1;
import a.m61;
import a.n61;
import a.qc1;
import a.rc1;
import a.vg0;
import a.wl;
import a.wy0;
import a.xg0;
import a.zg0;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FlexboxLayoutManager extends a implements vg0, qc1 {
    public static final Rect P = new Rect();
    public rc1 A;
    public dh0 B;
    public m61 D;
    public m61 E;
    public eh0 F;
    public final Context L;
    public View M;
    public int r;
    public final int s;
    public final int t;
    public boolean v;
    public boolean w;
    public lc1 z;
    public final int u = -1;
    public List x = new ArrayList();
    public final zg0 y = new zg0(this);
    public final bh0 C = new bh0(this);
    public int G = -1;
    public int H = Integer.MIN_VALUE;
    public int I = Integer.MIN_VALUE;
    public int J = Integer.MIN_VALUE;
    public final SparseArray K = new SparseArray();
    public int N = -1;
    public final wl O = new wl(3);

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        ec1 R = a.R(context, attributeSet, i, i2);
        int i3 = R.f129a;
        if (i3 != 0) {
            if (i3 == 1) {
                if (R.c) {
                    c1(3);
                } else {
                    c1(2);
                }
            }
        } else if (R.c) {
            c1(1);
        } else {
            c1(0);
        }
        int i4 = this.s;
        if (i4 != 1) {
            if (i4 == 0) {
                s0();
                this.x.clear();
                bh0 bh0Var = this.C;
                bh0.b(bh0Var);
                bh0Var.d = 0;
            }
            this.s = 1;
            this.D = null;
            this.E = null;
            x0();
        }
        if (this.t != 4) {
            s0();
            this.x.clear();
            bh0 bh0Var2 = this.C;
            bh0.b(bh0Var2);
            bh0Var2.d = 0;
            this.t = 4;
            x0();
        }
        this.L = context;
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

    @Override // androidx.recyclerview.widget.a
    public final int A0(int i, lc1 lc1Var, rc1 rc1Var) {
        if (j() || (this.s == 0 && !j())) {
            int Z0 = Z0(i, lc1Var, rc1Var);
            this.K.clear();
            return Z0;
        }
        int a1 = a1(i);
        this.C.d += a1;
        this.E.n(-a1);
        return a1;
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 C() {
        ch0 ch0Var = new ch0(-2, -2);
        ch0Var.g = 0.0f;
        ch0Var.h = 1.0f;
        ch0Var.i = -1;
        ch0Var.j = -1.0f;
        ch0Var.m = 16777215;
        ch0Var.n = 16777215;
        return ch0Var;
    }

    @Override // androidx.recyclerview.widget.a
    public final fc1 D(Context context, AttributeSet attributeSet) {
        ch0 ch0Var = new ch0(context, attributeSet);
        ch0Var.g = 0.0f;
        ch0Var.h = 1.0f;
        ch0Var.i = -1;
        ch0Var.j = -1.0f;
        ch0Var.m = 16777215;
        ch0Var.n = 16777215;
        return ch0Var;
    }

    @Override // androidx.recyclerview.widget.a
    public final void J0(RecyclerView recyclerView, int i) {
        wy0 wy0Var = new wy0(recyclerView.getContext());
        wy0Var.f696a = i;
        K0(wy0Var);
    }

    public final int M0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        int b = rc1Var.b();
        P0();
        View R0 = R0(b);
        View T0 = T0(b);
        if (rc1Var.b() == 0 || R0 == null || T0 == null) {
            return 0;
        }
        return Math.min(this.D.j(), this.D.d(T0) - this.D.f(R0));
    }

    public final int N0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        int b = rc1Var.b();
        View R0 = R0(b);
        View T0 = T0(b);
        if (rc1Var.b() != 0 && R0 != null && T0 != null) {
            int Q = a.Q(R0);
            int Q2 = a.Q(T0);
            int abs = Math.abs(this.D.d(T0) - this.D.f(R0));
            int i = this.y.c[Q];
            if (i != 0 && i != -1) {
                return Math.round((i * (abs / ((r4[Q2] - i) + 1))) + (this.D.i() - this.D.f(R0)));
            }
        }
        return 0;
    }

    public final int O0(rc1 rc1Var) {
        if (G() == 0) {
            return 0;
        }
        int b = rc1Var.b();
        View R0 = R0(b);
        View T0 = T0(b);
        if (rc1Var.b() == 0 || R0 == null || T0 == null) {
            return 0;
        }
        View V0 = V0(0, G());
        int Q = V0 == null ? -1 : a.Q(V0);
        return (int) ((Math.abs(this.D.d(T0) - this.D.f(R0)) / (((V0(G() - 1, -1) != null ? a.Q(r4) : -1) - Q) + 1)) * rc1Var.b());
    }

    public final void P0() {
        if (this.D != null) {
            return;
        }
        if (j()) {
            if (this.s == 0) {
                this.D = n61.a(this);
                this.E = n61.c(this);
                return;
            } else {
                this.D = n61.c(this);
                this.E = n61.a(this);
                return;
            }
        }
        if (this.s == 0) {
            this.D = n61.c(this);
            this.E = n61.a(this);
        } else {
            this.D = n61.a(this);
            this.E = n61.c(this);
        }
    }

    public final int Q0(lc1 lc1Var, rc1 rc1Var, dh0 dh0Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        zg0 zg0Var;
        boolean z2;
        View view;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        Rect rect;
        zg0 zg0Var2;
        int i16;
        int i17 = dh0Var.f;
        if (i17 != Integer.MIN_VALUE) {
            int i18 = dh0Var.f107a;
            if (i18 < 0) {
                dh0Var.f = i17 + i18;
            }
            b1(lc1Var, dh0Var);
        }
        int i19 = dh0Var.f107a;
        boolean j = j();
        int i20 = i19;
        int i21 = 0;
        while (true) {
            if (i20 <= 0 && !this.B.b) {
                break;
            }
            List list = this.x;
            int i22 = dh0Var.d;
            if (i22 < 0 || i22 >= rc1Var.b() || (i = dh0Var.c) < 0 || i >= list.size()) {
                break;
            }
            xg0 xg0Var = (xg0) this.x.get(dh0Var.c);
            dh0Var.d = xg0Var.o;
            boolean j2 = j();
            bh0 bh0Var = this.C;
            zg0 zg0Var3 = this.y;
            Rect rect2 = P;
            if (j2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i23 = this.p;
                int i24 = dh0Var.e;
                if (dh0Var.i == -1) {
                    i24 -= xg0Var.g;
                }
                int i25 = i24;
                int i26 = dh0Var.d;
                float f = bh0Var.d;
                float f2 = paddingLeft - f;
                float f3 = (i23 - paddingRight) - f;
                float max = Math.max(0.0f, 0.0f);
                int i27 = xg0Var.h;
                i2 = i19;
                int i28 = i26;
                int i29 = 0;
                while (i28 < i26 + i27) {
                    View a2 = a(i28);
                    if (a2 == null) {
                        i14 = i29;
                        i15 = i25;
                        z3 = j;
                        i12 = i20;
                        i13 = i21;
                        i10 = i27;
                        rect = rect2;
                        zg0Var2 = zg0Var3;
                        i11 = i26;
                        i16 = i28;
                    } else {
                        i10 = i27;
                        i11 = i26;
                        if (dh0Var.i == 1) {
                            n(a2, rect2);
                            i12 = i20;
                            l(a2, -1, false);
                        } else {
                            i12 = i20;
                            n(a2, rect2);
                            l(a2, i29, false);
                            i29++;
                        }
                        i13 = i21;
                        long j3 = zg0Var3.d[i28];
                        int i30 = (int) j3;
                        int i31 = (int) (j3 >> 32);
                        if (d1(a2, i30, i31, (ch0) a2.getLayoutParams())) {
                            a2.measure(i30, i31);
                        }
                        float f4 = ((ViewGroup.MarginLayoutParams) r8).leftMargin + ((fc1) a2.getLayoutParams()).d.left + f2;
                        float f5 = f3 - (((ViewGroup.MarginLayoutParams) r8).rightMargin + ((fc1) a2.getLayoutParams()).d.right);
                        int i32 = i25 + ((fc1) a2.getLayoutParams()).d.top;
                        if (this.v) {
                            i14 = i29;
                            rect = rect2;
                            i15 = i25;
                            zg0Var2 = zg0Var3;
                            z3 = j;
                            i16 = i28;
                            this.y.o(a2, xg0Var, Math.round(f5) - a2.getMeasuredWidth(), i32, Math.round(f5), a2.getMeasuredHeight() + i32);
                        } else {
                            i14 = i29;
                            i15 = i25;
                            z3 = j;
                            rect = rect2;
                            zg0Var2 = zg0Var3;
                            i16 = i28;
                            this.y.o(a2, xg0Var, Math.round(f4), i32, a2.getMeasuredWidth() + Math.round(f4), a2.getMeasuredHeight() + i32);
                        }
                        f2 = a2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r8).rightMargin + ((fc1) a2.getLayoutParams()).d.right + max + f4;
                        f3 = f5 - (((a2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r8).leftMargin) + ((fc1) a2.getLayoutParams()).d.left) + max);
                    }
                    i28 = i16 + 1;
                    rect2 = rect;
                    zg0Var3 = zg0Var2;
                    i27 = i10;
                    i26 = i11;
                    i20 = i12;
                    i21 = i13;
                    j = z3;
                    i29 = i14;
                    i25 = i15;
                }
                z = j;
                i3 = i20;
                i4 = i21;
                dh0Var.c += this.B.i;
                i6 = xg0Var.g;
            } else {
                i2 = i19;
                z = j;
                i3 = i20;
                i4 = i21;
                zg0 zg0Var4 = zg0Var3;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i33 = this.q;
                int i34 = dh0Var.e;
                if (dh0Var.i == -1) {
                    int i35 = xg0Var.g;
                    i5 = i34 + i35;
                    i34 -= i35;
                } else {
                    i5 = i34;
                }
                int i36 = dh0Var.d;
                float f6 = i33 - paddingBottom;
                float f7 = bh0Var.d;
                float f8 = paddingTop - f7;
                float f9 = f6 - f7;
                float max2 = Math.max(0.0f, 0.0f);
                int i37 = xg0Var.h;
                int i38 = i36;
                int i39 = 0;
                while (i38 < i36 + i37) {
                    View a3 = a(i38);
                    if (a3 == null) {
                        zg0Var = zg0Var4;
                        i7 = i38;
                        i8 = i37;
                        i9 = i36;
                    } else {
                        float f10 = f9;
                        long j4 = zg0Var4.d[i38];
                        int i40 = (int) j4;
                        int i41 = (int) (j4 >> 32);
                        if (d1(a3, i40, i41, (ch0) a3.getLayoutParams())) {
                            a3.measure(i40, i41);
                        }
                        float f11 = f8 + ((ViewGroup.MarginLayoutParams) r6).topMargin + ((fc1) a3.getLayoutParams()).d.top;
                        float f12 = f10 - (((ViewGroup.MarginLayoutParams) r6).rightMargin + ((fc1) a3.getLayoutParams()).d.bottom);
                        zg0Var = zg0Var4;
                        if (dh0Var.i == 1) {
                            n(a3, rect2);
                            z2 = false;
                            l(a3, -1, false);
                        } else {
                            z2 = false;
                            n(a3, rect2);
                            l(a3, i39, false);
                            i39++;
                        }
                        int i42 = i39;
                        int i43 = i34 + ((fc1) a3.getLayoutParams()).d.left;
                        int i44 = i5 - ((fc1) a3.getLayoutParams()).d.right;
                        boolean z4 = this.v;
                        if (!z4) {
                            view = a3;
                            i7 = i38;
                            i8 = i37;
                            i9 = i36;
                            if (this.w) {
                                this.y.p(view, xg0Var, z4, i43, Math.round(f12) - view.getMeasuredHeight(), view.getMeasuredWidth() + i43, Math.round(f12));
                            } else {
                                this.y.p(view, xg0Var, z4, i43, Math.round(f11), view.getMeasuredWidth() + i43, view.getMeasuredHeight() + Math.round(f11));
                            }
                        } else if (this.w) {
                            view = a3;
                            i7 = i38;
                            i8 = i37;
                            i9 = i36;
                            this.y.p(a3, xg0Var, z4, i44 - a3.getMeasuredWidth(), Math.round(f12) - a3.getMeasuredHeight(), i44, Math.round(f12));
                        } else {
                            view = a3;
                            i7 = i38;
                            i8 = i37;
                            i9 = i36;
                            this.y.p(view, xg0Var, z4, i44 - view.getMeasuredWidth(), Math.round(f11), i44, view.getMeasuredHeight() + Math.round(f11));
                        }
                        f8 = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r6).topMargin + ((fc1) view.getLayoutParams()).d.bottom + max2 + f11;
                        f9 = f12 - (((view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r6).bottomMargin) + ((fc1) view.getLayoutParams()).d.top) + max2);
                        i39 = i42;
                    }
                    i38 = i7 + 1;
                    zg0Var4 = zg0Var;
                    i37 = i8;
                    i36 = i9;
                }
                dh0Var.c += this.B.i;
                i6 = xg0Var.g;
            }
            i21 = i4 + i6;
            if (z || !this.v) {
                dh0Var.e += xg0Var.g * dh0Var.i;
            } else {
                dh0Var.e -= xg0Var.g * dh0Var.i;
            }
            i20 = i3 - xg0Var.g;
            i19 = i2;
            j = z;
        }
        int i45 = i19;
        int i46 = i21;
        int i47 = dh0Var.f107a - i46;
        dh0Var.f107a = i47;
        int i48 = dh0Var.f;
        if (i48 != Integer.MIN_VALUE) {
            int i49 = i48 + i46;
            dh0Var.f = i49;
            if (i47 < 0) {
                dh0Var.f = i49 + i47;
            }
            b1(lc1Var, dh0Var);
        }
        return i45 - dh0Var.f107a;
    }

    public final View R0(int i) {
        View W0 = W0(0, G(), i);
        if (W0 == null) {
            return null;
        }
        int i2 = this.y.c[a.Q(W0)];
        if (i2 == -1) {
            return null;
        }
        return S0(W0, (xg0) this.x.get(i2));
    }

    public final View S0(View view, xg0 xg0Var) {
        boolean j = j();
        int i = xg0Var.h;
        for (int i2 = 1; i2 < i; i2++) {
            View F = F(i2);
            if (F != null && F.getVisibility() != 8) {
                if (!this.v || j) {
                    if (this.D.f(view) <= this.D.f(F)) {
                    }
                    view = F;
                } else {
                    if (this.D.d(view) >= this.D.d(F)) {
                    }
                    view = F;
                }
            }
        }
        return view;
    }

    public final View T0(int i) {
        View W0 = W0(G() - 1, -1, i);
        if (W0 == null) {
            return null;
        }
        return U0(W0, (xg0) this.x.get(this.y.c[a.Q(W0)]));
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean U() {
        return true;
    }

    public final View U0(View view, xg0 xg0Var) {
        boolean j = j();
        int G = (G() - xg0Var.h) - 1;
        for (int G2 = G() - 2; G2 > G; G2--) {
            View F = F(G2);
            if (F != null && F.getVisibility() != 8) {
                if (!this.v || j) {
                    if (this.D.d(view) >= this.D.d(F)) {
                    }
                    view = F;
                } else {
                    if (this.D.f(view) <= this.D.f(F)) {
                    }
                    view = F;
                }
            }
        }
        return view;
    }

    public final View V0(int i, int i2) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View F = F(i);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.p - getPaddingRight();
            int paddingBottom = this.q - getPaddingBottom();
            int L = a.L(F) - ((ViewGroup.MarginLayoutParams) ((fc1) F.getLayoutParams())).leftMargin;
            int N = a.N(F) - ((ViewGroup.MarginLayoutParams) ((fc1) F.getLayoutParams())).topMargin;
            int M = a.M(F) + ((ViewGroup.MarginLayoutParams) ((fc1) F.getLayoutParams())).rightMargin;
            int J = a.J(F) + ((ViewGroup.MarginLayoutParams) ((fc1) F.getLayoutParams())).bottomMargin;
            boolean z = L >= paddingRight || M >= paddingLeft;
            boolean z2 = N >= paddingBottom || J >= paddingTop;
            if (z && z2) {
                return F;
            }
            i += i3;
        }
        return null;
    }

    public final View W0(int i, int i2, int i3) {
        int Q;
        P0();
        if (this.B == null) {
            dh0 dh0Var = new dh0();
            dh0Var.h = 1;
            dh0Var.i = 1;
            this.B = dh0Var;
        }
        int i4 = this.D.i();
        int h = this.D.h();
        int i5 = i2 <= i ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View F = F(i);
            if (F != null && (Q = a.Q(F)) >= 0 && Q < i3) {
                if (((fc1) F.getLayoutParams()).c.l()) {
                    if (view2 == null) {
                        view2 = F;
                    }
                } else {
                    if (this.D.f(F) >= i4 && this.D.d(F) <= h) {
                        return F;
                    }
                    if (view == null) {
                        view = F;
                    }
                }
            }
            i += i5;
        }
        return view != null ? view : view2;
    }

    public final int X0(int i, lc1 lc1Var, rc1 rc1Var, boolean z) {
        int i2;
        int h;
        if (j() || !this.v) {
            int h2 = this.D.h() - i;
            if (h2 <= 0) {
                return 0;
            }
            i2 = -Z0(-h2, lc1Var, rc1Var);
        } else {
            int i3 = i - this.D.i();
            if (i3 <= 0) {
                return 0;
            }
            i2 = Z0(i3, lc1Var, rc1Var);
        }
        int i4 = i + i2;
        if (!z || (h = this.D.h() - i4) <= 0) {
            return i2;
        }
        this.D.n(h);
        return h + i2;
    }

    public final int Y0(int i, lc1 lc1Var, rc1 rc1Var, boolean z) {
        int i2;
        int i3;
        if (j() || !this.v) {
            int i4 = i - this.D.i();
            if (i4 <= 0) {
                return 0;
            }
            i2 = -Z0(i4, lc1Var, rc1Var);
        } else {
            int h = this.D.h() - i;
            if (h <= 0) {
                return 0;
            }
            i2 = Z0(-h, lc1Var, rc1Var);
        }
        int i5 = i + i2;
        if (!z || (i3 = i5 - this.D.i()) <= 0) {
            return i2;
        }
        this.D.n(-i3);
        return i2 - i3;
    }

    @Override // androidx.recyclerview.widget.a
    public final void Z() {
        s0();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Z0(int i, lc1 lc1Var, rc1 rc1Var) {
        int Q0;
        int i2;
        zg0 zg0Var;
        if (G() == 0 || i == 0) {
            return 0;
        }
        P0();
        this.B.j = true;
        boolean z = !j() && this.v;
        int i3 = (!z ? i > 0 : i < 0) ? -1 : 1;
        int abs = Math.abs(i);
        this.B.i = i3;
        boolean j = j();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.p, this.n);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.q, this.o);
        boolean z2 = !j && this.v;
        zg0 zg0Var2 = this.y;
        if (i3 == 1) {
            View F = F(G() - 1);
            if (F != null) {
                this.B.e = this.D.d(F);
                int Q = a.Q(F);
                View U0 = U0(F, (xg0) this.x.get(zg0Var2.c[Q]));
                dh0 dh0Var = this.B;
                dh0Var.h = 1;
                int i4 = Q + 1;
                dh0Var.d = i4;
                int[] iArr = zg0Var2.c;
                if (iArr.length <= i4) {
                    dh0Var.c = -1;
                } else {
                    dh0Var.c = iArr[i4];
                }
                if (z2) {
                    dh0Var.e = this.D.f(U0);
                    this.B.f = this.D.i() + (-this.D.f(U0));
                    dh0 dh0Var2 = this.B;
                    dh0Var2.f = Math.max(dh0Var2.f, 0);
                } else {
                    dh0Var.e = this.D.d(U0);
                    this.B.f = this.D.d(U0) - this.D.h();
                }
                int i5 = this.B.c;
                if ((i5 == -1 || i5 > this.x.size() - 1) && this.B.d <= this.A.b()) {
                    dh0 dh0Var3 = this.B;
                    int i6 = abs - dh0Var3.f;
                    wl wlVar = this.O;
                    wlVar.e = null;
                    wlVar.d = 0;
                    if (i6 > 0) {
                        if (j) {
                            zg0Var = zg0Var2;
                            this.y.b(wlVar, makeMeasureSpec, makeMeasureSpec2, i6, dh0Var3.d, -1, this.x);
                        } else {
                            zg0Var = zg0Var2;
                            this.y.b(wlVar, makeMeasureSpec2, makeMeasureSpec, i6, dh0Var3.d, -1, this.x);
                        }
                        zg0Var.h(makeMeasureSpec, makeMeasureSpec2, this.B.d);
                        zg0Var.u(this.B.d);
                    }
                }
                dh0 dh0Var4 = this.B;
                dh0Var4.f107a = abs - dh0Var4.f;
            }
            dh0 dh0Var5 = this.B;
            Q0 = Q0(lc1Var, rc1Var, dh0Var5) + dh0Var5.f;
            if (Q0 >= 0) {
                return 0;
            }
            if (z) {
                if (abs > Q0) {
                    i2 = (-i3) * Q0;
                }
                i2 = i;
            } else {
                if (abs > Q0) {
                    i2 = i3 * Q0;
                }
                i2 = i;
            }
            this.D.n(-i2);
            this.B.g = i2;
            return i2;
        }
        View F2 = F(0);
        if (F2 != null) {
            this.B.e = this.D.f(F2);
            int Q2 = a.Q(F2);
            View S0 = S0(F2, (xg0) this.x.get(zg0Var2.c[Q2]));
            dh0 dh0Var6 = this.B;
            dh0Var6.h = 1;
            int i7 = zg0Var2.c[Q2];
            if (i7 == -1) {
                i7 = 0;
            }
            if (i7 > 0) {
                this.B.d = Q2 - ((xg0) this.x.get(i7 - 1)).h;
            } else {
                dh0Var6.d = -1;
            }
            dh0 dh0Var7 = this.B;
            dh0Var7.c = i7 > 0 ? i7 - 1 : 0;
            if (z2) {
                dh0Var7.e = this.D.d(S0);
                this.B.f = this.D.d(S0) - this.D.h();
                dh0 dh0Var8 = this.B;
                dh0Var8.f = Math.max(dh0Var8.f, 0);
            } else {
                dh0Var7.e = this.D.f(S0);
                this.B.f = this.D.i() + (-this.D.f(S0));
            }
            dh0 dh0Var42 = this.B;
            dh0Var42.f107a = abs - dh0Var42.f;
        }
        dh0 dh0Var52 = this.B;
        Q0 = Q0(lc1Var, rc1Var, dh0Var52) + dh0Var52.f;
        if (Q0 >= 0) {
        }
    }

    @Override // a.vg0
    public final View a(int i) {
        View view = (View) this.K.get(i);
        return view != null ? view : this.z.k(i, Long.MAX_VALUE).f642a;
    }

    @Override // androidx.recyclerview.widget.a
    public final void a0(RecyclerView recyclerView) {
        this.M = (View) recyclerView.getParent();
    }

    public final int a1(int i) {
        int i2;
        if (G() == 0 || i == 0) {
            return 0;
        }
        P0();
        boolean j = j();
        View view = this.M;
        int width = j ? view.getWidth() : view.getHeight();
        int i3 = j ? this.p : this.q;
        int P2 = P();
        bh0 bh0Var = this.C;
        if (P2 == 1) {
            int abs = Math.abs(i);
            if (i < 0) {
                return -Math.min((i3 + bh0Var.d) - width, abs);
            }
            i2 = bh0Var.d;
            if (i2 + i <= 0) {
                return i;
            }
        } else {
            if (i > 0) {
                return Math.min((i3 - bh0Var.d) - width, i);
            }
            i2 = bh0Var.d;
            if (i2 + i >= 0) {
                return i;
            }
        }
        return -i2;
    }

    @Override // a.vg0
    public final int b(View view, int i, int i2) {
        return j() ? ((fc1) view.getLayoutParams()).d.left + ((fc1) view.getLayoutParams()).d.right : ((fc1) view.getLayoutParams()).d.top + ((fc1) view.getLayoutParams()).d.bottom;
    }

    @Override // androidx.recyclerview.widget.a
    public final void b0(RecyclerView recyclerView) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(lc1 lc1Var, dh0 dh0Var) {
        int G;
        int i;
        int G2;
        int i2;
        View F;
        int i3;
        if (dh0Var.j) {
            int i4 = dh0Var.i;
            int i5 = -1;
            zg0 zg0Var = this.y;
            if (i4 == -1) {
                if (dh0Var.f < 0 || (G2 = G()) == 0 || (F = F(G2 - 1)) == null || (i3 = zg0Var.c[a.Q(F)]) == -1) {
                    return;
                }
                xg0 xg0Var = (xg0) this.x.get(i3);
                int i6 = i2;
                while (true) {
                    if (i6 < 0) {
                        break;
                    }
                    View F2 = F(i6);
                    if (F2 != null) {
                        int i7 = dh0Var.f;
                        if (j() || !this.v) {
                            if (this.D.f(F2) < this.D.g() - i7) {
                                break;
                            }
                            if (xg0Var.o != a.Q(F2)) {
                                continue;
                            } else if (i3 <= 0) {
                                G2 = i6;
                                break;
                            } else {
                                i3 += dh0Var.i;
                                xg0Var = (xg0) this.x.get(i3);
                                G2 = i6;
                            }
                        } else {
                            if (this.D.d(F2) > i7) {
                                break;
                            }
                            if (xg0Var.o != a.Q(F2)) {
                            }
                        }
                    }
                    i6--;
                }
                while (i2 >= G2) {
                    View F3 = F(i2);
                    if (F(i2) != null) {
                        this.c.k(i2);
                    }
                    lc1Var.h(F3);
                    i2--;
                }
                return;
            }
            if (dh0Var.f >= 0 && (G = G()) != 0) {
                int i8 = 0;
                View F4 = F(0);
                if (F4 == null || (i = zg0Var.c[a.Q(F4)]) == -1) {
                    return;
                }
                xg0 xg0Var2 = (xg0) this.x.get(i);
                while (true) {
                    if (i8 >= G) {
                        break;
                    }
                    View F5 = F(i8);
                    if (F5 != null) {
                        int i9 = dh0Var.f;
                        if (j() || !this.v) {
                            if (this.D.d(F5) > i9) {
                                break;
                            }
                            if (xg0Var2.p != a.Q(F5)) {
                                continue;
                            } else if (i >= this.x.size() - 1) {
                                i5 = i8;
                                break;
                            } else {
                                i += dh0Var.i;
                                xg0Var2 = (xg0) this.x.get(i);
                                i5 = i8;
                            }
                        } else {
                            if (this.D.g() - this.D.f(F5) > i9) {
                                break;
                            }
                            if (xg0Var2.p != a.Q(F5)) {
                            }
                        }
                    }
                    i8++;
                }
                while (i5 >= 0) {
                    View F6 = F(i5);
                    if (F(i5) != null) {
                        this.c.k(i5);
                    }
                    lc1Var.h(F6);
                    i5--;
                }
            }
        }
    }

    @Override // a.vg0
    public final void c(xg0 xg0Var) {
    }

    public final void c1(int i) {
        if (this.r != i) {
            s0();
            this.r = i;
            this.D = null;
            this.E = null;
            this.x.clear();
            bh0 bh0Var = this.C;
            bh0.b(bh0Var);
            bh0Var.d = 0;
            x0();
        }
    }

    @Override // a.vg0
    public final void d(View view, int i, int i2, xg0 xg0Var) {
        n(view, P);
        if (j()) {
            int i3 = ((fc1) view.getLayoutParams()).d.left + ((fc1) view.getLayoutParams()).d.right;
            xg0Var.e += i3;
            xg0Var.f += i3;
        } else {
            int i4 = ((fc1) view.getLayoutParams()).d.top + ((fc1) view.getLayoutParams()).d.bottom;
            xg0Var.e += i4;
            xg0Var.f += i4;
        }
    }

    public final boolean d1(View view, int i, int i2, ch0 ch0Var) {
        return (!view.isLayoutRequested() && this.j && V(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) ch0Var).width) && V(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) ch0Var).height)) ? false : true;
    }

    @Override // a.vg0
    public final int e(int i, int i2, int i3) {
        return a.H(p(), this.q, this.o, i2, i3);
    }

    public final void e1(int i) {
        int paddingRight;
        View V0 = V0(G() - 1, -1);
        if (i >= (V0 != null ? a.Q(V0) : -1)) {
            return;
        }
        int G = G();
        zg0 zg0Var = this.y;
        zg0Var.j(G);
        zg0Var.k(G);
        zg0Var.i(G);
        if (i >= zg0Var.c.length) {
            return;
        }
        this.N = i;
        View F = F(0);
        if (F == null) {
            return;
        }
        this.G = a.Q(F);
        if (j() || !this.v) {
            this.H = this.D.f(F) - this.D.i();
            return;
        }
        int d = this.D.d(F);
        m61 m61Var = this.D;
        int i2 = m61Var.d;
        a aVar = m61Var.f404a;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                paddingRight = aVar.getPaddingRight();
                break;
            default:
                paddingRight = aVar.getPaddingBottom();
                break;
        }
        this.H = paddingRight + d;
    }

    @Override // a.qc1
    public final PointF f(int i) {
        View F;
        if (G() == 0 || (F = F(0)) == null) {
            return null;
        }
        int i2 = i < a.Q(F) ? -1 : 1;
        return j() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    public final void f1(bh0 bh0Var, boolean z, boolean z2) {
        int i;
        if (z2) {
            int i2 = j() ? this.o : this.n;
            this.B.b = i2 == 0 || i2 == Integer.MIN_VALUE;
        } else {
            this.B.b = false;
        }
        if (j() || !this.v) {
            this.B.f107a = this.D.h() - bh0Var.c;
        } else {
            this.B.f107a = bh0Var.c - getPaddingRight();
        }
        dh0 dh0Var = this.B;
        dh0Var.d = bh0Var.f46a;
        dh0Var.h = 1;
        dh0Var.i = 1;
        dh0Var.e = bh0Var.c;
        dh0Var.f = Integer.MIN_VALUE;
        dh0Var.c = bh0Var.b;
        if (!z || this.x.size() <= 1 || (i = bh0Var.b) < 0 || i >= this.x.size() - 1) {
            return;
        }
        xg0 xg0Var = (xg0) this.x.get(bh0Var.b);
        dh0 dh0Var2 = this.B;
        dh0Var2.c++;
        dh0Var2.d += xg0Var.h;
    }

    @Override // a.vg0
    public final View g(int i) {
        return a(i);
    }

    public final void g1(bh0 bh0Var, boolean z, boolean z2) {
        if (z2) {
            int i = j() ? this.o : this.n;
            this.B.b = i == 0 || i == Integer.MIN_VALUE;
        } else {
            this.B.b = false;
        }
        if (j() || !this.v) {
            this.B.f107a = bh0Var.c - this.D.i();
        } else {
            this.B.f107a = (this.M.getWidth() - bh0Var.c) - this.D.i();
        }
        dh0 dh0Var = this.B;
        dh0Var.d = bh0Var.f46a;
        dh0Var.h = 1;
        dh0Var.i = -1;
        dh0Var.e = bh0Var.c;
        dh0Var.f = Integer.MIN_VALUE;
        int i2 = bh0Var.b;
        dh0Var.c = i2;
        if (!z || i2 <= 0) {
            return;
        }
        int size = this.x.size();
        int i3 = bh0Var.b;
        if (size > i3) {
            xg0 xg0Var = (xg0) this.x.get(i3);
            dh0 dh0Var2 = this.B;
            dh0Var2.c--;
            dh0Var2.d -= xg0Var.h;
        }
    }

    @Override // a.vg0
    public final int getAlignContent() {
        return 5;
    }

    @Override // a.vg0
    public final int getAlignItems() {
        return this.t;
    }

    @Override // a.vg0
    public final int getFlexDirection() {
        return this.r;
    }

    @Override // a.vg0
    public final int getFlexItemCount() {
        return this.A.b();
    }

    @Override // a.vg0
    public final List getFlexLinesInternal() {
        return this.x;
    }

    @Override // a.vg0
    public final int getFlexWrap() {
        return this.s;
    }

    @Override // a.vg0
    public final int getLargestMainSize() {
        if (this.x.size() == 0) {
            return 0;
        }
        int size = this.x.size();
        int i = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.max(i, ((xg0) this.x.get(i2)).e);
        }
        return i;
    }

    @Override // a.vg0
    public final int getMaxLine() {
        return this.u;
    }

    @Override // a.vg0
    public final int getSumOfCrossSize() {
        int size = this.x.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((xg0) this.x.get(i2)).g;
        }
        return i;
    }

    @Override // a.vg0
    public final void h(View view, int i) {
        this.K.put(i, view);
    }

    @Override // androidx.recyclerview.widget.a
    public final void h0(int i, int i2) {
        e1(i);
    }

    @Override // a.vg0
    public final int i(int i, int i2, int i3) {
        return a.H(o(), this.p, this.n, i2, i3);
    }

    @Override // a.vg0
    public final boolean j() {
        int i = this.r;
        return i == 0 || i == 1;
    }

    @Override // androidx.recyclerview.widget.a
    public final void j0(int i, int i2) {
        e1(Math.min(i, i2));
    }

    @Override // a.vg0
    public final int k(View view) {
        return j() ? ((fc1) view.getLayoutParams()).d.top + ((fc1) view.getLayoutParams()).d.bottom : ((fc1) view.getLayoutParams()).d.left + ((fc1) view.getLayoutParams()).d.right;
    }

    @Override // androidx.recyclerview.widget.a
    public final void k0(int i, int i2) {
        e1(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final void l0(int i) {
        e1(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final void m0(RecyclerView recyclerView, int i, int i2) {
        e1(i);
        e1(i);
    }

    @Override // androidx.recyclerview.widget.a
    public final void n0(lc1 lc1Var, rc1 rc1Var) {
        int i;
        int paddingRight;
        View F;
        boolean z;
        int i2;
        int i3;
        int i4;
        wl wlVar;
        int i5;
        this.z = lc1Var;
        this.A = rc1Var;
        int b = rc1Var.b();
        if (b == 0 && rc1Var.g) {
            return;
        }
        int P2 = P();
        int i6 = this.r;
        if (i6 == 0) {
            this.v = P2 == 1;
            this.w = this.s == 2;
        } else if (i6 == 1) {
            this.v = P2 != 1;
            this.w = this.s == 2;
        } else if (i6 == 2) {
            boolean z2 = P2 == 1;
            this.v = z2;
            if (this.s == 2) {
                this.v = !z2;
            }
            this.w = false;
        } else if (i6 != 3) {
            this.v = false;
            this.w = false;
        } else {
            boolean z3 = P2 == 1;
            this.v = z3;
            if (this.s == 2) {
                this.v = !z3;
            }
            this.w = true;
        }
        P0();
        if (this.B == null) {
            dh0 dh0Var = new dh0();
            dh0Var.h = 1;
            dh0Var.i = 1;
            this.B = dh0Var;
        }
        zg0 zg0Var = this.y;
        zg0Var.j(b);
        zg0Var.k(b);
        zg0Var.i(b);
        this.B.j = false;
        eh0 eh0Var = this.F;
        if (eh0Var != null && (i5 = eh0Var.c) >= 0 && i5 < b) {
            this.G = i5;
        }
        bh0 bh0Var = this.C;
        if (!bh0Var.f || this.G != -1 || eh0Var != null) {
            bh0.b(bh0Var);
            eh0 eh0Var2 = this.F;
            if (!rc1Var.g && (i = this.G) != -1) {
                if (i < 0 || i >= rc1Var.b()) {
                    this.G = -1;
                    this.H = Integer.MIN_VALUE;
                } else {
                    int i7 = this.G;
                    bh0Var.f46a = i7;
                    bh0Var.b = zg0Var.c[i7];
                    eh0 eh0Var3 = this.F;
                    if (eh0Var3 != null) {
                        int b2 = rc1Var.b();
                        int i8 = eh0Var3.c;
                        if (i8 >= 0 && i8 < b2) {
                            bh0Var.c = this.D.i() + eh0Var2.d;
                            bh0Var.g = true;
                            bh0Var.b = -1;
                            bh0Var.f = true;
                        }
                    }
                    if (this.H == Integer.MIN_VALUE) {
                        View B = B(this.G);
                        if (B == null) {
                            if (G() > 0 && (F = F(0)) != null) {
                                bh0Var.e = this.G < a.Q(F);
                            }
                            bh0.a(bh0Var);
                        } else if (this.D.e(B) > this.D.j()) {
                            bh0.a(bh0Var);
                        } else if (this.D.f(B) - this.D.i() < 0) {
                            bh0Var.c = this.D.i();
                            bh0Var.e = false;
                        } else if (this.D.h() - this.D.d(B) < 0) {
                            bh0Var.c = this.D.h();
                            bh0Var.e = true;
                        } else {
                            bh0Var.c = bh0Var.e ? this.D.k() + this.D.d(B) : this.D.f(B);
                        }
                    } else if (j() || !this.v) {
                        bh0Var.c = this.D.i() + this.H;
                    } else {
                        int i9 = this.H;
                        m61 m61Var = this.D;
                        int i10 = m61Var.d;
                        a aVar = m61Var.f404a;
                        switch (i10) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                paddingRight = aVar.getPaddingRight();
                                break;
                            default:
                                paddingRight = aVar.getPaddingBottom();
                                break;
                        }
                        bh0Var.c = i9 - paddingRight;
                    }
                    bh0Var.f = true;
                }
            }
            if (G() != 0) {
                View T0 = bh0Var.e ? T0(rc1Var.b()) : R0(rc1Var.b());
                if (T0 != null) {
                    FlexboxLayoutManager flexboxLayoutManager = bh0Var.h;
                    m61 m61Var2 = flexboxLayoutManager.s == 0 ? flexboxLayoutManager.E : flexboxLayoutManager.D;
                    if (flexboxLayoutManager.j() || !flexboxLayoutManager.v) {
                        if (bh0Var.e) {
                            bh0Var.c = m61Var2.k() + m61Var2.d(T0);
                        } else {
                            bh0Var.c = m61Var2.f(T0);
                        }
                    } else if (bh0Var.e) {
                        bh0Var.c = m61Var2.k() + m61Var2.f(T0);
                    } else {
                        bh0Var.c = m61Var2.d(T0);
                    }
                    int Q = a.Q(T0);
                    bh0Var.f46a = Q;
                    bh0Var.g = false;
                    int[] iArr = flexboxLayoutManager.y.c;
                    if (Q == -1) {
                        Q = 0;
                    }
                    int i11 = iArr[Q];
                    if (i11 == -1) {
                        i11 = 0;
                    }
                    bh0Var.b = i11;
                    int size = flexboxLayoutManager.x.size();
                    int i12 = bh0Var.b;
                    if (size > i12) {
                        bh0Var.f46a = ((xg0) flexboxLayoutManager.x.get(i12)).o;
                    }
                    bh0Var.f = true;
                }
            }
            bh0.a(bh0Var);
            bh0Var.f46a = 0;
            bh0Var.b = 0;
            bh0Var.f = true;
        }
        A(lc1Var);
        if (bh0Var.e) {
            g1(bh0Var, false, true);
        } else {
            f1(bh0Var, false, true);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.p, this.n);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.q, this.o);
        int i13 = this.p;
        int i14 = this.q;
        boolean j = j();
        Context context = this.L;
        if (j) {
            int i15 = this.I;
            z = (i15 == Integer.MIN_VALUE || i15 == i13) ? false : true;
            dh0 dh0Var2 = this.B;
            i2 = dh0Var2.b ? context.getResources().getDisplayMetrics().heightPixels : dh0Var2.f107a;
        } else {
            int i16 = this.J;
            z = (i16 == Integer.MIN_VALUE || i16 == i14) ? false : true;
            dh0 dh0Var3 = this.B;
            i2 = dh0Var3.b ? context.getResources().getDisplayMetrics().widthPixels : dh0Var3.f107a;
        }
        int i17 = i2;
        this.I = i13;
        this.J = i14;
        int i18 = this.N;
        wl wlVar2 = this.O;
        if (i18 != -1 || (this.G == -1 && !z)) {
            int min = i18 != -1 ? Math.min(i18, bh0Var.f46a) : bh0Var.f46a;
            wlVar2.e = null;
            wlVar2.d = 0;
            if (j()) {
                if (this.x.size() > 0) {
                    zg0Var.d(this.x, min);
                    this.y.b(this.O, makeMeasureSpec, makeMeasureSpec2, i17, min, bh0Var.f46a, this.x);
                } else {
                    zg0Var.i(b);
                    this.y.b(this.O, makeMeasureSpec, makeMeasureSpec2, i17, 0, -1, this.x);
                }
            } else if (this.x.size() > 0) {
                zg0Var.d(this.x, min);
                this.y.b(this.O, makeMeasureSpec2, makeMeasureSpec, i17, min, bh0Var.f46a, this.x);
            } else {
                zg0Var.i(b);
                this.y.b(this.O, makeMeasureSpec2, makeMeasureSpec, i17, 0, -1, this.x);
            }
            this.x = (List) wlVar2.e;
            zg0Var.h(makeMeasureSpec, makeMeasureSpec2, min);
            zg0Var.u(min);
        } else if (!bh0Var.e) {
            this.x.clear();
            wlVar2.e = null;
            wlVar2.d = 0;
            if (j()) {
                wlVar = wlVar2;
                this.y.b(this.O, makeMeasureSpec, makeMeasureSpec2, i17, 0, bh0Var.f46a, this.x);
            } else {
                wlVar = wlVar2;
                this.y.b(this.O, makeMeasureSpec2, makeMeasureSpec, i17, 0, bh0Var.f46a, this.x);
            }
            this.x = (List) wlVar.e;
            zg0Var.h(makeMeasureSpec, makeMeasureSpec2, 0);
            zg0Var.u(0);
            int i19 = zg0Var.c[bh0Var.f46a];
            bh0Var.b = i19;
            this.B.c = i19;
        }
        Q0(lc1Var, rc1Var, this.B);
        if (bh0Var.e) {
            i4 = this.B.e;
            f1(bh0Var, true, false);
            Q0(lc1Var, rc1Var, this.B);
            i3 = this.B.e;
        } else {
            i3 = this.B.e;
            g1(bh0Var, true, false);
            Q0(lc1Var, rc1Var, this.B);
            i4 = this.B.e;
        }
        if (G() > 0) {
            if (bh0Var.e) {
                Y0(X0(i3, lc1Var, rc1Var, true) + i4, lc1Var, rc1Var, false);
            } else {
                X0(Y0(i4, lc1Var, rc1Var, true) + i3, lc1Var, rc1Var, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean o() {
        if (this.s == 0) {
            return j();
        }
        if (j()) {
            int i = this.p;
            View view = this.M;
            if (i <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.a
    public final void o0(rc1 rc1Var) {
        this.F = null;
        this.G = -1;
        this.H = Integer.MIN_VALUE;
        this.N = -1;
        bh0.b(this.C);
        this.K.clear();
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean p() {
        if (this.s == 0) {
            return !j();
        }
        if (j()) {
            return true;
        }
        int i = this.q;
        View view = this.M;
        return i > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.a
    public final void p0(Parcelable parcelable) {
        if (parcelable instanceof eh0) {
            this.F = (eh0) parcelable;
            x0();
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final boolean q(fc1 fc1Var) {
        return fc1Var instanceof ch0;
    }

    @Override // androidx.recyclerview.widget.a
    public final Parcelable q0() {
        eh0 eh0Var = this.F;
        if (eh0Var != null) {
            eh0 eh0Var2 = new eh0();
            eh0Var2.c = eh0Var.c;
            eh0Var2.d = eh0Var.d;
            return eh0Var2;
        }
        eh0 eh0Var3 = new eh0();
        if (G() > 0) {
            View F = F(0);
            eh0Var3.c = a.Q(F);
            eh0Var3.d = this.D.f(F) - this.D.i();
        } else {
            eh0Var3.c = -1;
        }
        return eh0Var3;
    }

    @Override // a.vg0
    public final void setFlexLines(List list) {
        this.x = list;
    }

    @Override // androidx.recyclerview.widget.a
    public final int u(rc1 rc1Var) {
        return M0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int v(rc1 rc1Var) {
        return N0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int w(rc1 rc1Var) {
        return O0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int x(rc1 rc1Var) {
        return M0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int y(rc1 rc1Var) {
        return N0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final int y0(int i, lc1 lc1Var, rc1 rc1Var) {
        if (!j() || this.s == 0) {
            int Z0 = Z0(i, lc1Var, rc1Var);
            this.K.clear();
            return Z0;
        }
        int a1 = a1(i);
        this.C.d += a1;
        this.E.n(-a1);
        return a1;
    }

    @Override // androidx.recyclerview.widget.a
    public final int z(rc1 rc1Var) {
        return O0(rc1Var);
    }

    @Override // androidx.recyclerview.widget.a
    public final void z0(int i) {
        this.G = i;
        this.H = Integer.MIN_VALUE;
        eh0 eh0Var = this.F;
        if (eh0Var != null) {
            eh0Var.c = -1;
        }
        x0();
    }
}
