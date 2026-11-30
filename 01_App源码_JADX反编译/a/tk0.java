package a;

/* loaded from: classes.dex */
public final class tk0 {

    /* renamed from: a, reason: collision with root package name */
    public int f587a;
    public ay d;
    public ay e;
    public ay f;
    public ay g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ uk0 r;
    public py b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public tk0(uk0 uk0Var, int i, ay ayVar, ay ayVar2, ay ayVar3, ay ayVar4, int i2) {
        this.r = uk0Var;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.q = 0;
        this.f587a = i;
        this.d = ayVar;
        this.e = ayVar2;
        this.f = ayVar3;
        this.g = ayVar4;
        this.h = uk0Var.j0;
        this.i = uk0Var.f0;
        this.j = uk0Var.k0;
        this.k = uk0Var.g0;
        this.q = i2;
    }

    public final void a(py pyVar) {
        int i = this.f587a;
        uk0 uk0Var = this.r;
        if (i == 0) {
            int D = uk0Var.D(pyVar, this.q);
            if (pyVar.c0[0] == 3) {
                this.p++;
                D = 0;
            }
            this.l = D + (pyVar.V != 8 ? uk0Var.C0 : 0) + this.l;
            int C = uk0Var.C(pyVar, this.q);
            if (this.b == null || this.c < C) {
                this.b = pyVar;
                this.c = C;
                this.m = C;
            }
        } else {
            int D2 = uk0Var.D(pyVar, this.q);
            int C2 = uk0Var.C(pyVar, this.q);
            if (pyVar.c0[1] == 3) {
                this.p++;
                C2 = 0;
            }
            this.m = C2 + (pyVar.V != 8 ? uk0Var.D0 : 0) + this.m;
            if (this.b == null || this.c < D2) {
                this.b = pyVar;
                this.c = D2;
                this.l = D2;
            }
        }
        this.o++;
    }

    public final void b(int i, boolean z, boolean z2) {
        uk0 uk0Var;
        int i2;
        int i3;
        py pyVar;
        char c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = this.o;
        int i10 = 0;
        while (true) {
            uk0Var = this.r;
            if (i10 >= i9 || (i8 = this.n + i10) >= uk0Var.O0) {
                break;
            }
            py pyVar2 = uk0Var.N0[i8];
            if (pyVar2 != null) {
                pyVar2.u();
            }
            i10++;
        }
        if (i9 == 0 || this.b == null) {
            return;
        }
        boolean z3 = z2 && i == 0;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = this.n + (z ? (i9 - 1) - i13 : i13);
            if (i14 >= uk0Var.O0) {
                break;
            }
            if (uk0Var.N0[i14].V == 0) {
                if (i11 == -1) {
                    i11 = i13;
                }
                i12 = i13;
            }
        }
        if (this.f587a != 0) {
            py pyVar3 = this.b;
            pyVar3.X = uk0Var.q0;
            int i15 = this.h;
            if (i > 0) {
                i15 += uk0Var.C0;
            }
            ay ayVar = pyVar3.x;
            ay ayVar2 = pyVar3.z;
            if (z) {
                ayVar2.a(this.f, i15);
                if (z2) {
                    ayVar.a(this.d, this.j);
                }
                if (i > 0) {
                    this.f.b.x.a(ayVar2, 0);
                }
            } else {
                ayVar.a(this.d, i15);
                if (z2) {
                    ayVar2.a(this.f, this.j);
                }
                if (i > 0) {
                    this.d.b.z.a(ayVar, 0);
                }
            }
            int i16 = 0;
            py pyVar4 = null;
            while (i16 < i9) {
                int i17 = this.n + i16;
                if (i17 >= uk0Var.O0) {
                    return;
                }
                py pyVar5 = uk0Var.N0[i17];
                if (i16 == 0) {
                    pyVar5.f(pyVar5.y, this.e, this.i);
                    int i18 = uk0Var.r0;
                    float f = uk0Var.x0;
                    if (this.n == 0) {
                        i3 = uk0Var.t0;
                        i2 = -1;
                        if (i3 != -1) {
                            f = uk0Var.z0;
                            i18 = i3;
                            pyVar5.Y = i18;
                            pyVar5.T = f;
                        }
                    } else {
                        i2 = -1;
                    }
                    if (z2 && (i3 = uk0Var.v0) != i2) {
                        f = uk0Var.B0;
                        i18 = i3;
                    }
                    pyVar5.Y = i18;
                    pyVar5.T = f;
                }
                if (i16 == i9 - 1) {
                    pyVar5.f(pyVar5.A, this.g, this.k);
                }
                if (pyVar4 != null) {
                    ay ayVar3 = pyVar5.y;
                    int i19 = uk0Var.D0;
                    ay ayVar4 = pyVar4.A;
                    ayVar3.a(ayVar4, i19);
                    ay ayVar5 = pyVar5.y;
                    if (i16 == i11) {
                        int i20 = this.i;
                        if (ayVar5.f()) {
                            ayVar5.f = i20;
                        }
                    }
                    ayVar4.a(ayVar5, 0);
                    if (i16 == i12 + 1) {
                        int i21 = this.k;
                        if (ayVar4.f()) {
                            ayVar4.f = i21;
                        }
                    }
                }
                if (pyVar5 != pyVar3) {
                    if (z) {
                        int i22 = uk0Var.E0;
                        if (i22 == 0) {
                            pyVar5.z.a(ayVar2, 0);
                        } else if (i22 == 1) {
                            pyVar5.x.a(ayVar, 0);
                        } else if (i22 == 2) {
                            pyVar5.x.a(ayVar, 0);
                            pyVar5.z.a(ayVar2, 0);
                        }
                    } else {
                        int i23 = uk0Var.E0;
                        if (i23 == 0) {
                            pyVar5.x.a(ayVar, 0);
                        } else if (i23 == 1) {
                            pyVar5.z.a(ayVar2, 0);
                        } else if (i23 == 2) {
                            if (z3) {
                                pyVar5.x.a(this.d, this.h);
                                pyVar5.z.a(this.f, this.j);
                            } else {
                                pyVar5.x.a(ayVar, 0);
                                pyVar5.z.a(ayVar2, 0);
                            }
                        }
                        i16++;
                        pyVar4 = pyVar5;
                    }
                }
                i16++;
                pyVar4 = pyVar5;
            }
            return;
        }
        py pyVar6 = this.b;
        pyVar6.Y = uk0Var.r0;
        int i24 = this.i;
        if (i > 0) {
            i24 += uk0Var.D0;
        }
        ay ayVar6 = this.e;
        ay ayVar7 = pyVar6.y;
        ayVar7.a(ayVar6, i24);
        ay ayVar8 = pyVar6.A;
        if (z2) {
            ayVar8.a(this.g, this.k);
        }
        if (i > 0) {
            this.e.b.A.a(ayVar7, 0);
        }
        if (uk0Var.F0 == 3 && !pyVar6.w) {
            for (int i25 = 0; i25 < i9; i25++) {
                int i26 = this.n + (z ? (i9 - 1) - i25 : i25);
                if (i26 >= uk0Var.O0) {
                    break;
                }
                pyVar = uk0Var.N0[i26];
                if (pyVar.w) {
                    break;
                }
            }
        }
        pyVar = pyVar6;
        int i27 = 0;
        py pyVar7 = null;
        while (i27 < i9) {
            int i28 = z ? (i9 - 1) - i27 : i27;
            int i29 = this.n + i28;
            if (i29 >= uk0Var.O0) {
                return;
            }
            py pyVar8 = uk0Var.N0[i29];
            if (i27 == 0) {
                pyVar8.f(pyVar8.x, this.d, this.h);
            }
            if (i28 == 0) {
                int i30 = uk0Var.q0;
                float f2 = uk0Var.w0;
                if (this.n == 0) {
                    i7 = uk0Var.s0;
                    i4 = i30;
                    i5 = -1;
                    if (i7 != -1) {
                        f2 = uk0Var.y0;
                        i6 = i7;
                        pyVar8.X = i6;
                        pyVar8.S = f2;
                    }
                } else {
                    i4 = i30;
                    i5 = -1;
                }
                if (!z2 || (i7 = uk0Var.u0) == i5) {
                    i6 = i4;
                    pyVar8.X = i6;
                    pyVar8.S = f2;
                } else {
                    f2 = uk0Var.A0;
                    i6 = i7;
                    pyVar8.X = i6;
                    pyVar8.S = f2;
                }
            }
            if (i27 == i9 - 1) {
                pyVar8.f(pyVar8.z, this.f, this.j);
            }
            if (pyVar7 != null) {
                ay ayVar9 = pyVar8.x;
                int i31 = uk0Var.C0;
                ay ayVar10 = pyVar7.z;
                ayVar9.a(ayVar10, i31);
                ay ayVar11 = pyVar8.x;
                if (i27 == i11) {
                    int i32 = this.h;
                    if (ayVar11.f()) {
                        ayVar11.f = i32;
                    }
                }
                ayVar10.a(ayVar11, 0);
                if (i27 == i12 + 1) {
                    int i33 = this.j;
                    if (ayVar10.f()) {
                        ayVar10.f = i33;
                    }
                }
            }
            if (pyVar8 != pyVar6) {
                int i34 = uk0Var.F0;
                c = 3;
                if (i34 == 3 && pyVar.w && pyVar8 != pyVar && pyVar8.w) {
                    pyVar8.B.a(pyVar.B, 0);
                } else if (i34 == 0) {
                    pyVar8.y.a(ayVar7, 0);
                } else if (i34 == 1) {
                    pyVar8.A.a(ayVar8, 0);
                } else if (z3) {
                    pyVar8.y.a(this.e, this.i);
                    pyVar8.A.a(this.g, this.k);
                } else {
                    pyVar8.y.a(ayVar7, 0);
                    pyVar8.A.a(ayVar8, 0);
                }
            } else {
                c = 3;
            }
            i27++;
            pyVar7 = pyVar8;
        }
    }

    public final int c() {
        return this.f587a == 1 ? this.m - this.r.D0 : this.m;
    }

    public final int d() {
        return this.f587a == 0 ? this.l - this.r.C0 : this.l;
    }

    public final void e(int i) {
        uk0 uk0Var;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            uk0Var = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= uk0Var.O0) {
                break;
            }
            py pyVar = uk0Var.N0[i2];
            if (this.f587a == 0) {
                if (pyVar != null) {
                    int[] iArr = pyVar.c0;
                    if (iArr[0] == 3 && pyVar.j == 0) {
                        uk0Var.E(pyVar, 1, i5, iArr[1], pyVar.j());
                    }
                }
            } else if (pyVar != null) {
                int[] iArr2 = pyVar.c0;
                if (iArr2[1] == 3 && pyVar.k == 0) {
                    uk0Var.E(pyVar, iArr2[0], pyVar.m(), 1, i5);
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i7 = this.o;
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = this.n + i8;
            if (i9 >= uk0Var.O0) {
                return;
            }
            py pyVar2 = uk0Var.N0[i9];
            if (this.f587a == 0) {
                int m = pyVar2.m();
                int i10 = uk0Var.C0;
                if (pyVar2.V == 8) {
                    i10 = 0;
                }
                this.l = m + i10 + this.l;
                int C = uk0Var.C(pyVar2, this.q);
                if (this.b == null || this.c < C) {
                    this.b = pyVar2;
                    this.c = C;
                    this.m = C;
                }
            } else {
                int D = uk0Var.D(pyVar2, this.q);
                int C2 = uk0Var.C(pyVar2, this.q);
                int i11 = uk0Var.D0;
                if (pyVar2.V == 8) {
                    i11 = 0;
                }
                this.m = C2 + i11 + this.m;
                if (this.b == null || this.c < D) {
                    this.b = pyVar2;
                    this.c = D;
                    this.l = D;
                }
            }
        }
    }

    public final void f(int i, ay ayVar, ay ayVar2, ay ayVar3, ay ayVar4, int i2, int i3, int i4, int i5, int i6) {
        this.f587a = i;
        this.d = ayVar;
        this.e = ayVar2;
        this.f = ayVar3;
        this.g = ayVar4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
