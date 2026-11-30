package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class py {
    public final ay A;
    public final ay B;
    public final ay C;
    public final ay D;
    public final ay E;
    public final ay[] F;
    public final ArrayList G;
    public final boolean[] H;
    public py I;
    public int J;
    public int K;
    public float L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public float S;
    public float T;
    public Object U;
    public int V;
    public String W;
    public int X;
    public int Y;
    public final float[] Z;

    /* renamed from: a, reason: collision with root package name */
    public boolean f477a = false;
    public final py[] a0;
    public ru b;
    public final py[] b0;
    public ru c;
    public final int[] c0;
    public final ku0 d;
    public final ps1 e;
    public final boolean[] f;
    public final int[] g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final int[] l;
    public int m;
    public int n;
    public float o;
    public int p;
    public int q;
    public float r;
    public int s;
    public float t;
    public final int[] u;
    public float v;
    public boolean w;
    public final ay x;
    public final ay y;
    public final ay z;

    public py() {
        ku0 ku0Var = new ku0(this);
        ku0Var.h.e = 4;
        ku0Var.i.e = 5;
        ku0Var.f = 0;
        this.d = ku0Var;
        ps1 ps1Var = new ps1(this);
        z40 z40Var = new z40(ps1Var);
        ps1Var.k = z40Var;
        ps1Var.l = null;
        ps1Var.h.e = 6;
        ps1Var.i.e = 7;
        z40Var.e = 8;
        ps1Var.f = 1;
        this.e = ps1Var;
        this.f = new boolean[]{true, true};
        this.g = new int[]{0, 0, 0, 0};
        this.h = -1;
        this.i = -1;
        this.j = 0;
        this.k = 0;
        this.l = new int[2];
        this.m = 0;
        this.n = 0;
        this.o = 1.0f;
        this.p = 0;
        this.q = 0;
        this.r = 1.0f;
        this.s = -1;
        this.t = 1.0f;
        this.u = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.v = 0.0f;
        this.w = false;
        ay ayVar = new ay(this, 2);
        this.x = ayVar;
        ay ayVar2 = new ay(this, 3);
        this.y = ayVar2;
        ay ayVar3 = new ay(this, 4);
        this.z = ayVar3;
        ay ayVar4 = new ay(this, 5);
        this.A = ayVar4;
        ay ayVar5 = new ay(this, 6);
        this.B = ayVar5;
        ay ayVar6 = new ay(this, 8);
        this.C = ayVar6;
        ay ayVar7 = new ay(this, 9);
        this.D = ayVar7;
        ay ayVar8 = new ay(this, 7);
        this.E = ayVar8;
        this.F = new ay[]{ayVar, ayVar3, ayVar2, ayVar4, ayVar5, ayVar8};
        ArrayList arrayList = new ArrayList();
        this.G = arrayList;
        this.H = new boolean[2];
        this.c0 = new int[]{1, 1};
        this.I = null;
        this.J = 0;
        this.K = 0;
        this.L = 0.0f;
        this.M = -1;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.S = 0.5f;
        this.T = 0.5f;
        this.V = 0;
        this.W = null;
        this.X = 0;
        this.Y = 0;
        this.Z = new float[]{-1.0f, -1.0f};
        this.a0 = new py[]{null, null};
        this.b0 = new py[]{null, null};
        arrayList.add(ayVar);
        arrayList.add(ayVar2);
        arrayList.add(ayVar3);
        arrayList.add(ayVar4);
        arrayList.add(ayVar6);
        arrayList.add(ayVar7);
        arrayList.add(ayVar8);
        arrayList.add(ayVar5);
    }

    public void A(boolean z, boolean z2) {
        int i;
        int i2;
        ku0 ku0Var = this.d;
        boolean z3 = z & ku0Var.g;
        ps1 ps1Var = this.e;
        boolean z4 = z2 & ps1Var.g;
        int i3 = ku0Var.h.g;
        int i4 = ps1Var.h.g;
        int i5 = ku0Var.i.g;
        int i6 = ps1Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.N = i3;
        }
        if (z4) {
            this.O = i4;
        }
        if (this.V == 8) {
            this.J = 0;
            this.K = 0;
            return;
        }
        int[] iArr = this.c0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.J)) {
                i8 = i2;
            }
            this.J = i8;
            int i10 = this.Q;
            if (i8 < i10) {
                this.J = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.K)) {
                i9 = i;
            }
            this.K = i9;
            int i11 = this.R;
            if (i9 < i11) {
                this.K = i11;
            }
        }
    }

    public void B(yy0 yy0Var) {
        int i;
        int i2;
        ay ayVar = this.x;
        yy0Var.getClass();
        int m = yy0.m(ayVar);
        int m2 = yy0.m(this.y);
        int m3 = yy0.m(this.z);
        int m4 = yy0.m(this.A);
        ku0 ku0Var = this.d;
        z40 z40Var = ku0Var.h;
        if (z40Var.j) {
            z40 z40Var2 = ku0Var.i;
            if (z40Var2.j) {
                m = z40Var.g;
                m3 = z40Var2.g;
            }
        }
        ps1 ps1Var = this.e;
        z40 z40Var3 = ps1Var.h;
        if (z40Var3.j) {
            z40 z40Var4 = ps1Var.i;
            if (z40Var4.j) {
                m2 = z40Var3.g;
                m4 = z40Var4.g;
            }
        }
        int i3 = m4 - m2;
        if (m3 - m < 0 || i3 < 0 || m == Integer.MIN_VALUE || m == Integer.MAX_VALUE || m2 == Integer.MIN_VALUE || m2 == Integer.MAX_VALUE || m3 == Integer.MIN_VALUE || m3 == Integer.MAX_VALUE || m4 == Integer.MIN_VALUE || m4 == Integer.MAX_VALUE) {
            m = 0;
            m2 = 0;
            m3 = 0;
            m4 = 0;
        }
        int i4 = m3 - m;
        int i5 = m4 - m2;
        this.N = m;
        this.O = m2;
        if (this.V == 8) {
            this.J = 0;
            this.K = 0;
            return;
        }
        int[] iArr = this.c0;
        if (iArr[0] == 1 && i4 < (i2 = this.J)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.K)) {
            i5 = i;
        }
        this.J = i4;
        this.K = i5;
        int i6 = this.R;
        if (i5 < i6) {
            this.K = i6;
        }
        int i7 = this.Q;
        if (i4 < i7) {
            this.J = i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0491 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x02f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(yy0 yy0Var) {
        el1 el1Var;
        el1 el1Var2;
        ay ayVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ku0 ku0Var;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z5;
        char c;
        boolean z6;
        char c2;
        int i5;
        ay ayVar2;
        int[] iArr;
        int[] iArr2;
        ay ayVar3;
        el1 el1Var3;
        el1 el1Var4;
        el1 el1Var5;
        el1 el1Var6;
        el1 el1Var7;
        ay ayVar4;
        ps1 ps1Var;
        z40 z40Var;
        py pyVar;
        yy0 yy0Var2;
        el1 el1Var8;
        el1 el1Var9;
        el1 el1Var10;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z7;
        int i10;
        ay ayVar5;
        boolean z8;
        el1 el1Var11;
        el1 el1Var12;
        int i11;
        yy0 yy0Var3;
        boolean r;
        boolean s;
        boolean z9;
        boolean z10;
        boolean z11;
        ay ayVar6 = this.x;
        el1 j = yy0Var.j(ayVar6);
        ay ayVar7 = this.z;
        el1 j2 = yy0Var.j(ayVar7);
        ay ayVar8 = this.y;
        el1 j3 = yy0Var.j(ayVar8);
        ay ayVar9 = this.A;
        el1 j4 = yy0Var.j(ayVar9);
        ay ayVar10 = this.B;
        el1 j5 = yy0Var.j(ayVar10);
        ku0 ku0Var2 = this.d;
        z40 z40Var2 = ku0Var2.h;
        boolean z12 = z40Var2.j;
        boolean[] zArr = this.f;
        ps1 ps1Var2 = this.e;
        if (z12 && ku0Var2.i.j && ps1Var2.h.j && ps1Var2.i.j) {
            yy0Var.d(j, z40Var2.g);
            yy0Var.d(j2, ku0Var2.i.g);
            yy0Var.d(j3, ps1Var2.h.g);
            yy0Var.d(j4, ps1Var2.i.g);
            yy0Var.d(j5, ps1Var2.k.g);
            py pyVar2 = this.I;
            if (pyVar2 != null) {
                int[] iArr3 = pyVar2.c0;
                boolean z13 = iArr3[0] == 2;
                boolean z14 = iArr3[1] == 2;
                if (z13 && zArr[0] && !r()) {
                    yy0Var.f(yy0Var.j(this.I.z), j2, 0, 8);
                }
                if (z14 && zArr[1] && !s()) {
                    yy0Var.f(yy0Var.j(this.I.A), j4, 0, 8);
                    return;
                }
                return;
            }
            return;
        }
        py pyVar3 = this.I;
        if (pyVar3 != null) {
            int[] iArr4 = pyVar3.c0;
            boolean z15 = iArr4[0] == 2;
            boolean z16 = iArr4[1] == 2;
            if (q(0)) {
                el1Var = j3;
                ((qy) this.I).C(this, 0);
                r = true;
            } else {
                el1Var = j3;
                r = r();
            }
            if (q(1)) {
                el1Var2 = j5;
                ((qy) this.I).C(this, 1);
                s = true;
            } else {
                el1Var2 = j5;
                s = s();
            }
            if (r || !z15) {
                z9 = r;
            } else {
                z9 = r;
                if (this.V != 8 && ayVar6.d == null && ayVar7.d == null) {
                    z10 = z15;
                    yy0Var.f(yy0Var.j(this.I.z), j2, 0, 1);
                    if (s && z16 && this.V != 8 && ayVar8.d == null) {
                        ayVar = ayVar9;
                        if (ayVar.d == null && ayVar10 == null) {
                            z11 = z16;
                            yy0Var.f(yy0Var.j(this.I.A), j4, 0, 1);
                            z3 = s;
                            z = z11;
                            z4 = z9;
                            z2 = z10;
                        }
                    } else {
                        ayVar = ayVar9;
                    }
                    z11 = z16;
                    z3 = s;
                    z = z11;
                    z4 = z9;
                    z2 = z10;
                }
            }
            z10 = z15;
            if (s) {
            }
            ayVar = ayVar9;
            z11 = z16;
            z3 = s;
            z = z11;
            z4 = z9;
            z2 = z10;
        } else {
            el1Var = j3;
            el1Var2 = j5;
            ayVar = ayVar9;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        int i12 = this.J;
        int i13 = this.Q;
        if (i12 >= i13) {
            i13 = i12;
        }
        int i14 = this.K;
        int i15 = this.R;
        if (i14 >= i15) {
            i15 = i14;
        }
        int[] iArr5 = this.c0;
        int i16 = i13;
        int i17 = iArr5[0];
        int i18 = i15;
        boolean z17 = i17 != 3;
        int i19 = iArr5[1];
        boolean z18 = i19 != 3;
        int i20 = this.M;
        this.s = i20;
        float f = this.L;
        this.t = f;
        int i21 = this.j;
        int i22 = this.k;
        if (f > 0.0f) {
            ku0Var = ku0Var2;
            if (this.V != 8) {
                if (i17 == 3 && i21 == 0) {
                    i21 = 3;
                }
                if (i19 == 3 && i22 == 0) {
                    i22 = 3;
                }
                if (i17 == 3 && i19 == 3 && i21 == 3 && i22 == 3) {
                    if (i20 == -1) {
                        if (z17 && !z18) {
                            this.s = 0;
                        } else if (!z17 && z18) {
                            this.s = 1;
                            if (i20 == -1) {
                                this.t = 1.0f / f;
                            }
                        }
                    }
                    if (this.s == 0 && (!ayVar8.f() || !ayVar.f())) {
                        this.s = 1;
                    } else if (this.s == 1 && (!ayVar6.f() || !ayVar7.f())) {
                        this.s = 0;
                    }
                    if (this.s == -1 && (!ayVar8.f() || !ayVar.f() || !ayVar6.f() || !ayVar7.f())) {
                        if (ayVar8.f() && ayVar.f()) {
                            this.s = 0;
                        } else if (ayVar6.f() && ayVar7.f()) {
                            this.t = 1.0f / this.t;
                            this.s = 1;
                        }
                    }
                    if (this.s == -1) {
                        int i23 = this.m;
                        if (i23 > 0 && this.p == 0) {
                            this.s = 0;
                        } else if (i23 == 0 && this.p > 0) {
                            this.t = 1.0f / this.t;
                            this.s = 1;
                        }
                    }
                } else if (i17 == 3 && i21 == 3) {
                    this.s = 0;
                    i3 = (int) (f * i14);
                    if (i19 != 3) {
                        i2 = i22;
                        i4 = i18;
                        z5 = false;
                        i = 4;
                        int[] iArr6 = this.l;
                        iArr6[0] = i;
                        iArr6[1] = i2;
                        if (z5) {
                        }
                        c2 = 0;
                        z6 = false;
                        if (iArr5[c2] != 2) {
                        }
                        if (r37) {
                        }
                        ay ayVar11 = this.E;
                        boolean z19 = !ayVar11.f();
                        boolean[] zArr2 = this.H;
                        boolean z20 = zArr2[0];
                        boolean z21 = zArr2[1];
                        i5 = this.h;
                        int[] iArr7 = this.u;
                        if (i5 != 2) {
                        }
                        ps1Var = ps1Var2;
                        z40Var = ps1Var.h;
                        if (z40Var.j) {
                        }
                        pyVar = this;
                        yy0Var2 = yy0Var;
                        el1Var8 = el1Var5;
                        el1Var9 = el1Var3;
                        el1Var10 = el1Var4;
                        i6 = 8;
                        i7 = 0;
                        i8 = 1;
                        i9 = 1;
                        if (pyVar.i == 2) {
                        }
                        el1Var11 = el1Var9;
                        el1Var12 = el1Var10;
                        if (z5) {
                        }
                        if (ayVar4.f()) {
                        }
                    } else {
                        i = i21;
                        i2 = i22;
                        i4 = i18;
                        z5 = true;
                        int[] iArr62 = this.l;
                        iArr62[0] = i;
                        iArr62[1] = i2;
                        if (z5) {
                        }
                        c2 = 0;
                        z6 = false;
                        if (iArr5[c2] != 2) {
                        }
                        if (r37) {
                        }
                        ay ayVar112 = this.E;
                        boolean z192 = !ayVar112.f();
                        boolean[] zArr22 = this.H;
                        boolean z202 = zArr22[0];
                        boolean z212 = zArr22[1];
                        i5 = this.h;
                        int[] iArr72 = this.u;
                        if (i5 != 2) {
                        }
                        ps1Var = ps1Var2;
                        z40Var = ps1Var.h;
                        if (z40Var.j) {
                        }
                        pyVar = this;
                        yy0Var2 = yy0Var;
                        el1Var8 = el1Var5;
                        el1Var9 = el1Var3;
                        el1Var10 = el1Var4;
                        i6 = 8;
                        i7 = 0;
                        i8 = 1;
                        i9 = 1;
                        if (pyVar.i == 2) {
                        }
                        el1Var11 = el1Var9;
                        el1Var12 = el1Var10;
                        if (z5) {
                        }
                        if (ayVar4.f()) {
                        }
                    }
                } else if (i19 == 3 && i22 == 3) {
                    this.s = 1;
                    if (i20 == -1) {
                        this.t = 1.0f / f;
                    }
                    int i24 = (int) (this.t * i12);
                    i = i21;
                    if (i17 != 3) {
                        i4 = i24;
                        i3 = i16;
                        z5 = false;
                        i2 = 4;
                        int[] iArr622 = this.l;
                        iArr622[0] = i;
                        iArr622[1] = i2;
                        if (z5) {
                            c = 65535;
                        } else {
                            int i25 = this.s;
                            c = 65535;
                            if (i25 == 0 || i25 == -1) {
                                c2 = 0;
                                z6 = true;
                                boolean z22 = iArr5[c2] != 2 && (this instanceof qy);
                                int i26 = z22 ? 0 : i3;
                                ay ayVar1122 = this.E;
                                boolean z1922 = !ayVar1122.f();
                                boolean[] zArr222 = this.H;
                                boolean z2022 = zArr222[0];
                                boolean z2122 = zArr222[1];
                                i5 = this.h;
                                int[] iArr722 = this.u;
                                if (i5 != 2) {
                                    ku0 ku0Var3 = ku0Var;
                                    z40 z40Var3 = ku0Var3.h;
                                    if (!z40Var3.j || !ku0Var3.i.j) {
                                        py pyVar4 = this.I;
                                        el1 j6 = pyVar4 != null ? yy0Var.j(pyVar4.z) : null;
                                        py pyVar5 = this.I;
                                        el1Var5 = el1Var2;
                                        iArr = iArr722;
                                        iArr2 = iArr5;
                                        el1Var3 = j4;
                                        ayVar3 = ayVar10;
                                        ayVar2 = ayVar;
                                        el1Var4 = el1Var;
                                        el1Var6 = j2;
                                        ayVar4 = ayVar1122;
                                        el1Var7 = j;
                                        d(yy0Var, true, z2, z, zArr[0], pyVar5 != null ? yy0Var.j(pyVar5.x) : null, j6, iArr5[0], z22, this.x, this.z, this.N, i26, this.Q, iArr[0], this.S, z6, z4, z3, z2022, i, i2, this.m, this.n, this.o, z1922);
                                        ps1Var = ps1Var2;
                                        z40Var = ps1Var.h;
                                        if (z40Var.j || !ps1Var.i.j) {
                                            pyVar = this;
                                            yy0Var2 = yy0Var;
                                            el1Var8 = el1Var5;
                                            el1Var9 = el1Var3;
                                            el1Var10 = el1Var4;
                                            i6 = 8;
                                            i7 = 0;
                                            i8 = 1;
                                            i9 = 1;
                                        } else {
                                            yy0Var2 = yy0Var;
                                            el1Var10 = el1Var4;
                                            yy0Var2.d(el1Var10, z40Var.g);
                                            el1Var9 = el1Var3;
                                            yy0Var2.d(el1Var9, ps1Var.i.g);
                                            el1Var8 = el1Var5;
                                            yy0Var2.d(el1Var8, ps1Var.k.g);
                                            pyVar = this;
                                            py pyVar6 = pyVar.I;
                                            if (pyVar6 == null || z3 || !z) {
                                                i6 = 8;
                                                i7 = 0;
                                                i8 = 1;
                                            } else {
                                                i8 = 1;
                                                if (zArr[1]) {
                                                    i6 = 8;
                                                    i7 = 0;
                                                    yy0Var2.f(yy0Var2.j(pyVar6.A), el1Var9, 0, 8);
                                                } else {
                                                    i6 = 8;
                                                    i7 = 0;
                                                }
                                            }
                                            i9 = i7;
                                        }
                                        if (pyVar.i == 2 || i9 == 0) {
                                            el1Var11 = el1Var9;
                                            el1Var12 = el1Var10;
                                        } else {
                                            z7 = (iArr2[i8] == 2 || !(pyVar instanceof qy)) ? i7 : i8;
                                            if (z7) {
                                                i4 = i7;
                                            }
                                            int i27 = (z5 || !((i11 = pyVar.s) == i8 || i11 == -1)) ? i7 : i8;
                                            py pyVar7 = pyVar.I;
                                            el1 j7 = pyVar7 == null ? yy0Var2.j(pyVar7.A) : null;
                                            py pyVar8 = pyVar.I;
                                            el1 j8 = pyVar8 != null ? yy0Var2.j(pyVar8.y) : null;
                                            i10 = pyVar.P;
                                            if (i10 <= 0 || pyVar.V == i6) {
                                                yy0Var2.e(el1Var8, el1Var10, i10, i6);
                                                ayVar5 = ayVar3.d;
                                                if (ayVar5 == null) {
                                                    yy0Var2.e(el1Var8, yy0Var2.j(ayVar5), i7, i6);
                                                    if (z) {
                                                        yy0Var2.f(j7, yy0Var2.j(ayVar2), i7, 5);
                                                    }
                                                    z8 = i7;
                                                    el1Var11 = el1Var9;
                                                    el1Var12 = el1Var10;
                                                    d(yy0Var, false, z, z2, zArr[i8], j8, j7, iArr2[i8], z7, pyVar.y, pyVar.A, pyVar.O, i4, pyVar.R, iArr[i8], pyVar.T, i27, z3, z4, z2122, i2, i, pyVar.p, pyVar.q, pyVar.r, z8);
                                                } else if (pyVar.V == i6) {
                                                    yy0Var2.e(el1Var8, el1Var10, i7, i6);
                                                }
                                            }
                                            z8 = z1922;
                                            el1Var11 = el1Var9;
                                            el1Var12 = el1Var10;
                                            d(yy0Var, false, z, z2, zArr[i8], j8, j7, iArr2[i8], z7, pyVar.y, pyVar.A, pyVar.O, i4, pyVar.R, iArr[i8], pyVar.T, i27, z3, z4, z2122, i2, i, pyVar.p, pyVar.q, pyVar.r, z8);
                                        }
                                        if (z5) {
                                            yy0Var3 = yy0Var;
                                        } else if (this.s == 1) {
                                            float f2 = this.t;
                                            pq k = yy0Var.k();
                                            k.d.c(el1Var11, -1.0f);
                                            k.d.c(el1Var12, 1.0f);
                                            k.d.c(el1Var6, f2);
                                            k.d.c(el1Var7, -f2);
                                            yy0Var3 = yy0Var;
                                            yy0Var3.c(k);
                                        } else {
                                            yy0Var3 = yy0Var;
                                            float f3 = this.t;
                                            pq k2 = yy0Var.k();
                                            k2.d.c(el1Var6, -1.0f);
                                            k2.d.c(el1Var7, 1.0f);
                                            k2.d.c(el1Var11, f3);
                                            k2.d.c(el1Var12, -f3);
                                            yy0Var3.c(k2);
                                        }
                                        if (ayVar4.f()) {
                                            return;
                                        }
                                        ay ayVar12 = ayVar4;
                                        py pyVar9 = ayVar12.d.b;
                                        float radians = (float) Math.toRadians(this.v + 90.0f);
                                        int c3 = ayVar12.c();
                                        el1 j9 = yy0Var3.j(h(2));
                                        el1 j10 = yy0Var3.j(h(3));
                                        el1 j11 = yy0Var3.j(h(4));
                                        el1 j12 = yy0Var3.j(h(5));
                                        el1 j13 = yy0Var3.j(pyVar9.h(2));
                                        el1 j14 = yy0Var3.j(pyVar9.h(3));
                                        el1 j15 = yy0Var3.j(pyVar9.h(4));
                                        el1 j16 = yy0Var3.j(pyVar9.h(5));
                                        pq k3 = yy0Var.k();
                                        double d = radians;
                                        double d2 = c3;
                                        float sin = (float) (Math.sin(d) * d2);
                                        k3.d.c(j14, 0.5f);
                                        k3.d.c(j16, 0.5f);
                                        k3.d.c(j10, -0.5f);
                                        k3.d.c(j12, -0.5f);
                                        k3.b = -sin;
                                        yy0Var3.c(k3);
                                        pq k4 = yy0Var.k();
                                        float cos = (float) (Math.cos(d) * d2);
                                        k4.d.c(j13, 0.5f);
                                        k4.d.c(j15, 0.5f);
                                        k4.d.c(j9, -0.5f);
                                        k4.d.c(j11, -0.5f);
                                        k4.b = -cos;
                                        yy0Var3.c(k4);
                                        return;
                                    }
                                    yy0Var.d(j, z40Var3.g);
                                    yy0Var.d(j2, ku0Var3.i.g);
                                    if (this.I != null && z2 && zArr[0] && !r()) {
                                        yy0Var.f(yy0Var.j(this.I.z), j2, 0, 8);
                                    }
                                    ayVar2 = ayVar;
                                    el1Var6 = j2;
                                    ayVar4 = ayVar1122;
                                    el1Var7 = j;
                                    iArr = iArr722;
                                    iArr2 = iArr5;
                                    ayVar3 = ayVar10;
                                    el1Var3 = j4;
                                    el1Var4 = el1Var;
                                    el1Var5 = el1Var2;
                                } else {
                                    ayVar2 = ayVar;
                                    iArr = iArr722;
                                    iArr2 = iArr5;
                                    ayVar3 = ayVar10;
                                    el1Var3 = j4;
                                    el1Var4 = el1Var;
                                    el1Var5 = el1Var2;
                                    el1Var6 = j2;
                                    el1Var7 = j;
                                    ayVar4 = ayVar1122;
                                }
                                ps1Var = ps1Var2;
                                z40Var = ps1Var.h;
                                if (z40Var.j) {
                                }
                                pyVar = this;
                                yy0Var2 = yy0Var;
                                el1Var8 = el1Var5;
                                el1Var9 = el1Var3;
                                el1Var10 = el1Var4;
                                i6 = 8;
                                i7 = 0;
                                i8 = 1;
                                i9 = 1;
                                if (pyVar.i == 2) {
                                    if (iArr2[i8] == 2) {
                                    }
                                    if (z7) {
                                    }
                                    if (z5) {
                                    }
                                    py pyVar72 = pyVar.I;
                                    if (pyVar72 == null) {
                                    }
                                    py pyVar82 = pyVar.I;
                                    if (pyVar82 != null) {
                                    }
                                    i10 = pyVar.P;
                                    if (i10 <= 0) {
                                    }
                                    yy0Var2.e(el1Var8, el1Var10, i10, i6);
                                    ayVar5 = ayVar3.d;
                                    if (ayVar5 == null) {
                                    }
                                }
                                el1Var11 = el1Var9;
                                el1Var12 = el1Var10;
                                if (z5) {
                                }
                                if (ayVar4.f()) {
                                }
                            }
                        }
                        c2 = 0;
                        z6 = false;
                        if (iArr5[c2] != 2) {
                        }
                        if (z22) {
                        }
                        ay ayVar11222 = this.E;
                        boolean z19222 = !ayVar11222.f();
                        boolean[] zArr2222 = this.H;
                        boolean z20222 = zArr2222[0];
                        boolean z21222 = zArr2222[1];
                        i5 = this.h;
                        int[] iArr7222 = this.u;
                        if (i5 != 2) {
                        }
                        ps1Var = ps1Var2;
                        z40Var = ps1Var.h;
                        if (z40Var.j) {
                        }
                        pyVar = this;
                        yy0Var2 = yy0Var;
                        el1Var8 = el1Var5;
                        el1Var9 = el1Var3;
                        el1Var10 = el1Var4;
                        i6 = 8;
                        i7 = 0;
                        i8 = 1;
                        i9 = 1;
                        if (pyVar.i == 2) {
                        }
                        el1Var11 = el1Var9;
                        el1Var12 = el1Var10;
                        if (z5) {
                        }
                        if (ayVar4.f()) {
                        }
                    } else {
                        i2 = i22;
                        i4 = i24;
                        i3 = i16;
                        z5 = true;
                        int[] iArr6222 = this.l;
                        iArr6222[0] = i;
                        iArr6222[1] = i2;
                        if (z5) {
                        }
                        c2 = 0;
                        z6 = false;
                        if (iArr5[c2] != 2) {
                        }
                        if (z22) {
                        }
                        ay ayVar112222 = this.E;
                        boolean z192222 = !ayVar112222.f();
                        boolean[] zArr22222 = this.H;
                        boolean z202222 = zArr22222[0];
                        boolean z212222 = zArr22222[1];
                        i5 = this.h;
                        int[] iArr72222 = this.u;
                        if (i5 != 2) {
                        }
                        ps1Var = ps1Var2;
                        z40Var = ps1Var.h;
                        if (z40Var.j) {
                        }
                        pyVar = this;
                        yy0Var2 = yy0Var;
                        el1Var8 = el1Var5;
                        el1Var9 = el1Var3;
                        el1Var10 = el1Var4;
                        i6 = 8;
                        i7 = 0;
                        i8 = 1;
                        i9 = 1;
                        if (pyVar.i == 2) {
                        }
                        el1Var11 = el1Var9;
                        el1Var12 = el1Var10;
                        if (z5) {
                        }
                        if (ayVar4.f()) {
                        }
                    }
                }
                i = i21;
                i2 = i22;
                i3 = i16;
                i4 = i18;
                z5 = true;
                int[] iArr62222 = this.l;
                iArr62222[0] = i;
                iArr62222[1] = i2;
                if (z5) {
                }
                c2 = 0;
                z6 = false;
                if (iArr5[c2] != 2) {
                }
                if (z22) {
                }
                ay ayVar1122222 = this.E;
                boolean z1922222 = !ayVar1122222.f();
                boolean[] zArr222222 = this.H;
                boolean z2022222 = zArr222222[0];
                boolean z2122222 = zArr222222[1];
                i5 = this.h;
                int[] iArr722222 = this.u;
                if (i5 != 2) {
                }
                ps1Var = ps1Var2;
                z40Var = ps1Var.h;
                if (z40Var.j) {
                }
                pyVar = this;
                yy0Var2 = yy0Var;
                el1Var8 = el1Var5;
                el1Var9 = el1Var3;
                el1Var10 = el1Var4;
                i6 = 8;
                i7 = 0;
                i8 = 1;
                i9 = 1;
                if (pyVar.i == 2) {
                }
                el1Var11 = el1Var9;
                el1Var12 = el1Var10;
                if (z5) {
                }
                if (ayVar4.f()) {
                }
            }
        } else {
            ku0Var = ku0Var2;
        }
        i = i21;
        i2 = i22;
        i3 = i16;
        i4 = i18;
        z5 = false;
        int[] iArr622222 = this.l;
        iArr622222[0] = i;
        iArr622222[1] = i2;
        if (z5) {
        }
        c2 = 0;
        z6 = false;
        if (iArr5[c2] != 2) {
        }
        if (z22) {
        }
        ay ayVar11222222 = this.E;
        boolean z19222222 = !ayVar11222222.f();
        boolean[] zArr2222222 = this.H;
        boolean z20222222 = zArr2222222[0];
        boolean z21222222 = zArr2222222[1];
        i5 = this.h;
        int[] iArr7222222 = this.u;
        if (i5 != 2) {
        }
        ps1Var = ps1Var2;
        z40Var = ps1Var.h;
        if (z40Var.j) {
        }
        pyVar = this;
        yy0Var2 = yy0Var;
        el1Var8 = el1Var5;
        el1Var9 = el1Var3;
        el1Var10 = el1Var4;
        i6 = 8;
        i7 = 0;
        i8 = 1;
        i9 = 1;
        if (pyVar.i == 2) {
        }
        el1Var11 = el1Var9;
        el1Var12 = el1Var10;
        if (z5) {
        }
        if (ayVar4.f()) {
        }
    }

    public boolean c() {
        return this.V != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02bb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0322 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x040e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(yy0 yy0Var, boolean z, boolean z2, boolean z3, boolean z4, el1 el1Var, el1 el1Var2, int i, boolean z5, ay ayVar, ay ayVar2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, int i6, int i7, int i8, int i9, float f2, boolean z10) {
        int i10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        boolean z12;
        el1 j;
        el1 j2;
        el1 el1Var3;
        el1 el1Var4;
        el1 el1Var5;
        el1 el1Var6;
        boolean z13;
        int i14;
        int i15;
        char c;
        int i16;
        ay ayVar3;
        el1 el1Var7;
        int i17;
        boolean z14;
        boolean z15;
        boolean z16;
        int i18;
        int i19;
        boolean z17;
        int i20;
        boolean z18;
        boolean z19;
        boolean z20;
        el1 el1Var8;
        el1 el1Var9;
        el1 el1Var10;
        el1 el1Var11;
        boolean z21;
        int i21;
        int i22;
        int i23;
        el1 el1Var12;
        py pyVar;
        py pyVar2;
        el1 el1Var13;
        el1 el1Var14;
        el1 el1Var15;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        boolean z22;
        boolean z23;
        int i31;
        el1 el1Var16;
        int i32;
        int i33 = i8;
        int i34 = i9;
        el1 j3 = yy0Var.j(ayVar);
        el1 j4 = yy0Var.j(ayVar2);
        el1 j5 = yy0Var.j(ayVar.d);
        el1 j6 = yy0Var.j(ayVar2.d);
        boolean f3 = ayVar.f();
        boolean f4 = ayVar2.f();
        boolean f5 = this.E.f();
        int i35 = f4 ? (f3 ? 1 : 0) + 1 : f3 ? 1 : 0;
        if (f5) {
            i35++;
        }
        int i36 = i35;
        int i37 = z6 ? 3 : i6;
        if (i == 0) {
            throw null;
        }
        int i38 = i - 1;
        boolean z24 = (i38 == 0 || i38 == 1 || i38 != 2 || i37 == 4) ? false : true;
        if (this.V == 8) {
            i10 = 0;
            z24 = false;
        } else {
            i10 = i3;
        }
        if (z10) {
            if (!f3 && !f4 && !f5) {
                yy0Var.d(j3, i2);
            } else if (f3 && !f4) {
                z11 = f5;
                i11 = 8;
                yy0Var.e(j3, j5, ayVar.c(), 8);
            }
            z11 = f5;
            i11 = 8;
        } else {
            z11 = f5;
            i11 = 8;
        }
        if (z24) {
            if (i36 == 2 || z6 || !(i37 == 1 || i37 == 0)) {
                if (i33 == -2) {
                    i33 = i10;
                }
                if (i34 == -2) {
                    i34 = i10;
                }
                if (i10 > 0 && i37 != 1) {
                    i10 = 0;
                }
                if (i33 > 0) {
                    yy0Var.f(j4, j3, i33, 8);
                    i10 = Math.max(i10, i33);
                }
                if (i34 > 0) {
                    if (!z2 || i37 != 1) {
                        yy0Var.g(j4, j3, i34, 8);
                    }
                    i10 = Math.min(i10, i34);
                }
                if (i37 == 1) {
                    if (z2) {
                        yy0Var.e(j4, j3, i10, 8);
                    } else if (z7) {
                        yy0Var.e(j4, j3, i10, 5);
                        yy0Var.g(j4, j3, i10, 8);
                    } else {
                        yy0Var.e(j4, j3, i10, 5);
                        yy0Var.g(j4, j3, i10, 8);
                    }
                } else {
                    if (i37 != 2) {
                        i12 = i36;
                        i13 = i33;
                        z12 = true;
                        if (!z10) {
                            el1Var3 = el1Var;
                            el1Var4 = el1Var2;
                            el1Var5 = j4;
                            el1Var6 = j3;
                            z13 = z12;
                            i14 = i12;
                            i15 = 8;
                            c = 1;
                            i16 = 2;
                        } else if (z7) {
                            el1Var3 = el1Var;
                            el1Var4 = el1Var2;
                            el1Var5 = j4;
                            el1Var6 = j3;
                            z13 = z12;
                            i14 = i12;
                            i16 = 2;
                            i15 = 8;
                            c = 1;
                        } else {
                            if ((f3 || f4 || z11) && (!f3 || f4)) {
                                if (f3 || !f4) {
                                    el1Var7 = j6;
                                    i17 = 5;
                                    if (f3 && f4) {
                                        py pyVar3 = ayVar.d.b;
                                        py pyVar4 = ayVar2.d.b;
                                        py pyVar5 = this.I;
                                        int i39 = 6;
                                        if (z24) {
                                            if (i37 == 0) {
                                                if (i34 == 0 && i13 == 0) {
                                                    i30 = 8;
                                                    z22 = false;
                                                    z23 = true;
                                                    i31 = 8;
                                                } else {
                                                    i30 = 5;
                                                    z22 = true;
                                                    z23 = false;
                                                    i31 = 5;
                                                }
                                                if ((pyVar3 instanceof mr) || (pyVar4 instanceof mr)) {
                                                    i18 = 6;
                                                    i20 = i31;
                                                    z15 = false;
                                                    z14 = true;
                                                    z17 = z23;
                                                    z16 = z22;
                                                    i19 = 4;
                                                    if (z15 || j5 != el1Var7 || pyVar3 == pyVar5) {
                                                        z18 = z15;
                                                        z19 = z14;
                                                    } else {
                                                        z19 = false;
                                                        z18 = false;
                                                    }
                                                    if (z16) {
                                                        z20 = z14;
                                                        el1Var8 = el1Var7;
                                                        el1Var9 = j5;
                                                        el1Var10 = j4;
                                                        el1Var11 = j3;
                                                        z21 = z12;
                                                        i21 = i13;
                                                        i22 = i37;
                                                        i23 = 8;
                                                        el1Var12 = el1Var;
                                                        pyVar = pyVar3;
                                                        pyVar2 = pyVar4;
                                                    } else {
                                                        el1Var8 = el1Var7;
                                                        z20 = z14;
                                                        z21 = z12;
                                                        pyVar = pyVar3;
                                                        i22 = i37;
                                                        pyVar2 = pyVar4;
                                                        i21 = i13;
                                                        el1Var12 = el1Var;
                                                        i23 = 8;
                                                        el1Var9 = j5;
                                                        el1Var10 = j4;
                                                        el1Var11 = j3;
                                                        yy0Var.b(j3, j5, ayVar.c(), f, el1Var8, j4, ayVar2.c(), this.V == 8 ? 4 : i18);
                                                    }
                                                    if (this.V != i23) {
                                                        return;
                                                    }
                                                    el1Var13 = el1Var8;
                                                    el1 el1Var17 = el1Var9;
                                                    if (z18) {
                                                        int i40 = (!z2 || el1Var17 == el1Var13 || z24 || !((pyVar instanceof mr) || (pyVar2 instanceof mr))) ? i20 : 6;
                                                        el1Var15 = el1Var11;
                                                        yy0Var.f(el1Var15, el1Var17, ayVar.c(), i40);
                                                        el1Var14 = el1Var10;
                                                        yy0Var.g(el1Var14, el1Var13, -ayVar2.c(), i40);
                                                        i20 = i40;
                                                    } else {
                                                        el1Var14 = el1Var10;
                                                        el1Var15 = el1Var11;
                                                    }
                                                    if (!z2 || !z9 || (pyVar instanceof mr) || (pyVar2 instanceof mr)) {
                                                        i24 = i19;
                                                        i25 = i20;
                                                    } else {
                                                        i24 = 6;
                                                        i25 = 6;
                                                        z19 = z20;
                                                    }
                                                    if (z19) {
                                                        if (z17 && (!z8 || z3)) {
                                                            if (pyVar != pyVar5 && pyVar2 != pyVar5) {
                                                                i39 = i24;
                                                            }
                                                            if ((pyVar instanceof wt0) || (pyVar2 instanceof wt0)) {
                                                                i39 = 5;
                                                            }
                                                            if ((pyVar instanceof mr) || (pyVar2 instanceof mr)) {
                                                                i39 = 5;
                                                            }
                                                            i24 = Math.max(z8 ? 5 : i39, i24);
                                                        }
                                                        if (z2) {
                                                            i24 = Math.min(i25, i24);
                                                            if (z6 && !z8 && (pyVar == pyVar5 || pyVar2 == pyVar5)) {
                                                                i27 = 4;
                                                                yy0Var.e(el1Var15, el1Var17, ayVar.c(), i27);
                                                                yy0Var.e(el1Var14, el1Var13, -ayVar2.c(), i27);
                                                            }
                                                        }
                                                        i27 = i24;
                                                        yy0Var.e(el1Var15, el1Var17, ayVar.c(), i27);
                                                        yy0Var.e(el1Var14, el1Var13, -ayVar2.c(), i27);
                                                    }
                                                    if (z2) {
                                                        int c2 = el1Var12 == el1Var17 ? ayVar.c() : 0;
                                                        if (el1Var17 != el1Var12) {
                                                            i26 = 5;
                                                            yy0Var.f(el1Var15, el1Var12, c2, 5);
                                                            if (z2 && z24 && i4 == 0 && i21 == 0) {
                                                                if (z24 || i22 != 3) {
                                                                    yy0Var.f(el1Var14, el1Var15, 0, i26);
                                                                } else {
                                                                    yy0Var.f(el1Var14, el1Var15, 0, i23);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i26 = 5;
                                                    if (z2) {
                                                        if (z24) {
                                                        }
                                                        yy0Var.f(el1Var14, el1Var15, 0, i26);
                                                    }
                                                } else {
                                                    i18 = 6;
                                                    i20 = i31;
                                                    z14 = true;
                                                    z17 = z23;
                                                    z16 = z22;
                                                    i19 = i30;
                                                    z15 = false;
                                                    if (z15) {
                                                    }
                                                    z18 = z15;
                                                    z19 = z14;
                                                    if (z16) {
                                                    }
                                                    if (this.V != i23) {
                                                    }
                                                }
                                            } else {
                                                if (i37 == 1) {
                                                    i18 = 6;
                                                    z15 = true;
                                                    z14 = true;
                                                    i19 = 4;
                                                    z16 = true;
                                                    z17 = false;
                                                } else if (i37 != 3) {
                                                    z14 = true;
                                                    i18 = 6;
                                                    z15 = false;
                                                    i19 = 4;
                                                    z16 = false;
                                                } else if (this.s == -1) {
                                                    i18 = z8 ? z2 ? 5 : 4 : 8;
                                                    z15 = true;
                                                    z14 = true;
                                                    i19 = 5;
                                                    z16 = true;
                                                    z17 = true;
                                                } else if (z6) {
                                                    if (i7 != 2) {
                                                        z14 = true;
                                                        if (i7 != 1) {
                                                            i28 = 5;
                                                            i29 = 8;
                                                            i19 = i28;
                                                            i20 = i29;
                                                            z15 = z14;
                                                            z16 = z15;
                                                            z17 = z16;
                                                            i18 = 6;
                                                            if (z15) {
                                                            }
                                                            z18 = z15;
                                                            z19 = z14;
                                                            if (z16) {
                                                            }
                                                            if (this.V != i23) {
                                                            }
                                                        }
                                                    } else {
                                                        z14 = true;
                                                    }
                                                    i28 = 4;
                                                    i29 = 5;
                                                    i19 = i28;
                                                    i20 = i29;
                                                    z15 = z14;
                                                    z16 = z15;
                                                    z17 = z16;
                                                    i18 = 6;
                                                    if (z15) {
                                                    }
                                                    z18 = z15;
                                                    z19 = z14;
                                                    if (z16) {
                                                    }
                                                    if (this.V != i23) {
                                                    }
                                                } else {
                                                    z14 = true;
                                                    if (i34 > 0) {
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                        i18 = 6;
                                                        i19 = 5;
                                                    } else if (i34 != 0 || i13 != 0) {
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                        i18 = 6;
                                                        i19 = 4;
                                                    } else if (z8) {
                                                        i20 = (pyVar3 == pyVar5 || pyVar4 == pyVar5) ? 5 : 4;
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                        i18 = 6;
                                                        i19 = 4;
                                                        if (z15) {
                                                        }
                                                        z18 = z15;
                                                        z19 = z14;
                                                        if (z16) {
                                                        }
                                                        if (this.V != i23) {
                                                        }
                                                    } else {
                                                        z15 = true;
                                                        z16 = true;
                                                        z17 = true;
                                                        i18 = 6;
                                                        i19 = 8;
                                                    }
                                                    i20 = 5;
                                                    if (z15) {
                                                    }
                                                    z18 = z15;
                                                    z19 = z14;
                                                    if (z16) {
                                                    }
                                                    if (this.V != i23) {
                                                    }
                                                }
                                                i20 = 8;
                                                if (z15) {
                                                }
                                                z18 = z15;
                                                z19 = z14;
                                                if (z16) {
                                                }
                                                if (this.V != i23) {
                                                }
                                            }
                                            if (z2 && z21) {
                                                if (ayVar2.d != null) {
                                                    i32 = ayVar2.c();
                                                    el1Var16 = el1Var2;
                                                } else {
                                                    el1Var16 = el1Var2;
                                                    i32 = 0;
                                                }
                                                if (el1Var13 != el1Var16) {
                                                    yy0Var.f(el1Var16, el1Var14, i32, i26);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        z14 = true;
                                        z15 = true;
                                        z16 = true;
                                        i18 = 6;
                                        i19 = 4;
                                        z17 = false;
                                        i20 = 5;
                                        if (z15) {
                                        }
                                        z18 = z15;
                                        z19 = z14;
                                        if (z16) {
                                        }
                                        if (this.V != i23) {
                                        }
                                    }
                                } else {
                                    el1Var7 = j6;
                                    yy0Var.e(j4, el1Var7, -ayVar2.c(), 8);
                                    if (z2) {
                                        i17 = 5;
                                        yy0Var.f(j3, el1Var, 0, 5);
                                    } else {
                                        el1Var13 = el1Var7;
                                        el1Var14 = j4;
                                        z21 = z12;
                                    }
                                }
                                i26 = i17;
                                el1Var13 = el1Var7;
                                el1Var14 = j4;
                                z21 = z12;
                                if (z2) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            el1Var14 = j4;
                            z21 = z12;
                            el1Var13 = j6;
                            i26 = 5;
                            if (z2) {
                            }
                        }
                        if (i14 < i16 && z2 && z13) {
                            yy0Var.f(el1Var6, el1Var3, 0, i15);
                            ay ayVar4 = this.B;
                            char c3 = (z || ayVar4.d == null) ? c : (char) 0;
                            if (!z && (ayVar3 = ayVar4.d) != null) {
                                py pyVar6 = ayVar3.b;
                                if (pyVar6.L == 0.0f) {
                                    return;
                                }
                                int[] iArr = pyVar6.c0;
                                if (iArr[0] != 3 || iArr[c] != 3) {
                                    return;
                                }
                            } else if (c3 == 0) {
                                return;
                            }
                            yy0Var.f(el1Var4, el1Var5, 0, i15);
                            return;
                        }
                        return;
                    }
                    int i41 = ayVar.c;
                    if (i41 == 3 || i41 == 5) {
                        j = yy0Var.j(this.I.h(3));
                        j2 = yy0Var.j(this.I.h(5));
                    } else {
                        j = yy0Var.j(this.I.h(2));
                        j2 = yy0Var.j(this.I.h(4));
                    }
                    pq k = yy0Var.k();
                    i12 = i36;
                    k.d.c(j4, -1.0f);
                    k.d.c(j3, 1.0f);
                    k.d.c(j2, f2);
                    k.d.c(j, -f2);
                    yy0Var.c(k);
                    z12 = z4;
                }
            } else {
                int max = Math.max(i33, i10);
                if (i34 > 0) {
                    max = Math.min(i34, max);
                }
                yy0Var.e(j4, j3, max, 8);
                z12 = z4;
                i12 = i36;
            }
            i13 = i33;
            z24 = false;
            if (!z10) {
            }
            if (i14 < i16) {
                return;
            } else {
                return;
            }
        }
        if (z5) {
            yy0Var.e(j4, j3, 0, 3);
            if (i4 > 0) {
                yy0Var.f(j4, j3, i4, i11);
            }
            if (i5 < Integer.MAX_VALUE) {
                yy0Var.g(j4, j3, i5, i11);
            }
        } else {
            yy0Var.e(j4, j3, i10, i11);
        }
        z12 = z4;
        i12 = i36;
        i13 = i33;
        if (!z10) {
        }
        if (i14 < i16) {
        }
    }

    public final void e(int i, py pyVar, int i2, int i3) {
        boolean z;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2 || i2 == 4) {
                    e(2, pyVar, i2, 0);
                    e(4, pyVar, i2, 0);
                    h(7).a(pyVar.h(i2), 0);
                    return;
                } else {
                    if (i2 == 3 || i2 == 5) {
                        e(3, pyVar, i2, 0);
                        e(5, pyVar, i2, 0);
                        h(7).a(pyVar.h(i2), 0);
                        return;
                    }
                    return;
                }
            }
            ay h = h(2);
            ay h2 = h(4);
            ay h3 = h(3);
            ay h4 = h(5);
            boolean z2 = true;
            if ((h == null || !h.f()) && (h2 == null || !h2.f())) {
                e(2, pyVar, 2, 0);
                e(4, pyVar, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((h3 == null || !h3.f()) && (h4 == null || !h4.f())) {
                e(3, pyVar, 3, 0);
                e(5, pyVar, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                h(7).a(pyVar.h(7), 0);
                return;
            } else if (z) {
                h(8).a(pyVar.h(8), 0);
                return;
            } else {
                if (z2) {
                    h(9).a(pyVar.h(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i2 == 2 || i2 == 4)) {
            ay h5 = h(2);
            ay h6 = pyVar.h(i2);
            ay h7 = h(4);
            h5.a(h6, 0);
            h7.a(h6, 0);
            h(8).a(h6, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            ay h8 = pyVar.h(i2);
            h(3).a(h8, 0);
            h(5).a(h8, 0);
            h(9).a(h8, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            h(2).a(pyVar.h(2), 0);
            h(4).a(pyVar.h(4), 0);
            h(8).a(pyVar.h(i2), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            h(3).a(pyVar.h(3), 0);
            h(5).a(pyVar.h(5), 0);
            h(9).a(pyVar.h(i2), 0);
            return;
        }
        ay h9 = h(i);
        ay h10 = pyVar.h(i2);
        if (h9.g(h10)) {
            if (i == 6) {
                ay h11 = h(3);
                ay h12 = h(5);
                if (h11 != null) {
                    h11.h();
                }
                if (h12 != null) {
                    h12.h();
                }
                i3 = 0;
            } else if (i == 3 || i == 5) {
                ay h13 = h(6);
                if (h13 != null) {
                    h13.h();
                }
                ay h14 = h(7);
                if (h14.d != h10) {
                    h14.h();
                }
                ay d = h(i).d();
                ay h15 = h(9);
                if (h15.f()) {
                    d.h();
                    h15.h();
                }
            } else if (i == 2 || i == 4) {
                ay h16 = h(7);
                if (h16.d != h10) {
                    h16.h();
                }
                ay d2 = h(i).d();
                ay h17 = h(8);
                if (h17.f()) {
                    d2.h();
                    h17.h();
                }
            }
            h9.a(h10, i3);
        }
    }

    public final void f(ay ayVar, ay ayVar2, int i) {
        if (ayVar.b == this) {
            e(ayVar.c, ayVar2.b, ayVar2.c, i);
        }
    }

    public final void g(yy0 yy0Var) {
        yy0Var.j(this.x);
        yy0Var.j(this.y);
        yy0Var.j(this.z);
        yy0Var.j(this.A);
        if (this.P > 0) {
            yy0Var.j(this.B);
        }
    }

    public ay h(int i) {
        if (i == 0) {
            throw null;
        }
        switch (i - 1) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return null;
            case 1:
                return this.x;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return this.y;
            case 3:
                return this.z;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return this.A;
            case 5:
                return this.B;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return this.E;
            case 7:
                return this.C;
            case 8:
                return this.D;
            default:
                throw new AssertionError(dl1.z(i));
        }
    }

    public final int i(int i) {
        int[] iArr = this.c0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int j() {
        if (this.V == 8) {
            return 0;
        }
        return this.K;
    }

    public final py k(int i) {
        ay ayVar;
        ay ayVar2;
        if (i != 0) {
            if (i == 1 && (ayVar2 = (ayVar = this.A).d) != null && ayVar2.d == ayVar) {
                return ayVar2.b;
            }
            return null;
        }
        ay ayVar3 = this.z;
        ay ayVar4 = ayVar3.d;
        if (ayVar4 == null || ayVar4.d != ayVar3) {
            return null;
        }
        return ayVar4.b;
    }

    public final py l(int i) {
        ay ayVar;
        ay ayVar2;
        if (i != 0) {
            if (i == 1 && (ayVar2 = (ayVar = this.y).d) != null && ayVar2.d == ayVar) {
                return ayVar2.b;
            }
            return null;
        }
        ay ayVar3 = this.x;
        ay ayVar4 = ayVar3.d;
        if (ayVar4 == null || ayVar4.d != ayVar3) {
            return null;
        }
        return ayVar4.b;
    }

    public final int m() {
        if (this.V == 8) {
            return 0;
        }
        return this.J;
    }

    public final int n() {
        py pyVar = this.I;
        return (pyVar == null || !(pyVar instanceof qy)) ? this.N : ((qy) pyVar).j0 + this.N;
    }

    public final int o() {
        py pyVar = this.I;
        return (pyVar == null || !(pyVar instanceof qy)) ? this.O : ((qy) pyVar).k0 + this.O;
    }

    public final void p(int i, py pyVar, int i2, int i3, int i4) {
        h(i).b(pyVar.h(i2), i3, i4, true);
    }

    public final boolean q(int i) {
        ay ayVar;
        ay ayVar2;
        int i2 = i * 2;
        ay[] ayVarArr = this.F;
        ay ayVar3 = ayVarArr[i2];
        ay ayVar4 = ayVar3.d;
        return (ayVar4 == null || ayVar4.d == ayVar3 || (ayVar2 = (ayVar = ayVarArr[i2 + 1]).d) == null || ayVar2.d != ayVar) ? false : true;
    }

    public final boolean r() {
        ay ayVar = this.x;
        ay ayVar2 = ayVar.d;
        if (ayVar2 != null && ayVar2.d == ayVar) {
            return true;
        }
        ay ayVar3 = this.z;
        ay ayVar4 = ayVar3.d;
        return ayVar4 != null && ayVar4.d == ayVar3;
    }

    public final boolean s() {
        ay ayVar = this.y;
        ay ayVar2 = ayVar.d;
        if (ayVar2 != null && ayVar2.d == ayVar) {
            return true;
        }
        ay ayVar3 = this.A;
        ay ayVar4 = ayVar3.d;
        return ayVar4 != null && ayVar4.d == ayVar3;
    }

    public void t() {
        this.x.h();
        this.y.h();
        this.z.h();
        this.A.h();
        this.B.h();
        this.C.h();
        this.D.h();
        this.E.h();
        this.I = null;
        this.v = 0.0f;
        this.J = 0;
        this.K = 0;
        this.L = 0.0f;
        this.M = -1;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0.5f;
        this.T = 0.5f;
        int[] iArr = this.c0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.U = null;
        this.V = 0;
        this.X = 0;
        this.Y = 0;
        float[] fArr = this.Z;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.h = -1;
        this.i = -1;
        int[] iArr2 = this.u;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.j = 0;
        this.k = 0;
        this.o = 1.0f;
        this.r = 1.0f;
        this.n = Integer.MAX_VALUE;
        this.q = Integer.MAX_VALUE;
        this.m = 0;
        this.p = 0;
        this.s = -1;
        this.t = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.H;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(this.W != null ? dl1.k(new StringBuilder("id: "), this.W, " ") : "");
        sb.append("(");
        sb.append(this.N);
        sb.append(", ");
        sb.append(this.O);
        sb.append(") - (");
        sb.append(this.J);
        sb.append(" x ");
        sb.append(this.K);
        sb.append(")");
        return sb.toString();
    }

    public final void u() {
        py pyVar = this.I;
        if (pyVar != null && (pyVar instanceof qy)) {
            ((qy) pyVar).getClass();
        }
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ay) arrayList.get(i)).h();
        }
    }

    public void v(hm1 hm1Var) {
        this.x.i();
        this.y.i();
        this.z.i();
        this.A.i();
        this.B.i();
        this.E.i();
        this.C.i();
        this.D.i();
    }

    public final void w(int i) {
        this.K = i;
        int i2 = this.R;
        if (i < i2) {
            this.K = i2;
        }
    }

    public final void x(int i) {
        this.c0[0] = i;
    }

    public final void y(int i) {
        this.c0[1] = i;
    }

    public final void z(int i) {
        this.J = i;
        int i2 = this.Q;
        if (i < i2) {
            this.J = i2;
        }
    }
}
