package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class uk0 extends hu0 {
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public ArrayList J0;
    public py[] K0;
    public py[] L0;
    public int[] M0;
    public py[] N0;
    public int O0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public boolean l0;
    public int m0;
    public int n0;
    public cs o0;
    public gy p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public float w0;
    public float x0;
    public float y0;
    public float z0;

    public final int C(py pyVar, int i) {
        if (pyVar == null) {
            return 0;
        }
        int[] iArr = pyVar.c0;
        if (iArr[1] == 3) {
            int i2 = pyVar.k;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (pyVar.r * i);
                if (i3 != pyVar.j()) {
                    E(pyVar, iArr[0], pyVar.m(), 1, i3);
                }
                return i3;
            }
            if (i2 == 1) {
                return pyVar.j();
            }
            if (i2 == 3) {
                return (int) ((pyVar.m() * pyVar.L) + 0.5f);
            }
        }
        return pyVar.j();
    }

    public final int D(py pyVar, int i) {
        if (pyVar == null) {
            return 0;
        }
        int[] iArr = pyVar.c0;
        if (iArr[0] == 3) {
            int i2 = pyVar.j;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (pyVar.o * i);
                if (i3 != pyVar.m()) {
                    E(pyVar, 1, i3, iArr[1], pyVar.j());
                }
                return i3;
            }
            if (i2 == 1) {
                return pyVar.m();
            }
            if (i2 == 3) {
                return (int) ((pyVar.j() * pyVar.L) + 0.5f);
            }
        }
        return pyVar.m();
    }

    public final void E(py pyVar, int i, int i2, int i3, int i4) {
        gy gyVar;
        py pyVar2;
        while (true) {
            gyVar = this.p0;
            if (gyVar != null || (pyVar2 = this.I) == null) {
                break;
            } else {
                this.p0 = ((qy) pyVar2).g0;
            }
        }
        cs csVar = this.o0;
        csVar.f85a = i;
        csVar.b = i3;
        csVar.c = i2;
        csVar.d = i4;
        gyVar.a(pyVar, csVar);
        pyVar.z(this.o0.e);
        pyVar.w(this.o0.f);
        cs csVar2 = this.o0;
        pyVar.w = csVar2.h;
        int i5 = csVar2.g;
        pyVar.P = i5;
        pyVar.w = i5 > 0;
    }

    @Override // a.hu0, a.fu0
    public final void a() {
        for (int i = 0; i < this.e0; i++) {
            py pyVar = this.d0[i];
        }
    }

    @Override // a.py
    public final void b(yy0 yy0Var) {
        py pyVar;
        super.b(yy0Var);
        py pyVar2 = this.I;
        boolean z = pyVar2 != null ? ((qy) pyVar2).h0 : false;
        int i = this.G0;
        ArrayList arrayList = this.J0;
        if (i != 0) {
            if (i == 1) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    ((tk0) arrayList.get(i2)).b(i2, z, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2 && this.M0 != null && this.L0 != null && this.K0 != null) {
                for (int i3 = 0; i3 < this.O0; i3++) {
                    this.N0[i3].u();
                }
                int[] iArr = this.M0;
                int i4 = iArr[0];
                int i5 = iArr[1];
                py pyVar3 = null;
                for (int i6 = 0; i6 < i4; i6++) {
                    py pyVar4 = this.L0[z ? (i4 - i6) - 1 : i6];
                    if (pyVar4 != null && pyVar4.V != 8) {
                        ay ayVar = pyVar4.x;
                        if (i6 == 0) {
                            pyVar4.f(ayVar, this.x, this.j0);
                            pyVar4.X = this.q0;
                            pyVar4.S = this.w0;
                        }
                        if (i6 == i4 - 1) {
                            pyVar4.f(pyVar4.z, this.z, this.k0);
                        }
                        if (i6 > 0) {
                            pyVar4.f(ayVar, pyVar3.z, this.C0);
                            pyVar3.f(pyVar3.z, ayVar, 0);
                        }
                        pyVar3 = pyVar4;
                    }
                }
                for (int i7 = 0; i7 < i5; i7++) {
                    py pyVar5 = this.K0[i7];
                    if (pyVar5 != null && pyVar5.V != 8) {
                        ay ayVar2 = pyVar5.y;
                        if (i7 == 0) {
                            pyVar5.f(ayVar2, this.y, this.f0);
                            pyVar5.Y = this.r0;
                            pyVar5.T = this.x0;
                        }
                        if (i7 == i5 - 1) {
                            pyVar5.f(pyVar5.A, this.A, this.g0);
                        }
                        if (i7 > 0) {
                            pyVar5.f(ayVar2, pyVar3.A, this.D0);
                            pyVar3.f(pyVar3.A, ayVar2, 0);
                        }
                        pyVar3 = pyVar5;
                    }
                }
                for (int i8 = 0; i8 < i4; i8++) {
                    for (int i9 = 0; i9 < i5; i9++) {
                        int i10 = (i9 * i4) + i8;
                        if (this.I0 == 1) {
                            i10 = (i8 * i5) + i9;
                        }
                        py[] pyVarArr = this.N0;
                        if (i10 < pyVarArr.length && (pyVar = pyVarArr[i10]) != null && pyVar.V != 8) {
                            py pyVar6 = this.L0[i8];
                            py pyVar7 = this.K0[i9];
                            if (pyVar != pyVar6) {
                                pyVar.f(pyVar.x, pyVar6.x, 0);
                                pyVar.f(pyVar.z, pyVar6.z, 0);
                            }
                            if (pyVar != pyVar7) {
                                pyVar.f(pyVar.y, pyVar7.y, 0);
                                pyVar.f(pyVar.A, pyVar7.A, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((tk0) arrayList.get(0)).b(0, z, true);
        }
        this.l0 = false;
    }
}
