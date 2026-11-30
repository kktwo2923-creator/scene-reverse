package a;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class yj {
    public final vb1 d;

    /* renamed from: a, reason: collision with root package name */
    public final q81 f743a = new q81(30, 1);
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public int f = 0;
    public final of e = new of(this);

    public yj(vb1 vb1Var) {
        this.d = vb1Var;
    }

    public final boolean a(int i) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            xj xjVar = (xj) arrayList.get(i2);
            int i3 = xjVar.f714a;
            if (i3 == 8) {
                if (f(xjVar.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = xjVar.b;
                int i5 = xjVar.d + i4;
                while (i4 < i5) {
                    if (f(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.d.a((xj) arrayList.get(i));
        }
        l(arrayList);
        this.f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xj xjVar = (xj) arrayList.get(i);
            int i2 = xjVar.f714a;
            vb1 vb1Var = this.d;
            if (i2 == 1) {
                vb1Var.a(xjVar);
                vb1Var.d(xjVar.b, xjVar.d);
            } else if (i2 == 2) {
                vb1Var.a(xjVar);
                int i3 = xjVar.b;
                int i4 = xjVar.d;
                RecyclerView recyclerView = vb1Var.f641a;
                recyclerView.T(i3, i4, true);
                recyclerView.m0 = true;
                recyclerView.j0.c += i4;
            } else if (i2 == 4) {
                vb1Var.a(xjVar);
                vb1Var.c(xjVar.b, xjVar.d, xjVar.c);
            } else if (i2 == 8) {
                vb1Var.a(xjVar);
                vb1Var.e(xjVar.b, xjVar.d);
            }
        }
        l(arrayList);
        this.f = 0;
    }

    public final void d(xj xjVar) {
        int i;
        int i2 = xjVar.f714a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m = m(xjVar.b, i2);
        int i3 = xjVar.b;
        int i4 = xjVar.f714a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + xjVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < xjVar.d; i6++) {
            int m2 = m((i * i6) + xjVar.b, xjVar.f714a);
            int i7 = xjVar.f714a;
            if (i7 == 2 ? m2 != m : !(i7 == 4 && m2 == m + 1)) {
                xj h = h(xjVar.c, i7, m, i5);
                e(h, i3);
                k(h);
                if (xjVar.f714a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                m = m2;
            } else {
                i5++;
            }
        }
        Object obj = xjVar.c;
        k(xjVar);
        if (i5 > 0) {
            xj h2 = h(obj, xjVar.f714a, m, i5);
            e(h2, i3);
            k(h2);
        }
    }

    public final void e(xj xjVar, int i) {
        vb1 vb1Var = this.d;
        vb1Var.a(xjVar);
        int i2 = xjVar.f714a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            vb1Var.c(i, xjVar.d, xjVar.c);
        } else {
            int i3 = xjVar.d;
            RecyclerView recyclerView = vb1Var.f641a;
            recyclerView.T(i, i3, true);
            recyclerView.m0 = true;
            recyclerView.j0.c += i3;
        }
    }

    public final int f(int i, int i2) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i2 < size) {
            xj xjVar = (xj) arrayList.get(i2);
            int i3 = xjVar.f714a;
            if (i3 == 8) {
                int i4 = xjVar.b;
                if (i4 == i) {
                    i = xjVar.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (xjVar.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = xjVar.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = xjVar.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += xjVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    public final boolean g() {
        return this.b.size() > 0;
    }

    public final xj h(Object obj, int i, int i2, int i3) {
        xj xjVar = (xj) this.f743a.a();
        if (xjVar != null) {
            xjVar.f714a = i;
            xjVar.b = i2;
            xjVar.d = i3;
            xjVar.c = obj;
            return xjVar;
        }
        xj xjVar2 = new xj();
        xjVar2.f714a = i;
        xjVar2.b = i2;
        xjVar2.d = i3;
        xjVar2.c = obj;
        return xjVar2;
    }

    public final void i(xj xjVar) {
        this.c.add(xjVar);
        int i = xjVar.f714a;
        vb1 vb1Var = this.d;
        if (i == 1) {
            vb1Var.d(xjVar.b, xjVar.d);
            return;
        }
        if (i == 2) {
            int i2 = xjVar.b;
            int i3 = xjVar.d;
            RecyclerView recyclerView = vb1Var.f641a;
            recyclerView.T(i2, i3, false);
            recyclerView.m0 = true;
            return;
        }
        if (i == 4) {
            vb1Var.c(xjVar.b, xjVar.d, xjVar.c);
        } else if (i == 8) {
            vb1Var.e(xjVar.b, xjVar.d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + xjVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        char c;
        boolean z;
        char c2;
        xj h;
        int i;
        int i2;
        boolean z2;
        boolean z3;
        ArrayList arrayList = this.b;
        of ofVar = this.e;
        ofVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                c = 65535;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((xj) arrayList.get(size)).f714a != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                }
                size--;
            }
            xj xjVar = null;
            if (size == -1) {
                break;
            }
            int i3 = size + 1;
            xj xjVar2 = (xj) arrayList.get(size);
            xj xjVar3 = (xj) arrayList.get(i3);
            int i4 = xjVar3.f714a;
            if (i4 != 1) {
                Object obj = ofVar.c;
                if (i4 == 2) {
                    int i5 = xjVar2.b;
                    int i6 = xjVar2.d;
                    if (i5 < i6) {
                        z3 = xjVar3.b == i5 && xjVar3.d == i6 - i5;
                        z2 = false;
                    } else if (xjVar3.b == i6 + 1 && xjVar3.d == i5 - i6) {
                        z3 = true;
                        z2 = true;
                    } else {
                        z2 = true;
                        z3 = false;
                    }
                    int i7 = xjVar3.b;
                    if (i6 < i7) {
                        xjVar3.b = i7 - 1;
                    } else {
                        int i8 = xjVar3.d;
                        if (i6 < i7 + i8) {
                            xjVar3.d = i8 - 1;
                            xjVar2.f714a = 2;
                            xjVar2.d = 1;
                            if (xjVar3.d == 0) {
                                arrayList.remove(i3);
                                ((yj) obj).k(xjVar3);
                            }
                        }
                    }
                    int i9 = xjVar2.b;
                    int i10 = xjVar3.b;
                    if (i9 <= i10) {
                        xjVar3.b = i10 + 1;
                    } else {
                        int i11 = i10 + xjVar3.d;
                        if (i9 < i11) {
                            xjVar = ((yj) obj).h(null, 2, i9 + 1, i11 - i9);
                            xjVar3.d = xjVar2.b - xjVar3.b;
                        }
                    }
                    if (z3) {
                        arrayList.set(size, xjVar3);
                        arrayList.remove(i3);
                        ((yj) obj).k(xjVar2);
                    } else {
                        if (z2) {
                            if (xjVar != null) {
                                int i12 = xjVar2.b;
                                if (i12 > xjVar.b) {
                                    xjVar2.b = i12 - xjVar.d;
                                }
                                int i13 = xjVar2.d;
                                if (i13 > xjVar.b) {
                                    xjVar2.d = i13 - xjVar.d;
                                }
                            }
                            int i14 = xjVar2.b;
                            if (i14 > xjVar3.b) {
                                xjVar2.b = i14 - xjVar3.d;
                            }
                            int i15 = xjVar2.d;
                            if (i15 > xjVar3.b) {
                                xjVar2.d = i15 - xjVar3.d;
                            }
                        } else {
                            if (xjVar != null) {
                                int i16 = xjVar2.b;
                                if (i16 >= xjVar.b) {
                                    xjVar2.b = i16 - xjVar.d;
                                }
                                int i17 = xjVar2.d;
                                if (i17 >= xjVar.b) {
                                    xjVar2.d = i17 - xjVar.d;
                                }
                            }
                            int i18 = xjVar2.b;
                            if (i18 >= xjVar3.b) {
                                xjVar2.b = i18 - xjVar3.d;
                            }
                            int i19 = xjVar2.d;
                            if (i19 >= xjVar3.b) {
                                xjVar2.d = i19 - xjVar3.d;
                            }
                        }
                        arrayList.set(size, xjVar3);
                        if (xjVar2.b != xjVar2.d) {
                            arrayList.set(i3, xjVar2);
                        } else {
                            arrayList.remove(i3);
                        }
                        if (xjVar != null) {
                            arrayList.add(size, xjVar);
                        }
                    }
                } else if (i4 == 4) {
                    int i20 = xjVar2.d;
                    int i21 = xjVar3.b;
                    if (i20 < i21) {
                        xjVar3.b = i21 - 1;
                    } else {
                        int i22 = xjVar3.d;
                        if (i20 < i21 + i22) {
                            xjVar3.d = i22 - 1;
                            h = ((yj) obj).h(xjVar3.c, 4, xjVar2.b, 1);
                            i = xjVar2.b;
                            i2 = xjVar3.b;
                            if (i > i2) {
                                xjVar3.b = i2 + 1;
                            } else {
                                int i23 = i2 + xjVar3.d;
                                if (i < i23) {
                                    int i24 = i23 - i;
                                    xjVar = ((yj) obj).h(xjVar3.c, 4, i + 1, i24);
                                    xjVar3.d -= i24;
                                }
                            }
                            arrayList.set(i3, xjVar2);
                            if (xjVar3.d <= 0) {
                                arrayList.set(size, xjVar3);
                            } else {
                                arrayList.remove(size);
                                ((yj) obj).k(xjVar3);
                            }
                            if (h != null) {
                                arrayList.add(size, h);
                            }
                            if (xjVar == null) {
                                arrayList.add(size, xjVar);
                            }
                        }
                    }
                    h = null;
                    i = xjVar2.b;
                    i2 = xjVar3.b;
                    if (i > i2) {
                    }
                    arrayList.set(i3, xjVar2);
                    if (xjVar3.d <= 0) {
                    }
                    if (h != null) {
                    }
                    if (xjVar == null) {
                    }
                }
            } else {
                int i25 = xjVar2.d;
                int i26 = xjVar3.b;
                int i27 = i25 < i26 ? -1 : 0;
                int i28 = xjVar2.b;
                if (i28 < i26) {
                    i27++;
                }
                if (i26 <= i28) {
                    xjVar2.b = i28 + xjVar3.d;
                }
                int i29 = xjVar3.b;
                if (i29 <= i25) {
                    xjVar2.d = i25 + xjVar3.d;
                }
                xjVar3.b = i29 + i27;
                arrayList.set(size, xjVar3);
                arrayList.set(i3, xjVar2);
            }
        }
        int size2 = arrayList.size();
        int i30 = 0;
        while (i30 < size2) {
            xj xjVar4 = (xj) arrayList.get(i30);
            int i31 = xjVar4.f714a;
            if (i31 != 1) {
                vb1 vb1Var = this.d;
                if (i31 == 2) {
                    int i32 = xjVar4.b;
                    int i33 = xjVar4.d + i32;
                    int i34 = i32;
                    int i35 = 0;
                    char c3 = 65535;
                    while (i34 < i33) {
                        if (vb1Var.b(i34) != null || a(i34)) {
                            if (c3 == 0) {
                                d(h(null, 2, i32, i35));
                                z = true;
                            } else {
                                z = false;
                            }
                            c2 = 1;
                        } else {
                            if (c3 == 1) {
                                i(h(null, 2, i32, i35));
                                z = true;
                            } else {
                                z = false;
                            }
                            c2 = 0;
                        }
                        if (z) {
                            i34 -= i35;
                            i33 -= i35;
                            i35 = 1;
                        } else {
                            i35++;
                        }
                        i34++;
                        c3 = c2;
                    }
                    if (i35 != xjVar4.d) {
                        k(xjVar4);
                        xjVar4 = h(null, 2, i32, i35);
                    }
                    if (c3 == 0) {
                        d(xjVar4);
                    } else {
                        i(xjVar4);
                    }
                } else if (i31 == 4) {
                    int i36 = xjVar4.b;
                    int i37 = xjVar4.d + i36;
                    int i38 = i36;
                    int i39 = 0;
                    while (i36 < i37) {
                        if (vb1Var.b(i36) != null || a(i36)) {
                            if (c == 0) {
                                d(h(xjVar4.c, 4, i38, i39));
                                i38 = i36;
                                i39 = 0;
                            }
                            c = 1;
                        } else {
                            if (c == 1) {
                                i(h(xjVar4.c, 4, i38, i39));
                                i38 = i36;
                                i39 = 0;
                            }
                            c = 0;
                        }
                        i39++;
                        i36++;
                    }
                    if (i39 != xjVar4.d) {
                        Object obj2 = xjVar4.c;
                        k(xjVar4);
                        xjVar4 = h(obj2, 4, i38, i39);
                    }
                    if (c == 0) {
                        d(xjVar4);
                    } else {
                        i(xjVar4);
                    }
                } else if (i31 == 8) {
                    i(xjVar4);
                }
            } else {
                i(xjVar4);
            }
            i30++;
            c = 65535;
        }
        arrayList.clear();
    }

    public final void k(xj xjVar) {
        xjVar.c = null;
        this.f743a.b(xjVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k((xj) arrayList.get(i));
        }
        arrayList.clear();
    }

    public final int m(int i, int i2) {
        int i3;
        int i4;
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xj xjVar = (xj) arrayList.get(size);
            int i5 = xjVar.f714a;
            if (i5 == 8) {
                int i6 = xjVar.b;
                int i7 = xjVar.d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            xjVar.b = i6 + 1;
                            xjVar.d = i7 + 1;
                        } else if (i2 == 2) {
                            xjVar.b = i6 - 1;
                            xjVar.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        xjVar.d = i7 + 1;
                    } else if (i2 == 2) {
                        xjVar.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        xjVar.b = i6 + 1;
                    } else if (i2 == 2) {
                        xjVar.b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = xjVar.b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= xjVar.d;
                    } else if (i5 == 2) {
                        i += xjVar.d;
                    }
                } else if (i2 == 1) {
                    xjVar.b = i8 + 1;
                } else if (i2 == 2) {
                    xjVar.b = i8 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            xj xjVar2 = (xj) arrayList.get(size2);
            if (xjVar2.f714a == 8) {
                int i9 = xjVar2.d;
                if (i9 == xjVar2.b || i9 < 0) {
                    arrayList.remove(size2);
                    k(xjVar2);
                }
            } else if (xjVar2.d <= 0) {
                arrayList.remove(size2);
                k(xjVar2);
            }
        }
        return i;
    }
}
