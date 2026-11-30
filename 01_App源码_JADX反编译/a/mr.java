package a;

/* loaded from: classes.dex */
public final class mr extends hu0 {
    public int f0;
    public boolean g0;
    public int h0;

    @Override // a.py
    public final void b(yy0 yy0Var) {
        boolean z;
        int i;
        int i2;
        ay[] ayVarArr = this.F;
        ay ayVar = this.x;
        ayVarArr[0] = ayVar;
        ay ayVar2 = this.y;
        int i3 = 2;
        ayVarArr[2] = ayVar2;
        ay ayVar3 = this.z;
        ayVarArr[1] = ayVar3;
        ay ayVar4 = this.A;
        ayVarArr[3] = ayVar4;
        for (ay ayVar5 : ayVarArr) {
            ayVar5.g = yy0Var.j(ayVar5);
        }
        int i4 = this.f0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        ay ayVar6 = ayVarArr[i4];
        for (int i5 = 0; i5 < this.e0; i5++) {
            py pyVar = this.d0[i5];
            if ((this.g0 || pyVar.c()) && ((((i2 = this.f0) == 0 || i2 == 1) && pyVar.c0[0] == 3 && pyVar.x.d != null && pyVar.z.d != null) || ((i2 == 2 || i2 == 3) && pyVar.c0[1] == 3 && pyVar.y.d != null && pyVar.A.d != null))) {
                z = true;
                break;
            }
        }
        z = false;
        boolean z2 = ayVar.e() || ayVar3.e();
        boolean z3 = ayVar2.e() || ayVar4.e();
        int i6 = (z || !(((i = this.f0) == 0 && z2) || ((i == 2 && z3) || ((i == 1 && z2) || (i == 3 && z3))))) ? 4 : 5;
        int i7 = 0;
        while (i7 < this.e0) {
            py pyVar2 = this.d0[i7];
            if (this.g0 || pyVar2.c()) {
                el1 j = yy0Var.j(pyVar2.F[this.f0]);
                int i8 = this.f0;
                ay ayVar7 = pyVar2.F[i8];
                ayVar7.g = j;
                ay ayVar8 = ayVar7.d;
                int i9 = (ayVar8 == null || ayVar8.b != this) ? 0 : ayVar7.e;
                if (i8 == 0 || i8 == i3) {
                    el1 el1Var = ayVar6.g;
                    int i10 = this.h0 - i9;
                    pq k = yy0Var.k();
                    el1 l = yy0Var.l();
                    l.d = 0;
                    k.c(el1Var, j, l, i10);
                    yy0Var.c(k);
                } else {
                    el1 el1Var2 = ayVar6.g;
                    int i11 = this.h0 + i9;
                    pq k2 = yy0Var.k();
                    el1 l2 = yy0Var.l();
                    l2.d = 0;
                    k2.b(el1Var2, j, l2, i11);
                    yy0Var.c(k2);
                }
                yy0Var.e(ayVar6.g, j, this.h0 + i9, i6);
            }
            i7++;
            i3 = 2;
        }
        int i12 = this.f0;
        if (i12 == 0) {
            yy0Var.e(ayVar3.g, ayVar.g, 0, 8);
            yy0Var.e(ayVar.g, this.I.z.g, 0, 4);
            yy0Var.e(ayVar.g, this.I.x.g, 0, 0);
            return;
        }
        if (i12 == 1) {
            yy0Var.e(ayVar.g, ayVar3.g, 0, 8);
            yy0Var.e(ayVar.g, this.I.x.g, 0, 4);
            yy0Var.e(ayVar.g, this.I.z.g, 0, 0);
        } else if (i12 == 2) {
            yy0Var.e(ayVar4.g, ayVar2.g, 0, 8);
            yy0Var.e(ayVar2.g, this.I.A.g, 0, 4);
            yy0Var.e(ayVar2.g, this.I.y.g, 0, 0);
        } else if (i12 == 3) {
            yy0Var.e(ayVar2.g, ayVar4.g, 0, 8);
            yy0Var.e(ayVar2.g, this.I.y.g, 0, 4);
            yy0Var.e(ayVar2.g, this.I.A.g, 0, 0);
        }
    }

    @Override // a.py
    public final boolean c() {
        return true;
    }

    @Override // a.py
    public final String toString() {
        String k = dl1.k(new StringBuilder("[Barrier] "), this.W, " {");
        for (int i = 0; i < this.e0; i++) {
            py pyVar = this.d0[i];
            if (i > 0) {
                k = wk1.e(k, ", ");
            }
            k = k + pyVar.W;
        }
        return wk1.e(k, "}");
    }
}
