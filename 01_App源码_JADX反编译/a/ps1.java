package a;

/* loaded from: classes.dex */
public final class ps1 extends ew1 {
    public z40 k;
    public bs l;

    @Override // a.x40
    public final void a(x40 x40Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (dl1.C(this.j) == 3) {
            py pyVar = this.b;
            l(pyVar.y, pyVar.A, 1);
            return;
        }
        va0 va0Var = this.e;
        if (va0Var.c && !va0Var.j && this.d == 3) {
            py pyVar2 = this.b;
            int i2 = pyVar2.k;
            if (i2 == 2) {
                py pyVar3 = pyVar2.I;
                if (pyVar3 != null) {
                    if (pyVar3.e.e.j) {
                        va0Var.d((int) ((r5.g * pyVar2.r) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                va0 va0Var2 = pyVar2.d.e;
                if (va0Var2.j) {
                    int i3 = pyVar2.M;
                    if (i3 == -1) {
                        f = va0Var2.g;
                        f2 = pyVar2.L;
                    } else if (i3 == 0) {
                        f3 = va0Var2.g * pyVar2.L;
                        i = (int) (f3 + 0.5f);
                        va0Var.d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        va0Var.d(i);
                    } else {
                        f = va0Var2.g;
                        f2 = pyVar2.L;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    va0Var.d(i);
                }
            }
        }
        z40 z40Var = this.h;
        if (z40Var.c) {
            z40 z40Var2 = this.i;
            if (z40Var2.c) {
                if (z40Var.j && z40Var2.j && va0Var.j) {
                    return;
                }
                if (!va0Var.j && this.d == 3) {
                    py pyVar4 = this.b;
                    if (pyVar4.j == 0 && !pyVar4.s()) {
                        z40 z40Var3 = (z40) z40Var.l.get(0);
                        z40 z40Var4 = (z40) z40Var2.l.get(0);
                        int i4 = z40Var3.g + z40Var.f;
                        int i5 = z40Var4.g + z40Var2.f;
                        z40Var.d(i4);
                        z40Var2.d(i5);
                        va0Var.d(i5 - i4);
                        return;
                    }
                }
                if (!va0Var.j && this.d == 3 && this.f140a == 1 && z40Var.l.size() > 0 && z40Var2.l.size() > 0) {
                    z40 z40Var5 = (z40) z40Var.l.get(0);
                    int i6 = (((z40) z40Var2.l.get(0)).g + z40Var2.f) - (z40Var5.g + z40Var.f);
                    int i7 = va0Var.m;
                    if (i6 < i7) {
                        va0Var.d(i6);
                    } else {
                        va0Var.d(i7);
                    }
                }
                if (va0Var.j && z40Var.l.size() > 0 && z40Var2.l.size() > 0) {
                    z40 z40Var6 = (z40) z40Var.l.get(0);
                    z40 z40Var7 = (z40) z40Var2.l.get(0);
                    int i8 = z40Var6.g;
                    int i9 = z40Var.f + i8;
                    int i10 = z40Var7.g;
                    int i11 = z40Var2.f + i10;
                    float f4 = this.b.T;
                    if (z40Var6 == z40Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    z40Var.d((int) ((((i10 - i8) - va0Var.g) * f4) + i8 + 0.5f));
                    z40Var2.d(z40Var.g + va0Var.g);
                }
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
            va0Var.d(pyVar5.j());
        }
        boolean z2 = va0Var.j;
        z40 z40Var = this.i;
        z40 z40Var2 = this.h;
        if (!z2) {
            py pyVar6 = this.b;
            this.d = pyVar6.c0[1];
            if (pyVar6.w) {
                this.l = new bs(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (pyVar4 = this.b.I) != null && pyVar4.c0[1] == 1) {
                    int j = (pyVar4.j() - this.b.y.c()) - this.b.A.c();
                    ps1 ps1Var = pyVar4.e;
                    ew1.b(z40Var2, ps1Var.h, this.b.y.c());
                    ew1.b(z40Var, ps1Var.i, -this.b.A.c());
                    va0Var.d(j);
                    return;
                }
                if (i == 1) {
                    va0Var.d(this.b.j());
                }
            }
        } else if (this.d == 4 && (pyVar2 = (pyVar = this.b).I) != null && pyVar2.c0[1] == 1) {
            ps1 ps1Var2 = pyVar2.e;
            ew1.b(z40Var2, ps1Var2.h, pyVar.y.c());
            ew1.b(z40Var, ps1Var2.i, -this.b.A.c());
            return;
        }
        boolean z3 = va0Var.j;
        z40 z40Var3 = this.k;
        if (z3) {
            py pyVar7 = this.b;
            if (pyVar7.f477a) {
                ay[] ayVarArr = pyVar7.F;
                ay ayVar = ayVarArr[2];
                ay ayVar2 = ayVar.d;
                if (ayVar2 != null && ayVarArr[3].d != null) {
                    if (pyVar7.s()) {
                        z40Var2.f = this.b.F[2].c();
                        z40Var.f = -this.b.F[3].c();
                    } else {
                        z40 h = ew1.h(this.b.F[2]);
                        if (h != null) {
                            ew1.b(z40Var2, h, this.b.F[2].c());
                        }
                        z40 h2 = ew1.h(this.b.F[3]);
                        if (h2 != null) {
                            ew1.b(z40Var, h2, -this.b.F[3].c());
                        }
                        z40Var2.b = true;
                        z40Var.b = true;
                    }
                    py pyVar8 = this.b;
                    if (pyVar8.w) {
                        ew1.b(z40Var3, z40Var2, pyVar8.P);
                        return;
                    }
                    return;
                }
                if (ayVar2 != null) {
                    z40 h3 = ew1.h(ayVar);
                    if (h3 != null) {
                        ew1.b(z40Var2, h3, this.b.F[2].c());
                        ew1.b(z40Var, z40Var2, va0Var.g);
                        py pyVar9 = this.b;
                        if (pyVar9.w) {
                            ew1.b(z40Var3, z40Var2, pyVar9.P);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ay ayVar3 = ayVarArr[3];
                if (ayVar3.d != null) {
                    z40 h4 = ew1.h(ayVar3);
                    if (h4 != null) {
                        ew1.b(z40Var, h4, -this.b.F[3].c());
                        ew1.b(z40Var2, z40Var, -va0Var.g);
                    }
                    py pyVar10 = this.b;
                    if (pyVar10.w) {
                        ew1.b(z40Var3, z40Var2, pyVar10.P);
                        return;
                    }
                    return;
                }
                ay ayVar4 = ayVarArr[4];
                if (ayVar4.d != null) {
                    z40 h5 = ew1.h(ayVar4);
                    if (h5 != null) {
                        ew1.b(z40Var3, h5, 0);
                        ew1.b(z40Var2, z40Var3, -this.b.P);
                        ew1.b(z40Var, z40Var2, va0Var.g);
                        return;
                    }
                    return;
                }
                if ((pyVar7 instanceof fu0) || pyVar7.I == null || pyVar7.h(7).d != null) {
                    return;
                }
                py pyVar11 = this.b;
                ew1.b(z40Var2, pyVar11.I.e.h, pyVar11.o());
                ew1.b(z40Var, z40Var2, va0Var.g);
                py pyVar12 = this.b;
                if (pyVar12.w) {
                    ew1.b(z40Var3, z40Var2, pyVar12.P);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            va0Var.b(this);
        } else {
            py pyVar13 = this.b;
            int i2 = pyVar13.k;
            if (i2 == 2) {
                py pyVar14 = pyVar13.I;
                if (pyVar14 != null) {
                    va0 va0Var2 = pyVar14.e.e;
                    va0Var.l.add(va0Var2);
                    va0Var2.k.add(va0Var);
                    va0Var.b = true;
                    va0Var.k.add(z40Var2);
                    va0Var.k.add(z40Var);
                }
            } else if (i2 == 3 && !pyVar13.s()) {
                py pyVar15 = this.b;
                if (pyVar15.j != 3) {
                    va0 va0Var3 = pyVar15.d.e;
                    va0Var.l.add(va0Var3);
                    va0Var3.k.add(va0Var);
                    va0Var.b = true;
                    va0Var.k.add(z40Var2);
                    va0Var.k.add(z40Var);
                }
            }
        }
        py pyVar16 = this.b;
        ay[] ayVarArr2 = pyVar16.F;
        ay ayVar5 = ayVarArr2[2];
        ay ayVar6 = ayVar5.d;
        if (ayVar6 != null && ayVarArr2[3].d != null) {
            if (pyVar16.s()) {
                z40Var2.f = this.b.F[2].c();
                z40Var.f = -this.b.F[3].c();
            } else {
                z40 h6 = ew1.h(this.b.F[2]);
                z40 h7 = ew1.h(this.b.F[3]);
                h6.b(this);
                h7.b(this);
                this.j = 4;
            }
            if (this.b.w) {
                c(z40Var3, z40Var2, 1, this.l);
            }
        } else if (ayVar6 != null) {
            z40 h8 = ew1.h(ayVar5);
            if (h8 != null) {
                ew1.b(z40Var2, h8, this.b.F[2].c());
                c(z40Var, z40Var2, 1, va0Var);
                if (this.b.w) {
                    c(z40Var3, z40Var2, 1, this.l);
                }
                if (this.d == 3) {
                    py pyVar17 = this.b;
                    if (pyVar17.L > 0.0f) {
                        ku0 ku0Var = pyVar17.d;
                        if (ku0Var.d == 3) {
                            ku0Var.e.k.add(va0Var);
                            va0Var.l.add(this.b.d.e);
                            va0Var.f758a = this;
                        }
                    }
                }
            }
        } else {
            ay ayVar7 = ayVarArr2[3];
            if (ayVar7.d != null) {
                z40 h9 = ew1.h(ayVar7);
                if (h9 != null) {
                    ew1.b(z40Var, h9, -this.b.F[3].c());
                    c(z40Var2, z40Var, -1, va0Var);
                    if (this.b.w) {
                        c(z40Var3, z40Var2, 1, this.l);
                    }
                }
            } else {
                ay ayVar8 = ayVarArr2[4];
                if (ayVar8.d != null) {
                    z40 h10 = ew1.h(ayVar8);
                    if (h10 != null) {
                        ew1.b(z40Var3, h10, 0);
                        c(z40Var2, z40Var3, -1, this.l);
                        c(z40Var, z40Var2, 1, va0Var);
                    }
                } else if (!(pyVar16 instanceof fu0) && (pyVar3 = pyVar16.I) != null) {
                    ew1.b(z40Var2, pyVar3.e.h, pyVar16.o());
                    c(z40Var, z40Var2, 1, va0Var);
                    if (this.b.w) {
                        c(z40Var3, z40Var2, 1, this.l);
                    }
                    if (this.d == 3) {
                        py pyVar18 = this.b;
                        if (pyVar18.L > 0.0f) {
                            ku0 ku0Var2 = pyVar18.d;
                            if (ku0Var2.d == 3) {
                                ku0Var2.e.k.add(va0Var);
                                va0Var.l.add(this.b.d.e);
                                va0Var.f758a = this;
                            }
                        }
                    }
                }
            }
        }
        if (va0Var.l.size() == 0) {
            va0Var.c = true;
        }
    }

    @Override // a.ew1
    public final void e() {
        z40 z40Var = this.h;
        if (z40Var.j) {
            this.b.O = z40Var.g;
        }
    }

    @Override // a.ew1
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // a.ew1
    public final boolean k() {
        return this.d != 3 || this.b.k == 0;
    }

    public final void m() {
        this.g = false;
        z40 z40Var = this.h;
        z40Var.c();
        z40Var.j = false;
        z40 z40Var2 = this.i;
        z40Var2.c();
        z40Var2.j = false;
        z40 z40Var3 = this.k;
        z40Var3.c();
        z40Var3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.W;
    }
}
