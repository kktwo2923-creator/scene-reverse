package a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class y40 {

    /* renamed from: a, reason: collision with root package name */
    public qy f737a;
    public boolean b;
    public boolean c;
    public qy d;
    public ArrayList e;
    public gy f;
    public cs g;
    public ArrayList h;

    public final void a(z40 z40Var, int i, ArrayList arrayList, mf1 mf1Var) {
        ew1 ew1Var = z40Var.d;
        if (ew1Var.c == null) {
            qy qyVar = this.f737a;
            if (ew1Var == qyVar.d || ew1Var == qyVar.e) {
                return;
            }
            if (mf1Var == null) {
                mf1Var = new mf1();
                mf1Var.f375a = null;
                mf1Var.b = new ArrayList();
                mf1Var.f375a = ew1Var;
                arrayList.add(mf1Var);
            }
            ew1Var.c = mf1Var;
            mf1Var.b.add(ew1Var);
            z40 z40Var2 = ew1Var.h;
            Iterator it = z40Var2.k.iterator();
            while (it.hasNext()) {
                x40 x40Var = (x40) it.next();
                if (x40Var instanceof z40) {
                    a((z40) x40Var, i, arrayList, mf1Var);
                }
            }
            z40 z40Var3 = ew1Var.i;
            Iterator it2 = z40Var3.k.iterator();
            while (it2.hasNext()) {
                x40 x40Var2 = (x40) it2.next();
                if (x40Var2 instanceof z40) {
                    a((z40) x40Var2, i, arrayList, mf1Var);
                }
            }
            if (i == 1 && (ew1Var instanceof ps1)) {
                Iterator it3 = ((ps1) ew1Var).k.k.iterator();
                while (it3.hasNext()) {
                    x40 x40Var3 = (x40) it3.next();
                    if (x40Var3 instanceof z40) {
                        a((z40) x40Var3, i, arrayList, mf1Var);
                    }
                }
            }
            Iterator it4 = z40Var2.l.iterator();
            while (it4.hasNext()) {
                a((z40) it4.next(), i, arrayList, mf1Var);
            }
            Iterator it5 = z40Var3.l.iterator();
            while (it5.hasNext()) {
                a((z40) it5.next(), i, arrayList, mf1Var);
            }
            if (i == 1 && (ew1Var instanceof ps1)) {
                Iterator it6 = ((ps1) ew1Var).k.l.iterator();
                while (it6.hasNext()) {
                    a((z40) it6.next(), i, arrayList, mf1Var);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(qy qyVar) {
        float f;
        int i;
        ku0 ku0Var;
        ps1 ps1Var;
        int i2;
        int i3;
        int i4;
        int i5;
        ku0 ku0Var2;
        ps1 ps1Var2;
        int i6;
        int i7;
        Iterator it = qyVar.d0.iterator();
        while (it.hasNext()) {
            py pyVar = (py) it.next();
            int[] iArr = pyVar.c0;
            int i8 = iArr[0];
            int i9 = iArr[1];
            if (pyVar.V == 8) {
                pyVar.f477a = true;
            } else {
                float f2 = pyVar.o;
                if (f2 < 1.0f && i8 == 3) {
                    pyVar.j = 2;
                }
                float f3 = pyVar.r;
                if (f3 < 1.0f && i9 == 3) {
                    pyVar.k = 2;
                }
                int i10 = 1;
                if (pyVar.L > 0.0f) {
                    if (i8 == 3 && (i9 == 2 || i9 == 1)) {
                        pyVar.j = 3;
                    } else if (i9 == 3 && (i8 == 2 || i8 == 1)) {
                        pyVar.k = 3;
                    } else if (i8 == 3 && i9 == 3) {
                        if (pyVar.j == 0) {
                            pyVar.j = 3;
                        }
                        if (pyVar.k == 0) {
                            pyVar.k = 3;
                        }
                    }
                }
                ay ayVar = pyVar.z;
                ay ayVar2 = pyVar.x;
                if (i8 == 3 && pyVar.j == 1 && (ayVar2.d == null || ayVar.d == null)) {
                    i8 = 2;
                }
                ay ayVar3 = pyVar.A;
                ay ayVar4 = pyVar.y;
                int i11 = (i9 == 3 && pyVar.k == 1 && (ayVar4.d == null || ayVar3.d == null)) ? 2 : i9;
                ku0 ku0Var3 = pyVar.d;
                ku0Var3.d = i8;
                int i12 = pyVar.j;
                ku0Var3.f140a = i12;
                ps1 ps1Var3 = pyVar.e;
                ps1Var3.d = i11;
                int i13 = pyVar.k;
                ps1Var3.f140a = i13;
                if (i8 == 4 || i8 == 1) {
                    f = f2;
                    i = 2;
                } else {
                    f = f2;
                    i = 2;
                    if (i8 != 2) {
                        int[] iArr2 = qyVar.c0;
                        ay[] ayVarArr = pyVar.F;
                        if (i8 == 3) {
                            ku0Var = ku0Var3;
                        } else if (i11 != i && i11 != 1) {
                            ps1Var = ps1Var3;
                            ku0Var = ku0Var3;
                            i2 = 3;
                            if (i11 == i2) {
                            }
                            i3 = 1;
                            i4 = 3;
                            if (i8 == i4) {
                            }
                        } else if (i12 == 3) {
                            if (i11 == i) {
                                ku0Var2 = ku0Var3;
                                ps1Var2 = ps1Var3;
                                f(pyVar, i, 0, i, 0);
                            } else {
                                ku0Var2 = ku0Var3;
                                ps1Var2 = ps1Var3;
                            }
                            int j = pyVar.j();
                            f(pyVar, 1, (int) ((j * pyVar.L) + 0.5f), 1, j);
                            ku0Var2.e.d(pyVar.m());
                            ps1Var2.e.d(pyVar.j());
                            pyVar.f477a = true;
                        } else {
                            ku0Var = ku0Var3;
                            if (i12 == 1) {
                                f(pyVar, 2, 0, i11, 0);
                                ku0Var.e.m = pyVar.m();
                            } else {
                                if (i12 == 2) {
                                    int i14 = iArr2[0];
                                    if (i14 == 1 || i14 == 4) {
                                        f(pyVar, 1, (int) ((f * qyVar.m()) + 0.5f), i11, pyVar.j());
                                        ku0Var.e.d(pyVar.m());
                                        ps1Var3.e.d(pyVar.j());
                                        pyVar.f477a = true;
                                    }
                                } else if (ayVarArr[0].d == null || ayVarArr[1].d == null) {
                                    f(pyVar, 2, 0, i11, 0);
                                    ku0Var.e.d(pyVar.m());
                                    ps1Var3.e.d(pyVar.j());
                                    pyVar.f477a = true;
                                }
                                if (i11 == i2) {
                                    if (i8 != 2 && i8 != 1) {
                                        i4 = i2;
                                        i3 = 1;
                                        if (i8 == i4) {
                                            if (i12 != i3) {
                                            }
                                            f(pyVar, 2, 0, 2, 0);
                                            ku0Var.e.m = pyVar.m();
                                            ps1Var.e.m = pyVar.j();
                                        }
                                    } else if (i13 == i2) {
                                        if (i8 == 2) {
                                            f(pyVar, 2, 0, 2, 0);
                                        }
                                        int m = pyVar.m();
                                        float f4 = pyVar.L;
                                        if (pyVar.M == -1) {
                                            f4 = 1.0f / f4;
                                        }
                                        f(pyVar, 1, m, 1, (int) ((m * f4) + 0.5f));
                                        ku0Var.e.d(pyVar.m());
                                        ps1Var.e.d(pyVar.j());
                                        pyVar.f477a = true;
                                    } else if (i13 == 1) {
                                        f(pyVar, i8, 0, 2, 0);
                                        ps1Var.e.m = pyVar.j();
                                    } else {
                                        if (i13 == 2) {
                                            int i15 = iArr2[1];
                                            if (i15 == 1 || i15 == 4) {
                                                f(pyVar, i8, pyVar.m(), 1, (int) ((f3 * qyVar.j()) + 0.5f));
                                                ku0Var.e.d(pyVar.m());
                                                ps1Var.e.d(pyVar.j());
                                                pyVar.f477a = true;
                                            }
                                        } else if (ayVarArr[2].d == null || ayVarArr[3].d == null) {
                                            f(pyVar, 2, 0, i11, 0);
                                            ku0Var.e.d(pyVar.m());
                                            ps1Var.e.d(pyVar.j());
                                            pyVar.f477a = true;
                                        }
                                        if (i8 == i4 && i11 == i4) {
                                            if (i12 != i3 || i13 == i3) {
                                                f(pyVar, 2, 0, 2, 0);
                                                ku0Var.e.m = pyVar.m();
                                                ps1Var.e.m = pyVar.j();
                                            } else if (i13 == 2 && i12 == 2 && ((i5 = iArr2[0]) == 1 || i5 == 1)) {
                                                int i16 = iArr2[i3];
                                                if (i16 == 1 || i16 == 1) {
                                                    f(pyVar, 1, (int) ((f * qyVar.m()) + 0.5f), 1, (int) ((f3 * qyVar.j()) + 0.5f));
                                                    ku0Var.e.d(pyVar.m());
                                                    ps1Var.e.d(pyVar.j());
                                                    pyVar.f477a = true;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = 1;
                                i4 = 3;
                                if (i8 == i4) {
                                }
                            }
                        }
                        ps1Var = ps1Var3;
                        i2 = 3;
                        if (i11 == i2) {
                        }
                        i3 = 1;
                        i4 = 3;
                        if (i8 == i4) {
                        }
                    }
                }
                if (i11 == 4 || i11 == 1 || i11 == i) {
                    int m2 = pyVar.m();
                    if (i8 == 4) {
                        i6 = (qyVar.m() - ayVar2.e) - ayVar.e;
                        i8 = 1;
                    } else {
                        i6 = m2;
                    }
                    int j2 = pyVar.j();
                    if (i11 == 4) {
                        i7 = (qyVar.j() - ayVar4.e) - ayVar3.e;
                    } else {
                        i7 = j2;
                        i10 = i11;
                    }
                    f(pyVar, i8, i6, i10, i7);
                    ku0Var3.e.d(pyVar.m());
                    ps1Var3.e.d(pyVar.j());
                    pyVar.f477a = true;
                } else {
                    int[] iArr22 = qyVar.c0;
                    ay[] ayVarArr2 = pyVar.F;
                    if (i8 == 3) {
                    }
                    ps1Var = ps1Var3;
                    i2 = 3;
                    if (i11 == i2) {
                    }
                    i3 = 1;
                    i4 = 3;
                    if (i8 == i4) {
                    }
                }
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        qy qyVar = this.d;
        qyVar.d.f();
        ps1 ps1Var = qyVar.e;
        ps1Var.f();
        arrayList.add(qyVar.d);
        arrayList.add(ps1Var);
        Iterator it = qyVar.d0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            py pyVar = (py) it.next();
            if (pyVar instanceof wt0) {
                xt0 xt0Var = new xt0(pyVar);
                pyVar.d.f();
                pyVar.e.f();
                xt0Var.f = ((wt0) pyVar).h0;
                arrayList.add(xt0Var);
            } else {
                if (pyVar.r()) {
                    if (pyVar.b == null) {
                        pyVar.b = new ru(pyVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(pyVar.b);
                } else {
                    arrayList.add(pyVar.d);
                }
                if (pyVar.s()) {
                    if (pyVar.c == null) {
                        pyVar.c = new ru(pyVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(pyVar.c);
                } else {
                    arrayList.add(pyVar.e);
                }
                if (pyVar instanceof hu0) {
                    arrayList.add(new gu0(pyVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((ew1) it2.next()).f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ew1 ew1Var = (ew1) it3.next();
            if (ew1Var.b != qyVar) {
                ew1Var.d();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        qy qyVar2 = this.f737a;
        e(qyVar2.d, 0, arrayList2);
        e(qyVar2.e, 1, arrayList2);
        this.b = false;
    }

    public final int d(qy qyVar, int i) {
        ArrayList arrayList;
        int i2;
        int i3;
        long max;
        float f;
        qy qyVar2 = qyVar;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i4 = 0;
        long j = 0;
        while (i4 < size) {
            ew1 ew1Var = ((mf1) arrayList2.get(i4)).f375a;
            if (!(ew1Var instanceof ru) ? !(i != 0 ? (ew1Var instanceof ps1) : (ew1Var instanceof ku0)) : ((ru) ew1Var).f != i) {
                z40 z40Var = (i == 0 ? qyVar2.d : qyVar2.e).h;
                z40 z40Var2 = (i == 0 ? qyVar2.d : qyVar2.e).i;
                boolean contains = ew1Var.h.l.contains(z40Var);
                z40 z40Var3 = ew1Var.i;
                boolean contains2 = z40Var3.l.contains(z40Var2);
                long j2 = ew1Var.j();
                z40 z40Var4 = ew1Var.h;
                if (contains && contains2) {
                    long b = mf1.b(z40Var4, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i2 = size;
                    long a2 = mf1.a(z40Var3, 0L);
                    long j3 = b - j2;
                    int i5 = z40Var3.f;
                    arrayList = arrayList3;
                    i3 = i4;
                    if (j3 >= (-i5)) {
                        j3 += i5;
                    }
                    long j4 = (-a2) - j2;
                    long j5 = z40Var4.f;
                    long j6 = j4 - j5;
                    if (j6 >= j5) {
                        j6 -= j5;
                    }
                    py pyVar = ew1Var.b;
                    if (i == 0) {
                        f = pyVar.S;
                    } else if (i == 1) {
                        f = pyVar.T;
                    } else {
                        pyVar.getClass();
                        f = -1.0f;
                    }
                    float f2 = f > 0.0f ? (long) ((j3 / (1.0f - f)) + (j6 / f)) : 0L;
                    max = (z40Var4.f + ((((long) ((f2 * f) + 0.5f)) + j2) + ((long) dl1.c(1.0f, f, f2, 0.5f)))) - z40Var3.f;
                } else {
                    arrayList = arrayList2;
                    i2 = size;
                    i3 = i4;
                    max = contains ? Math.max(mf1.b(z40Var4, z40Var4.f), z40Var4.f + j2) : contains2 ? Math.max(-mf1.a(z40Var3, z40Var3.f), (-z40Var3.f) + j2) : (ew1Var.j() + z40Var4.f) - z40Var3.f;
                }
            } else {
                arrayList = arrayList2;
                i2 = size;
                i3 = i4;
                max = 0;
            }
            j = Math.max(j, max);
            i4 = i3 + 1;
            qyVar2 = qyVar;
            size = i2;
            arrayList2 = arrayList;
        }
        return (int) j;
    }

    public final void e(ew1 ew1Var, int i, ArrayList arrayList) {
        z40 z40Var;
        Iterator it = ew1Var.h.k.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            z40Var = ew1Var.i;
            if (!hasNext) {
                break;
            }
            x40 x40Var = (x40) it.next();
            if (x40Var instanceof z40) {
                a((z40) x40Var, i, arrayList, null);
            } else if (x40Var instanceof ew1) {
                a(((ew1) x40Var).h, i, arrayList, null);
            }
        }
        Iterator it2 = z40Var.k.iterator();
        while (it2.hasNext()) {
            x40 x40Var2 = (x40) it2.next();
            if (x40Var2 instanceof z40) {
                a((z40) x40Var2, i, arrayList, null);
            } else if (x40Var2 instanceof ew1) {
                a(((ew1) x40Var2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            Iterator it3 = ((ps1) ew1Var).k.k.iterator();
            while (it3.hasNext()) {
                x40 x40Var3 = (x40) it3.next();
                if (x40Var3 instanceof z40) {
                    a((z40) x40Var3, i, arrayList, null);
                }
            }
        }
    }

    public final void f(py pyVar, int i, int i2, int i3, int i4) {
        cs csVar = this.g;
        csVar.f85a = i;
        csVar.b = i3;
        csVar.c = i2;
        csVar.d = i4;
        this.f.a(pyVar, csVar);
        pyVar.z(csVar.e);
        pyVar.w(csVar.f);
        pyVar.w = csVar.h;
        int i5 = csVar.g;
        pyVar.P = i5;
        pyVar.w = i5 > 0;
    }

    public final void g() {
        bs bsVar;
        Iterator it = this.f737a.d0.iterator();
        while (it.hasNext()) {
            py pyVar = (py) it.next();
            if (!pyVar.f477a) {
                int[] iArr = pyVar.c0;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = pyVar.j;
                int i4 = pyVar.k;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                ku0 ku0Var = pyVar.d;
                va0 va0Var = ku0Var.e;
                boolean z3 = va0Var.j;
                ps1 ps1Var = pyVar.e;
                va0 va0Var2 = ps1Var.e;
                boolean z4 = va0Var2.j;
                if (z3 && z4) {
                    f(pyVar, 1, va0Var.g, 1, va0Var2.g);
                    pyVar.f477a = true;
                } else if (z3 && z) {
                    f(pyVar, 1, va0Var.g, 2, va0Var2.g);
                    if (i2 == 3) {
                        ps1Var.e.m = pyVar.j();
                    } else {
                        ps1Var.e.d(pyVar.j());
                        pyVar.f477a = true;
                    }
                } else if (z4 && z2) {
                    f(pyVar, 2, va0Var.g, 1, va0Var2.g);
                    if (i == 3) {
                        ku0Var.e.m = pyVar.m();
                    } else {
                        ku0Var.e.d(pyVar.m());
                        pyVar.f477a = true;
                    }
                }
                if (pyVar.f477a && (bsVar = ps1Var.l) != null) {
                    bsVar.d(pyVar.P);
                }
            }
        }
    }
}
