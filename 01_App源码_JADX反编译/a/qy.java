package a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class qy extends py {
    public ArrayList d0 = new ArrayList();
    public final ql e0 = new ql(this);
    public final y40 f0;
    public gy g0;
    public boolean h0;
    public final yy0 i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public qu[] n0;
    public qu[] o0;
    public int p0;
    public boolean q0;
    public boolean r0;

    public qy() {
        y40 y40Var = new y40();
        y40Var.b = true;
        y40Var.c = true;
        y40Var.e = new ArrayList();
        new ArrayList();
        y40Var.f = null;
        y40Var.g = new cs();
        y40Var.h = new ArrayList();
        y40Var.f737a = this;
        y40Var.d = this;
        this.f0 = y40Var;
        this.g0 = null;
        this.h0 = false;
        this.i0 = new yy0();
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = new qu[4];
        this.o0 = new qu[4];
        this.p0 = 263;
        this.q0 = false;
        this.r0 = false;
    }

    @Override // a.py
    public final void A(boolean z, boolean z2) {
        super.A(z, z2);
        int size = this.d0.size();
        for (int i = 0; i < size; i++) {
            ((py) this.d0.get(i)).A(z, z2);
        }
    }

    public final void C(py pyVar, int i) {
        if (i == 0) {
            int i2 = this.l0 + 1;
            qu[] quVarArr = this.o0;
            if (i2 >= quVarArr.length) {
                this.o0 = (qu[]) Arrays.copyOf(quVarArr, quVarArr.length * 2);
            }
            qu[] quVarArr2 = this.o0;
            int i3 = this.l0;
            quVarArr2[i3] = new qu(pyVar, 0, this.h0);
            this.l0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.m0 + 1;
            qu[] quVarArr3 = this.n0;
            if (i4 >= quVarArr3.length) {
                this.n0 = (qu[]) Arrays.copyOf(quVarArr3, quVarArr3.length * 2);
            }
            qu[] quVarArr4 = this.n0;
            int i5 = this.m0;
            quVarArr4[i5] = new qu(pyVar, 1, this.h0);
            this.m0 = i5 + 1;
        }
    }

    public final void D(yy0 yy0Var) {
        b(yy0Var);
        int size = this.d0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            py pyVar = (py) this.d0.get(i);
            boolean[] zArr = pyVar.H;
            zArr[0] = false;
            zArr[1] = false;
            if (pyVar instanceof mr) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                py pyVar2 = (py) this.d0.get(i2);
                if (pyVar2 instanceof mr) {
                    mr mrVar = (mr) pyVar2;
                    for (int i3 = 0; i3 < mrVar.e0; i3++) {
                        py pyVar3 = mrVar.d0[i3];
                        int i4 = mrVar.f0;
                        if (i4 == 0 || i4 == 1) {
                            pyVar3.H[0] = true;
                        } else if (i4 == 2 || i4 == 3) {
                            pyVar3.H[1] = true;
                        }
                    }
                }
            }
        }
        for (int i5 = 0; i5 < size; i5++) {
            py pyVar4 = (py) this.d0.get(i5);
            pyVar4.getClass();
            if ((pyVar4 instanceof uk0) || (pyVar4 instanceof wt0)) {
                pyVar4.b(yy0Var);
            }
        }
        for (int i6 = 0; i6 < size; i6++) {
            py pyVar5 = (py) this.d0.get(i6);
            if (pyVar5 instanceof qy) {
                int[] iArr = pyVar5.c0;
                int i7 = iArr[0];
                int i8 = iArr[1];
                if (i7 == 2) {
                    pyVar5.x(1);
                }
                if (i8 == 2) {
                    pyVar5.y(1);
                }
                pyVar5.b(yy0Var);
                if (i7 == 2) {
                    pyVar5.x(i7);
                }
                if (i8 == 2) {
                    pyVar5.y(i8);
                }
            } else {
                pyVar5.h = -1;
                pyVar5.i = -1;
                int[] iArr2 = this.c0;
                int i9 = iArr2[0];
                int[] iArr3 = pyVar5.c0;
                if (i9 != 2 && iArr3[0] == 4) {
                    ay ayVar = pyVar5.x;
                    int i10 = ayVar.e;
                    int m = m();
                    ay ayVar2 = pyVar5.z;
                    int i11 = m - ayVar2.e;
                    ayVar.g = yy0Var.j(ayVar);
                    ayVar2.g = yy0Var.j(ayVar2);
                    yy0Var.d(ayVar.g, i10);
                    yy0Var.d(ayVar2.g, i11);
                    pyVar5.h = 2;
                    pyVar5.N = i10;
                    int i12 = i11 - i10;
                    pyVar5.J = i12;
                    int i13 = pyVar5.Q;
                    if (i12 < i13) {
                        pyVar5.J = i13;
                    }
                }
                if (iArr2[1] != 2 && iArr3[1] == 4) {
                    ay ayVar3 = pyVar5.y;
                    int i14 = ayVar3.e;
                    int j = j();
                    ay ayVar4 = pyVar5.A;
                    int i15 = j - ayVar4.e;
                    ayVar3.g = yy0Var.j(ayVar3);
                    ayVar4.g = yy0Var.j(ayVar4);
                    yy0Var.d(ayVar3.g, i14);
                    yy0Var.d(ayVar4.g, i15);
                    if (pyVar5.P > 0 || pyVar5.V == 8) {
                        ay ayVar5 = pyVar5.B;
                        el1 j2 = yy0Var.j(ayVar5);
                        ayVar5.g = j2;
                        yy0Var.d(j2, pyVar5.P + i14);
                    }
                    pyVar5.i = 2;
                    pyVar5.O = i14;
                    int i16 = i15 - i14;
                    pyVar5.K = i16;
                    int i17 = pyVar5.R;
                    if (i16 < i17) {
                        pyVar5.K = i17;
                    }
                }
                if (!(pyVar5 instanceof uk0) && !(pyVar5 instanceof wt0)) {
                    pyVar5.b(yy0Var);
                }
            }
        }
        if (this.l0 > 0) {
            q30.c(this, yy0Var, 0);
        }
        if (this.m0 > 0) {
            q30.c(this, yy0Var, 1);
        }
    }

    public final boolean E(int i, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = z & true;
        y40 y40Var = this.f0;
        qy qyVar = y40Var.f737a;
        int i2 = qyVar.i(0);
        int i3 = qyVar.i(1);
        int n = qyVar.n();
        int o = qyVar.o();
        ArrayList arrayList = y40Var.e;
        ps1 ps1Var = qyVar.e;
        ku0 ku0Var = qyVar.d;
        if (z6 && (i2 == 2 || i3 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ew1 ew1Var = (ew1) it.next();
                if (ew1Var.f == i && !ew1Var.k()) {
                    z6 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z6 && i2 == 2) {
                    qyVar.x(1);
                    qyVar.z(y40Var.d(qyVar, 0));
                    ku0Var.e.d(qyVar.m());
                }
            } else if (z6 && i3 == 2) {
                qyVar.y(1);
                qyVar.w(y40Var.d(qyVar, 1));
                ps1Var.e.d(qyVar.j());
            }
        }
        int[] iArr = qyVar.c0;
        if (i == 0) {
            z2 = false;
            int i4 = iArr[0];
            if (i4 == 1 || i4 == 4) {
                int m = qyVar.m() + n;
                ku0Var.i.d(m);
                ku0Var.e.d(m - n);
                z4 = true;
                z3 = true;
            } else {
                z3 = true;
                z4 = z2;
            }
        } else {
            z2 = false;
            z3 = true;
            int i5 = iArr[1];
            if (i5 == 1 || i5 == 4) {
                int j = qyVar.j() + o;
                ps1Var.i.d(j);
                ps1Var.e.d(j - o);
                z4 = true;
            }
            z4 = z2;
        }
        y40Var.g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ew1 ew1Var2 = (ew1) it2.next();
            if (ew1Var2.f == i && (ew1Var2.b != qyVar || ew1Var2.g)) {
                ew1Var2.e();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ew1 ew1Var3 = (ew1) it3.next();
            if (ew1Var3.f == i && (z4 || ew1Var3.b != qyVar)) {
                if (!ew1Var3.h.j || !ew1Var3.i.j || (!(ew1Var3 instanceof ru) && !ew1Var3.e.j)) {
                    z5 = z2;
                    break;
                }
            }
        }
        z5 = z3;
        qyVar.x(i2);
        qyVar.y(i3);
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff A[LOOP:4: B:48:0x00fd->B:49:0x00ff, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a3  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F() {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int max;
        ?? r7;
        boolean z4;
        int max2;
        boolean z5;
        boolean z6;
        int size;
        int i;
        boolean[] zArr = xk1.r;
        this.N = 0;
        this.O = 0;
        int max3 = Math.max(0, m());
        int max4 = Math.max(0, j());
        this.q0 = false;
        this.r0 = false;
        int i2 = this.p0;
        boolean z7 = ((i2 & 64) == 64) || (i2 & 128) == 128;
        yy0 yy0Var = this.i0;
        yy0Var.getClass();
        yy0Var.f = false;
        if (this.p0 != 0 && z7) {
            yy0Var.f = true;
        }
        int[] iArr = this.c0;
        char c = iArr[1];
        char c2 = iArr[0];
        ArrayList arrayList2 = this.d0;
        boolean z8 = c2 == 2 || c == 2;
        this.l0 = 0;
        this.m0 = 0;
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            py pyVar = (py) this.d0.get(i3);
            if (pyVar instanceof qy) {
                ((qy) pyVar).F();
            }
        }
        int i4 = 0;
        boolean z9 = false;
        boolean z10 = true;
        while (z10) {
            int i5 = i4 + 1;
            try {
                yy0Var.r();
                this.l0 = 0;
                this.m0 = 0;
                g(yy0Var);
                for (int i6 = 0; i6 < size2; i6++) {
                    ((py) this.d0.get(i6)).g(yy0Var);
                }
                D(yy0Var);
            } catch (Exception e) {
                e = e;
            }
            try {
                n91 n91Var = yy0Var.b;
                if (yy0Var.f) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= yy0Var.i) {
                            for (int i8 = 0; i8 < yy0Var.i; i8++) {
                                pq pqVar = yy0Var.e[i8];
                                pqVar.f469a.e = pqVar.b;
                            }
                        } else {
                            if (!yy0Var.e[i7].e) {
                                yy0Var.o(n91Var);
                                break;
                            }
                            i7++;
                        }
                    }
                } else {
                    yy0Var.o(n91Var);
                }
                arrayList = arrayList2;
                z = z9;
            } catch (Exception e2) {
                e = e2;
                z10 = true;
                e.printStackTrace();
                z = z9;
                arrayList = arrayList2;
                System.out.println("EXCEPTION : " + e);
                if (!z10) {
                    B(yy0Var);
                    for (int i9 = 0; i9 < size2; i9++) {
                        ((py) this.d0.get(i9)).B(yy0Var);
                    }
                    if (z8) {
                    }
                    z2 = z;
                    z3 = false;
                    max = Math.max(this.Q, m());
                    if (max > m()) {
                    }
                    max2 = Math.max(this.R, j());
                    if (max2 > j()) {
                    }
                    if (!z6) {
                    }
                    z10 = z5;
                    z9 = z6;
                    i4 = i5;
                    arrayList2 = arrayList;
                }
                zArr[2] = false;
                B(yy0Var);
                size = this.d0.size();
                while (i < size) {
                }
                if (z8) {
                }
                z2 = z;
                z3 = false;
                max = Math.max(this.Q, m());
                if (max > m()) {
                }
                max2 = Math.max(this.R, j());
                if (max2 > j()) {
                }
                if (!z6) {
                }
                z10 = z5;
                z9 = z6;
                i4 = i5;
                arrayList2 = arrayList;
            }
            zArr[2] = false;
            B(yy0Var);
            size = this.d0.size();
            for (i = 0; i < size; i++) {
                ((py) this.d0.get(i)).B(yy0Var);
            }
            if (z8 || i5 >= 8 || !zArr[2]) {
                z2 = z;
                z3 = false;
            } else {
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < size2; i12++) {
                    py pyVar2 = (py) this.d0.get(i12);
                    i10 = Math.max(i10, pyVar2.m() + pyVar2.N);
                    i11 = Math.max(i11, pyVar2.j() + pyVar2.O);
                }
                int max5 = Math.max(this.Q, i10);
                int max6 = Math.max(this.R, i11);
                if (c2 != 2 || m() >= max5) {
                    z2 = z;
                    z3 = false;
                } else {
                    z(max5);
                    iArr[0] = 2;
                    z3 = true;
                    z2 = true;
                }
                if (c == 2 && j() < max6) {
                    w(max6);
                    iArr[1] = 2;
                    z3 = true;
                    z2 = true;
                }
            }
            max = Math.max(this.Q, m());
            if (max > m()) {
                z(max);
                r7 = 1;
                iArr[0] = 1;
                z3 = true;
                z4 = true;
            } else {
                r7 = 1;
                z4 = z2;
            }
            max2 = Math.max(this.R, j());
            if (max2 > j()) {
                w(max2);
                iArr[r7] = r7;
                z6 = r7;
                z5 = z6;
            } else {
                z5 = z3;
                z6 = z4;
            }
            if (!z6) {
                if (iArr[0] == 2 && max3 > 0 && m() > max3) {
                    this.q0 = r7;
                    iArr[0] = r7;
                    z(max3);
                    z6 = r7;
                    z5 = z6;
                }
                if (iArr[r7] == 2 && max4 > 0 && j() > max4) {
                    this.r0 = r7;
                    iArr[r7] = r7;
                    w(max4);
                    z6 = true;
                    z10 = true;
                    z9 = z6;
                    i4 = i5;
                    arrayList2 = arrayList;
                }
            }
            z10 = z5;
            z9 = z6;
            i4 = i5;
            arrayList2 = arrayList;
        }
        boolean z11 = z9;
        this.d0 = arrayList2;
        if (z11) {
            iArr[0] = c2;
            iArr[1] = c;
        }
        v(yy0Var.k);
    }

    @Override // a.py
    public final void t() {
        this.i0.r();
        this.j0 = 0;
        this.k0 = 0;
        this.d0.clear();
        super.t();
    }

    @Override // a.py
    public final void v(hm1 hm1Var) {
        super.v(hm1Var);
        int size = this.d0.size();
        for (int i = 0; i < size; i++) {
            ((py) this.d0.get(i)).v(hm1Var);
        }
    }
}
