package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ku0 extends ew1 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0244, code lost:
    
        if (r3 != 1) goto L128;
     */
    @Override // a.x40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(x40 x40Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (dl1.C(this.j) == 3) {
            py pyVar = this.b;
            l(pyVar.x, pyVar.z, 0);
            return;
        }
        va0 va0Var = this.e;
        boolean z = va0Var.j;
        z40 z40Var = this.h;
        z40 z40Var2 = this.i;
        if (!z && this.d == 3) {
            py pyVar2 = this.b;
            int i2 = pyVar2.j;
            if (i2 == 2) {
                py pyVar3 = pyVar2.I;
                if (pyVar3 != null) {
                    if (pyVar3.d.e.j) {
                        va0Var.d((int) ((r3.g * pyVar2.o) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                int i3 = pyVar2.k;
                if (i3 == 0 || i3 == 3) {
                    ps1 ps1Var = pyVar2.e;
                    z40 z40Var3 = ps1Var.h;
                    z40 z40Var4 = ps1Var.i;
                    boolean z2 = pyVar2.x.d != null;
                    boolean z3 = pyVar2.y.d != null;
                    boolean z4 = pyVar2.z.d != null;
                    boolean z5 = pyVar2.A.d != null;
                    int i4 = pyVar2.M;
                    if (z2 && z3 && z4 && z5) {
                        float f4 = pyVar2.L;
                        boolean z6 = z40Var3.j;
                        int[] iArr = k;
                        if (z6 && z40Var4.j) {
                            if (z40Var.c && z40Var2.c) {
                                m(iArr, ((z40) z40Var.l.get(0)).g + z40Var.f, ((z40) z40Var2.l.get(0)).g - z40Var2.f, z40Var3.g + z40Var3.f, z40Var4.g - z40Var4.f, f4, i4);
                                va0Var.d(iArr[0]);
                                this.b.e.e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z7 = z40Var.j;
                        ArrayList arrayList = z40Var3.l;
                        if (z7 && z40Var2.j) {
                            if (!z40Var3.c || !z40Var4.c) {
                                return;
                            }
                            m(iArr, z40Var.g + z40Var.f, z40Var2.g - z40Var2.f, ((z40) arrayList.get(0)).g + z40Var3.f, ((z40) z40Var4.l.get(0)).g - z40Var4.f, f4, i4);
                            va0Var.d(iArr[0]);
                            this.b.e.e.d(iArr[1]);
                        }
                        if (!z40Var.c || !z40Var2.c || !z40Var3.c || !z40Var4.c) {
                            return;
                        }
                        m(iArr, ((z40) z40Var.l.get(0)).g + z40Var.f, ((z40) z40Var2.l.get(0)).g - z40Var2.f, ((z40) arrayList.get(0)).g + z40Var3.f, ((z40) z40Var4.l.get(0)).g - z40Var4.f, f4, i4);
                        va0Var.d(iArr[0]);
                        this.b.e.e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!z40Var.c || !z40Var2.c) {
                            return;
                        }
                        float f5 = pyVar2.L;
                        int i5 = ((z40) z40Var.l.get(0)).g + z40Var.f;
                        int i6 = ((z40) z40Var2.l.get(0)).g - z40Var2.f;
                        if (i4 == -1 || i4 == 0) {
                            int g = g(i6 - i5, 0);
                            int i7 = (int) ((g * f5) + 0.5f);
                            int g2 = g(i7, 1);
                            if (i7 != g2) {
                                g = (int) ((g2 / f5) + 0.5f);
                            }
                            va0Var.d(g);
                            this.b.e.e.d(g2);
                        } else if (i4 == 1) {
                            int g3 = g(i6 - i5, 0);
                            int i8 = (int) ((g3 / f5) + 0.5f);
                            int g4 = g(i8, 1);
                            if (i8 != g4) {
                                g3 = (int) ((g4 * f5) + 0.5f);
                            }
                            va0Var.d(g3);
                            this.b.e.e.d(g4);
                        }
                    } else if (z3 && z5) {
                        if (!z40Var3.c || !z40Var4.c) {
                            return;
                        }
                        float f6 = pyVar2.L;
                        int i9 = ((z40) z40Var3.l.get(0)).g + z40Var3.f;
                        int i10 = ((z40) z40Var4.l.get(0)).g - z40Var4.f;
                        if (i4 != -1) {
                            if (i4 == 0) {
                                int g5 = g(i10 - i9, 1);
                                int i11 = (int) ((g5 * f6) + 0.5f);
                                int g6 = g(i11, 0);
                                if (i11 != g6) {
                                    g5 = (int) ((g6 / f6) + 0.5f);
                                }
                                va0Var.d(g6);
                                this.b.e.e.d(g5);
                            }
                        }
                        int g7 = g(i10 - i9, 1);
                        int i12 = (int) ((g7 / f6) + 0.5f);
                        int g8 = g(i12, 0);
                        if (i12 != g8) {
                            g7 = (int) ((g8 * f6) + 0.5f);
                        }
                        va0Var.d(g8);
                        this.b.e.e.d(g7);
                    }
                } else {
                    int i13 = pyVar2.M;
                    if (i13 == -1) {
                        f = pyVar2.e.e.g;
                        f2 = pyVar2.L;
                    } else if (i13 == 0) {
                        f3 = pyVar2.e.e.g / pyVar2.L;
                        i = (int) (f3 + 0.5f);
                        va0Var.d(i);
                    } else if (i13 != 1) {
                        i = 0;
                        va0Var.d(i);
                    } else {
                        f = pyVar2.e.e.g;
                        f2 = pyVar2.L;
                    }
                    f3 = f * f2;
                    i = (int) (f3 + 0.5f);
                    va0Var.d(i);
                }
            }
        }
        if (z40Var.c && z40Var2.c) {
            if (z40Var.j && z40Var2.j && va0Var.j) {
                return;
            }
            if (!va0Var.j && this.d == 3) {
                py pyVar4 = this.b;
                if (pyVar4.j == 0 && !pyVar4.r()) {
                    z40 z40Var5 = (z40) z40Var.l.get(0);
                    z40 z40Var6 = (z40) z40Var2.l.get(0);
                    int i14 = z40Var5.g + z40Var.f;
                    int i15 = z40Var6.g + z40Var2.f;
                    z40Var.d(i14);
                    z40Var2.d(i15);
                    va0Var.d(i15 - i14);
                    return;
                }
            }
            if (!va0Var.j && this.d == 3 && this.f140a == 1 && z40Var.l.size() > 0 && z40Var2.l.size() > 0) {
                int min = Math.min((((z40) z40Var2.l.get(0)).g + z40Var2.f) - (((z40) z40Var.l.get(0)).g + z40Var.f), va0Var.m);
                py pyVar5 = this.b;
                int i16 = pyVar5.n;
                int max = Math.max(pyVar5.m, min);
                if (i16 > 0) {
                    max = Math.min(i16, max);
                }
                va0Var.d(max);
            }
            if (va0Var.j) {
                z40 z40Var7 = (z40) z40Var.l.get(0);
                z40 z40Var8 = (z40) z40Var2.l.get(0);
                int i17 = z40Var7.g;
                int i18 = z40Var.f + i17;
                int i19 = z40Var8.g;
                int i20 = z40Var2.f + i19;
                float f7 = this.b.S;
                if (z40Var7 == z40Var8) {
                    f7 = 0.5f;
                } else {
                    i17 = i18;
                    i19 = i20;
                }
                z40Var.d((int) ((((i19 - i17) - va0Var.g) * f7) + i17 + 0.5f));
                z40Var2.d(z40Var.g + va0Var.g);
            }
        }
    }

    @Override // a.ew1
    public final void d() {
        py pyVar;
        py pyVar2;
        py pyVar3;
        py pyVar4;
        py pyVar5 = this.b;
        boolean z = pyVar5.f477a;
        va0 va0Var = this.e;
        if (z) {
            va0Var.d(pyVar5.m());
        }
        boolean z2 = va0Var.j;
        z40 z40Var = this.i;
        z40 z40Var2 = this.h;
        if (!z2) {
            py pyVar6 = this.b;
            int i = pyVar6.c0[0];
            this.d = i;
            if (i != 3) {
                if (i == 4 && (((pyVar4 = pyVar6.I) != null && pyVar4.c0[0] == 1) || pyVar4.c0[0] == 4)) {
                    int m = (pyVar4.m() - this.b.x.c()) - this.b.z.c();
                    ku0 ku0Var = pyVar4.d;
                    ew1.b(z40Var2, ku0Var.h, this.b.x.c());
                    ew1.b(z40Var, ku0Var.i, -this.b.z.c());
                    va0Var.d(m);
                    return;
                }
                if (i == 1) {
                    va0Var.d(pyVar6.m());
                }
            }
        } else if (this.d == 4 && (((pyVar2 = (pyVar = this.b).I) != null && pyVar2.c0[0] == 1) || pyVar2.c0[0] == 4)) {
            ew1.b(z40Var2, pyVar2.d.h, pyVar.x.c());
            ew1.b(z40Var, pyVar2.d.i, -this.b.z.c());
            return;
        }
        if (va0Var.j) {
            py pyVar7 = this.b;
            if (pyVar7.f477a) {
                ay[] ayVarArr = pyVar7.F;
                ay ayVar = ayVarArr[0];
                ay ayVar2 = ayVar.d;
                if (ayVar2 != null && ayVarArr[1].d != null) {
                    if (pyVar7.r()) {
                        z40Var2.f = this.b.F[0].c();
                        z40Var.f = -this.b.F[1].c();
                        return;
                    }
                    z40 h = ew1.h(this.b.F[0]);
                    if (h != null) {
                        ew1.b(z40Var2, h, this.b.F[0].c());
                    }
                    z40 h2 = ew1.h(this.b.F[1]);
                    if (h2 != null) {
                        ew1.b(z40Var, h2, -this.b.F[1].c());
                    }
                    z40Var2.b = true;
                    z40Var.b = true;
                    return;
                }
                if (ayVar2 != null) {
                    z40 h3 = ew1.h(ayVar);
                    if (h3 != null) {
                        ew1.b(z40Var2, h3, this.b.F[0].c());
                        ew1.b(z40Var, z40Var2, va0Var.g);
                        return;
                    }
                    return;
                }
                ay ayVar3 = ayVarArr[1];
                if (ayVar3.d != null) {
                    z40 h4 = ew1.h(ayVar3);
                    if (h4 != null) {
                        ew1.b(z40Var, h4, -this.b.F[1].c());
                        ew1.b(z40Var2, z40Var, -va0Var.g);
                        return;
                    }
                    return;
                }
                if ((pyVar7 instanceof fu0) || pyVar7.I == null || pyVar7.h(7).d != null) {
                    return;
                }
                py pyVar8 = this.b;
                ew1.b(z40Var2, pyVar8.I.d.h, pyVar8.n());
                ew1.b(z40Var, z40Var2, va0Var.g);
                return;
            }
        }
        if (this.d == 3) {
            py pyVar9 = this.b;
            int i2 = pyVar9.j;
            if (i2 == 2) {
                py pyVar10 = pyVar9.I;
                if (pyVar10 != null) {
                    va0 va0Var2 = pyVar10.e.e;
                    va0Var.l.add(va0Var2);
                    va0Var2.k.add(va0Var);
                    va0Var.b = true;
                    va0Var.k.add(z40Var2);
                    va0Var.k.add(z40Var);
                }
            } else if (i2 == 3) {
                if (pyVar9.k == 3) {
                    z40Var2.f758a = this;
                    z40Var.f758a = this;
                    ps1 ps1Var = pyVar9.e;
                    ps1Var.h.f758a = this;
                    ps1Var.i.f758a = this;
                    va0Var.f758a = this;
                    if (pyVar9.s()) {
                        va0Var.l.add(this.b.e.e);
                        this.b.e.e.k.add(va0Var);
                        ps1 ps1Var2 = this.b.e;
                        ps1Var2.e.f758a = this;
                        va0Var.l.add(ps1Var2.h);
                        va0Var.l.add(this.b.e.i);
                        this.b.e.h.k.add(va0Var);
                        this.b.e.i.k.add(va0Var);
                    } else if (this.b.r()) {
                        this.b.e.e.l.add(va0Var);
                        va0Var.k.add(this.b.e.e);
                    } else {
                        this.b.e.e.l.add(va0Var);
                    }
                } else {
                    va0 va0Var3 = pyVar9.e.e;
                    va0Var.l.add(va0Var3);
                    va0Var3.k.add(va0Var);
                    this.b.e.h.k.add(va0Var);
                    this.b.e.i.k.add(va0Var);
                    va0Var.b = true;
                    va0Var.k.add(z40Var2);
                    va0Var.k.add(z40Var);
                    z40Var2.l.add(va0Var);
                    z40Var.l.add(va0Var);
                }
            }
        }
        py pyVar11 = this.b;
        ay[] ayVarArr2 = pyVar11.F;
        ay ayVar4 = ayVarArr2[0];
        ay ayVar5 = ayVar4.d;
        if (ayVar5 != null && ayVarArr2[1].d != null) {
            if (pyVar11.r()) {
                z40Var2.f = this.b.F[0].c();
                z40Var.f = -this.b.F[1].c();
                return;
            }
            z40 h5 = ew1.h(this.b.F[0]);
            z40 h6 = ew1.h(this.b.F[1]);
            h5.b(this);
            h6.b(this);
            this.j = 4;
            return;
        }
        if (ayVar5 != null) {
            z40 h7 = ew1.h(ayVar4);
            if (h7 != null) {
                ew1.b(z40Var2, h7, this.b.F[0].c());
                c(z40Var, z40Var2, 1, va0Var);
                return;
            }
            return;
        }
        ay ayVar6 = ayVarArr2[1];
        if (ayVar6.d != null) {
            z40 h8 = ew1.h(ayVar6);
            if (h8 != null) {
                ew1.b(z40Var, h8, -this.b.F[1].c());
                c(z40Var2, z40Var, -1, va0Var);
                return;
            }
            return;
        }
        if ((pyVar11 instanceof fu0) || (pyVar3 = pyVar11.I) == null) {
            return;
        }
        ew1.b(z40Var2, pyVar3.d.h, pyVar11.n());
        c(z40Var, z40Var2, 1, va0Var);
    }

    @Override // a.ew1
    public final void e() {
        z40 z40Var = this.h;
        if (z40Var.j) {
            this.b.N = z40Var.g;
        }
    }

    @Override // a.ew1
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // a.ew1
    public final boolean k() {
        return this.d != 3 || this.b.j == 0;
    }

    public final void n() {
        this.g = false;
        z40 z40Var = this.h;
        z40Var.c();
        z40Var.j = false;
        z40 z40Var2 = this.i;
        z40Var2.c();
        z40Var2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.W;
    }
}
