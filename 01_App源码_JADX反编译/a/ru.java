package a;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ru extends ew1 {
    public final ArrayList k;
    public int l;

    public ru(py pyVar, int i) {
        super(pyVar);
        py pyVar2;
        this.k = new ArrayList();
        this.f = i;
        py pyVar3 = this.b;
        py l = pyVar3.l(i);
        while (true) {
            py pyVar4 = l;
            pyVar2 = pyVar3;
            pyVar3 = pyVar4;
            if (pyVar3 == null) {
                break;
            } else {
                l = pyVar3.l(this.f);
            }
        }
        this.b = pyVar2;
        int i2 = this.f;
        x40 x40Var = i2 == 0 ? pyVar2.d : i2 == 1 ? pyVar2.e : null;
        ArrayList arrayList = this.k;
        arrayList.add(x40Var);
        py k = pyVar2.k(this.f);
        while (k != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? k.d : i3 == 1 ? k.e : null);
            k = k.k(this.f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ew1 ew1Var = (ew1) it.next();
            int i4 = this.f;
            if (i4 == 0) {
                ew1Var.b.b = this;
            } else if (i4 == 1) {
                ew1Var.b.c = this;
            }
        }
        if (this.f == 0 && ((qy) this.b.I).h0 && arrayList.size() > 1) {
            this.b = ((ew1) arrayList.get(arrayList.size() - 1)).b;
        }
        this.l = this.f == 0 ? this.b.X : this.b.Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x01a0, code lost:
    
        if (r2 != r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c5, code lost:
    
        r1.d(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01c2, code lost:
    
        r13 = r13 + 1;
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01c0, code lost:
    
        if (r2 != r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x03c8, code lost:
    
        r2 = r2 - r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    @Override // a.x40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(x40 x40Var) {
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        boolean z;
        ArrayList arrayList2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        float f2;
        int max;
        int i13;
        boolean z3;
        int i14;
        z40 z40Var = this.h;
        if (z40Var.j) {
            z40 z40Var2 = this.i;
            if (z40Var2.j) {
                py pyVar = this.b.I;
                boolean z4 = (pyVar == null || !(pyVar instanceof qy)) ? false : ((qy) pyVar).h0;
                int i15 = z40Var2.g - z40Var.g;
                ArrayList arrayList3 = this.k;
                int size = arrayList3.size();
                int i16 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i16 >= size) {
                        i16 = -1;
                        break;
                    } else if (((ew1) arrayList3.get(i16)).b.V != 8) {
                        break;
                    } else {
                        i16++;
                    }
                }
                int i17 = size - 1;
                int i18 = i17;
                while (true) {
                    if (i18 < 0) {
                        break;
                    }
                    if (((ew1) arrayList3.get(i18)).b.V != 8) {
                        i = i18;
                        break;
                    }
                    i18--;
                }
                int i19 = 0;
                while (i19 < 2) {
                    int i20 = 0;
                    i6 = 0;
                    int i21 = 0;
                    int i22 = 0;
                    f = 0.0f;
                    while (i20 < size) {
                        ew1 ew1Var = (ew1) arrayList3.get(i20);
                        py pyVar2 = ew1Var.b;
                        ArrayList arrayList4 = arrayList3;
                        if (pyVar2.V == i2) {
                            i13 = i16;
                        } else {
                            i22++;
                            if (i20 > 0 && i20 >= i16) {
                                i6 += ew1Var.h.f;
                            }
                            va0 va0Var = ew1Var.e;
                            int i23 = va0Var.g;
                            i13 = i16;
                            boolean z5 = ew1Var.d != 3;
                            if (z5) {
                                int i24 = this.f;
                                if (i24 == 0 && !pyVar2.d.e.j) {
                                    return;
                                }
                                if (i24 == 1 && !pyVar2.e.e.j) {
                                    return;
                                } else {
                                    z3 = z5;
                                }
                            } else {
                                z3 = z5;
                                if (ew1Var.f140a == 1 && i19 == 0) {
                                    i14 = va0Var.m;
                                    i21++;
                                } else if (va0Var.j) {
                                    i14 = i23;
                                }
                                z3 = true;
                                if (z3) {
                                    i21++;
                                    float f3 = pyVar2.Z[this.f];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                } else {
                                    i6 += i14;
                                }
                                if (i20 < i17 && i20 < i) {
                                    i6 += -ew1Var.i.f;
                                }
                            }
                            i14 = i23;
                            if (z3) {
                            }
                            if (i20 < i17) {
                                i6 += -ew1Var.i.f;
                            }
                        }
                        i20++;
                        arrayList3 = arrayList4;
                        i16 = i13;
                        i2 = 8;
                    }
                    arrayList = arrayList3;
                    i3 = i16;
                    if (i6 < i15 || i21 == 0) {
                        i4 = i21;
                        i5 = i22;
                        break;
                    } else {
                        i19++;
                        arrayList3 = arrayList;
                        i16 = i3;
                        i2 = 8;
                    }
                }
                arrayList = arrayList3;
                i3 = i16;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                f = 0.0f;
                int i25 = z40Var.g;
                if (z4) {
                    i25 = z40Var2.g;
                }
                if (i6 > i15) {
                    i25 = z4 ? i25 + ((int) (((i6 - i15) / 2.0f) + 0.5f)) : i25 - ((int) (((i6 - i15) / 2.0f) + 0.5f));
                }
                if (i4 > 0) {
                    float f4 = i15 - i6;
                    int i26 = (int) ((f4 / i4) + 0.5f);
                    int i27 = 0;
                    int i28 = 0;
                    while (i27 < size) {
                        ArrayList arrayList5 = arrayList;
                        ew1 ew1Var2 = (ew1) arrayList5.get(i27);
                        int i29 = i26;
                        py pyVar3 = ew1Var2.b;
                        int i30 = i6;
                        int i31 = i25;
                        if (pyVar3.V != 8 && ew1Var2.d == 3) {
                            va0 va0Var2 = ew1Var2.e;
                            if (!va0Var2.j) {
                                if (f > 0.0f) {
                                    z2 = z4;
                                    i12 = (int) (((pyVar3.Z[this.f] * f4) / f) + 0.5f);
                                } else {
                                    z2 = z4;
                                    i12 = i29;
                                }
                                if (this.f == 0) {
                                    int i32 = pyVar3.n;
                                    f2 = f4;
                                    max = Math.max(pyVar3.m, ew1Var2.f140a == 1 ? Math.min(i12, va0Var2.m) : i12);
                                    if (i32 > 0) {
                                        max = Math.min(i32, max);
                                    }
                                } else {
                                    f2 = f4;
                                    int i33 = pyVar3.q;
                                    max = Math.max(pyVar3.p, ew1Var2.f140a == 1 ? Math.min(i12, va0Var2.m) : i12);
                                    if (i33 > 0) {
                                        max = Math.min(i33, max);
                                    }
                                }
                                i27++;
                                i26 = i29;
                                i6 = i30;
                                i25 = i31;
                                z4 = z2;
                                f4 = f2;
                                arrayList = arrayList5;
                            }
                        }
                        z2 = z4;
                        f2 = f4;
                        i27++;
                        i26 = i29;
                        i6 = i30;
                        i25 = i31;
                        z4 = z2;
                        f4 = f2;
                        arrayList = arrayList5;
                    }
                    i7 = i25;
                    z = z4;
                    arrayList2 = arrayList;
                    int i34 = i6;
                    if (i28 > 0) {
                        i4 -= i28;
                        int i35 = 0;
                        i6 = 0;
                        while (i35 < size) {
                            ew1 ew1Var3 = (ew1) arrayList2.get(i35);
                            if (ew1Var3.b.V == 8) {
                                i11 = i3;
                            } else {
                                i11 = i3;
                                if (i35 > 0 && i35 >= i11) {
                                    i6 += ew1Var3.h.f;
                                }
                                i6 += ew1Var3.e.g;
                                if (i35 < i17 && i35 < i) {
                                    i6 += -ew1Var3.i.f;
                                }
                            }
                            i35++;
                            i3 = i11;
                        }
                        i8 = i3;
                    } else {
                        i8 = i3;
                        i6 = i34;
                    }
                    i10 = 2;
                    if (this.l == 2 && i28 == 0) {
                        i9 = 0;
                        this.l = 0;
                    } else {
                        i9 = 0;
                    }
                } else {
                    i7 = i25;
                    z = z4;
                    arrayList2 = arrayList;
                    i8 = i3;
                    i9 = 0;
                    i10 = 2;
                }
                if (i6 > i15) {
                    this.l = i10;
                }
                if (i5 > 0 && i4 == 0 && i8 == i) {
                    this.l = i10;
                }
                int i36 = this.l;
                if (i36 == 1) {
                    int i37 = i5 > 1 ? (i15 - i6) / (i5 - 1) : i5 == 1 ? (i15 - i6) / 2 : i9;
                    if (i4 > 0) {
                        i37 = i9;
                    }
                    int i38 = i7;
                    for (int i39 = i9; i39 < size; i39++) {
                        ew1 ew1Var4 = (ew1) arrayList2.get(z ? size - (i39 + 1) : i39);
                        int i40 = ew1Var4.b.V;
                        z40 z40Var3 = ew1Var4.i;
                        z40 z40Var4 = ew1Var4.h;
                        if (i40 == 8) {
                            z40Var4.d(i38);
                            z40Var3.d(i38);
                        } else {
                            if (i39 > 0) {
                                i38 = z ? i38 - i37 : i38 + i37;
                            }
                            if (i39 > 0 && i39 >= i8) {
                                i38 = z ? i38 - z40Var4.f : i38 + z40Var4.f;
                            }
                            if (z) {
                                z40Var3.d(i38);
                            } else {
                                z40Var4.d(i38);
                            }
                            va0 va0Var3 = ew1Var4.e;
                            int i41 = va0Var3.g;
                            if (ew1Var4.d == 3 && ew1Var4.f140a == 1) {
                                i41 = va0Var3.m;
                            }
                            i38 = z ? i38 - i41 : i38 + i41;
                            if (z) {
                                z40Var4.d(i38);
                            } else {
                                z40Var3.d(i38);
                            }
                            ew1Var4.g = true;
                            if (i39 < i17 && i39 < i) {
                                i38 = z ? i38 - (-z40Var3.f) : i38 + (-z40Var3.f);
                            }
                        }
                    }
                    return;
                }
                if (i36 == 0) {
                    int i42 = (i15 - i6) / (i5 + 1);
                    if (i4 > 0) {
                        i42 = i9;
                    }
                    int i43 = i7;
                    for (int i44 = i9; i44 < size; i44++) {
                        ew1 ew1Var5 = (ew1) arrayList2.get(z ? size - (i44 + 1) : i44);
                        int i45 = ew1Var5.b.V;
                        z40 z40Var5 = ew1Var5.i;
                        z40 z40Var6 = ew1Var5.h;
                        if (i45 == 8) {
                            z40Var6.d(i43);
                            z40Var5.d(i43);
                        } else {
                            int i46 = z ? i43 - i42 : i43 + i42;
                            if (i44 > 0 && i44 >= i8) {
                                i46 = z ? i46 - z40Var6.f : i46 + z40Var6.f;
                            }
                            if (z) {
                                z40Var5.d(i46);
                            } else {
                                z40Var6.d(i46);
                            }
                            va0 va0Var4 = ew1Var5.e;
                            int i47 = va0Var4.g;
                            if (ew1Var5.d == 3 && ew1Var5.f140a == 1) {
                                i47 = Math.min(i47, va0Var4.m);
                            }
                            i43 = z ? i46 - i47 : i46 + i47;
                            if (z) {
                                z40Var6.d(i43);
                            } else {
                                z40Var5.d(i43);
                            }
                            if (i44 < i17 && i44 < i) {
                                i43 = z ? i43 - (-z40Var5.f) : i43 + (-z40Var5.f);
                            }
                        }
                    }
                    return;
                }
                if (i36 == 2) {
                    float f5 = this.f == 0 ? this.b.S : this.b.T;
                    if (z) {
                        f5 = 1.0f - f5;
                    }
                    int i48 = (int) (((i15 - i6) * f5) + 0.5f);
                    if (i48 < 0 || i4 > 0) {
                        i48 = i9;
                    }
                    int i49 = z ? i7 - i48 : i7 + i48;
                    for (int i50 = i9; i50 < size; i50++) {
                        ew1 ew1Var6 = (ew1) arrayList2.get(z ? size - (i50 + 1) : i50);
                        int i51 = ew1Var6.b.V;
                        z40 z40Var7 = ew1Var6.i;
                        z40 z40Var8 = ew1Var6.h;
                        if (i51 == 8) {
                            z40Var8.d(i49);
                            z40Var7.d(i49);
                        } else {
                            if (i50 > 0 && i50 >= i8) {
                                i49 = z ? i49 - z40Var8.f : i49 + z40Var8.f;
                            }
                            if (z) {
                                z40Var7.d(i49);
                            } else {
                                z40Var8.d(i49);
                            }
                            va0 va0Var5 = ew1Var6.e;
                            int i52 = va0Var5.g;
                            if (ew1Var6.d == 3 && ew1Var6.f140a == 1) {
                                i52 = va0Var5.m;
                            }
                            i49 += i52;
                            if (z) {
                                z40Var8.d(i49);
                            } else {
                                z40Var7.d(i49);
                            }
                            if (i50 < i17 && i50 < i) {
                                i49 = z ? i49 - (-z40Var7.f) : i49 + (-z40Var7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // a.ew1
    public final void d() {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ew1) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        py pyVar = ((ew1) arrayList.get(0)).b;
        py pyVar2 = ((ew1) arrayList.get(size - 1)).b;
        int i = this.f;
        z40 z40Var = this.i;
        z40 z40Var2 = this.h;
        if (i == 0) {
            ay ayVar = pyVar.x;
            ay ayVar2 = pyVar2.z;
            z40 i2 = ew1.i(ayVar, 0);
            int c = ayVar.c();
            py m = m();
            if (m != null) {
                c = m.x.c();
            }
            if (i2 != null) {
                ew1.b(z40Var2, i2, c);
            }
            z40 i3 = ew1.i(ayVar2, 0);
            int c2 = ayVar2.c();
            py n = n();
            if (n != null) {
                c2 = n.z.c();
            }
            if (i3 != null) {
                ew1.b(z40Var, i3, -c2);
            }
        } else {
            ay ayVar3 = pyVar.y;
            ay ayVar4 = pyVar2.A;
            z40 i4 = ew1.i(ayVar3, 1);
            int c3 = ayVar3.c();
            py m2 = m();
            if (m2 != null) {
                c3 = m2.y.c();
            }
            if (i4 != null) {
                ew1.b(z40Var2, i4, c3);
            }
            z40 i5 = ew1.i(ayVar4, 1);
            int c4 = ayVar4.c();
            py n2 = n();
            if (n2 != null) {
                c4 = n2.A.c();
            }
            if (i5 != null) {
                ew1.b(z40Var, i5, -c4);
            }
        }
        z40Var2.f758a = this;
        z40Var.f758a = this;
    }

    @Override // a.ew1
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((ew1) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // a.ew1
    public final void f() {
        this.c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((ew1) it.next()).f();
        }
    }

    @Override // a.ew1
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r5.i.f + ((ew1) arrayList.get(i)).j() + j + r5.h.f;
        }
        return j;
    }

    @Override // a.ew1
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((ew1) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final py m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            py pyVar = ((ew1) arrayList.get(i)).b;
            if (pyVar.V != 8) {
                return pyVar;
            }
            i++;
        }
    }

    public final py n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            py pyVar = ((ew1) arrayList.get(size)).b;
            if (pyVar.V != 8) {
                return pyVar;
            }
        }
        return null;
    }

    public final String toString() {
        String concat = "ChainRun ".concat(this.f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ew1 ew1Var = (ew1) it.next();
            concat = wk1.e(wk1.e(concat, "<") + ew1Var, "> ");
        }
        return concat;
    }
}
