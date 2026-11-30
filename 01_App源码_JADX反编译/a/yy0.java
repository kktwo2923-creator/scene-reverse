package a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class yy0 {
    public static int o = 1000;
    public static boolean p = true;
    public final n91 b;
    public pq[] e;
    public final hm1 k;
    public pq n;

    /* renamed from: a, reason: collision with root package name */
    public int f756a = 0;
    public int c = 32;
    public int d = 32;
    public boolean f = false;
    public boolean[] g = new boolean[32];
    public int h = 1;
    public int i = 0;
    public int j = 32;
    public el1[] l = new el1[o];
    public int m = 0;

    public yy0() {
        this.e = null;
        this.e = new pq[32];
        q();
        hm1 hm1Var = new hm1(1);
        this.k = hm1Var;
        n91 n91Var = new n91(hm1Var);
        n91Var.f = new el1[128];
        n91Var.g = new el1[128];
        n91Var.h = 0;
        n91Var.i = new m91(n91Var);
        this.b = n91Var;
        if (p) {
            this.n = new xy0(hm1Var);
        } else {
            this.n = new pq(hm1Var);
        }
    }

    public static int m(ay ayVar) {
        el1 el1Var = ayVar.g;
        if (el1Var != null) {
            return (int) (el1Var.e + 0.5f);
        }
        return 0;
    }

    public final el1 a(int i) {
        el1 el1Var = (el1) ((q81) this.k.e).a();
        if (el1Var == null) {
            el1Var = new el1(i);
            el1Var.l = i;
        } else {
            el1Var.c();
            el1Var.l = i;
        }
        int i2 = this.m;
        int i3 = o;
        if (i2 >= i3) {
            int i4 = i3 * 2;
            o = i4;
            this.l = (el1[]) Arrays.copyOf(this.l, i4);
        }
        el1[] el1VarArr = this.l;
        int i5 = this.m;
        this.m = i5 + 1;
        el1VarArr[i5] = el1Var;
        return el1Var;
    }

    public final void b(el1 el1Var, el1 el1Var2, int i, float f, el1 el1Var3, el1 el1Var4, int i2, int i3) {
        pq k = k();
        if (el1Var2 == el1Var3) {
            k.d.c(el1Var, 1.0f);
            k.d.c(el1Var4, 1.0f);
            k.d.c(el1Var2, -2.0f);
        } else if (f == 0.5f) {
            k.d.c(el1Var, 1.0f);
            k.d.c(el1Var2, -1.0f);
            k.d.c(el1Var3, -1.0f);
            k.d.c(el1Var4, 1.0f);
            if (i > 0 || i2 > 0) {
                k.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            k.d.c(el1Var, -1.0f);
            k.d.c(el1Var2, 1.0f);
            k.b = i;
        } else if (f >= 1.0f) {
            k.d.c(el1Var4, -1.0f);
            k.d.c(el1Var3, 1.0f);
            k.b = -i2;
        } else {
            float f2 = 1.0f - f;
            k.d.c(el1Var, f2 * 1.0f);
            k.d.c(el1Var2, f2 * (-1.0f));
            k.d.c(el1Var3, (-1.0f) * f);
            k.d.c(el1Var4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                k.b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            k.a(this, i3);
        }
        c(k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b9, code lost:
    
        if (r5.k <= 1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00bc, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c6, code lost:
    
        if (r5.k <= 1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00db, code lost:
    
        if (r5.k <= 1) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00de, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00e8, code lost:
    
        if (r5.k <= 1) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(pq pqVar) {
        boolean z;
        boolean z2;
        el1 e;
        ArrayList arrayList;
        if (this.i + 1 >= this.j || this.h + 1 >= this.d) {
            n();
        }
        if (!pqVar.e) {
            if (this.e.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int k = pqVar.d.k();
                    int i = 0;
                    while (true) {
                        arrayList = pqVar.c;
                        if (i >= k) {
                            break;
                        }
                        el1 f = pqVar.d.f(i);
                        if (f.c != -1 || f.f) {
                            arrayList.add(f);
                        }
                        i++;
                    }
                    if (arrayList.size() > 0) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            el1 el1Var = (el1) it.next();
                            if (el1Var.f) {
                                pqVar.g(el1Var, true);
                            } else {
                                pqVar.h(this.e[el1Var.c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
            }
            if (pqVar.f469a == null && pqVar.b == 0.0f && pqVar.d.k() == 0) {
                return;
            }
            float f2 = pqVar.b;
            if (f2 < 0.0f) {
                pqVar.b = f2 * (-1.0f);
                pqVar.d.j();
            }
            int k2 = pqVar.d.k();
            float f3 = 0.0f;
            float f4 = 0.0f;
            el1 el1Var2 = null;
            el1 el1Var3 = null;
            boolean z4 = false;
            boolean z5 = false;
            for (int i2 = 0; i2 < k2; i2++) {
                float a2 = pqVar.d.a(i2);
                el1 f5 = pqVar.d.f(i2);
                if (f5.l == 1) {
                    if (el1Var2 != null) {
                        if (f3 <= a2) {
                            if (!z4) {
                                if (f5.k > 1) {
                                }
                            }
                        }
                        z4 = true;
                    }
                    el1Var2 = f5;
                    f3 = a2;
                } else if (el1Var2 == null && a2 < 0.0f) {
                    if (el1Var3 != null) {
                        if (f4 <= a2) {
                            if (!z5) {
                                if (f5.k > 1) {
                                }
                            }
                        }
                        z5 = true;
                    }
                    el1Var3 = f5;
                    f4 = a2;
                }
            }
            if (el1Var2 == null) {
                el1Var2 = el1Var3;
            }
            if (el1Var2 == null) {
                z = true;
            } else {
                pqVar.f(el1Var2);
                z = false;
            }
            if (pqVar.d.k() == 0) {
                pqVar.e = true;
            }
            if (z) {
                if (this.h + 1 >= this.d) {
                    n();
                }
                el1 a3 = a(3);
                int i3 = this.f756a + 1;
                this.f756a = i3;
                this.h++;
                a3.b = i3;
                ((el1[]) this.k.f)[i3] = a3;
                pqVar.f469a = a3;
                h(pqVar);
                pq pqVar2 = this.n;
                pqVar2.getClass();
                pqVar2.f469a = null;
                pqVar2.d.clear();
                for (int i4 = 0; i4 < pqVar.d.k(); i4++) {
                    pqVar2.d.e(pqVar.d.f(i4), pqVar.d.a(i4), true);
                }
                p(this.n);
                if (a3.c == -1) {
                    if (pqVar.f469a == a3 && (e = pqVar.e(null, a3)) != null) {
                        pqVar.f(e);
                    }
                    if (!pqVar.e) {
                        pqVar.f469a.d(pqVar);
                    }
                    this.i--;
                }
                z2 = true;
            } else {
                z2 = false;
            }
            el1 el1Var4 = pqVar.f469a;
            if (el1Var4 == null) {
                return;
            }
            if ((el1Var4.l != 1 && pqVar.b < 0.0f) || z2) {
                return;
            }
        }
        h(pqVar);
    }

    public final void d(el1 el1Var, int i) {
        int i2 = el1Var.c;
        if (i2 == -1) {
            el1Var.e = i;
            el1Var.f = true;
            int i3 = el1Var.j;
            for (int i4 = 0; i4 < i3; i4++) {
                el1Var.i[i4].g(el1Var, false);
            }
            el1Var.j = 0;
            return;
        }
        if (i2 == -1) {
            pq k = k();
            k.f469a = el1Var;
            float f = i;
            el1Var.e = f;
            k.b = f;
            k.e = true;
            c(k);
            return;
        }
        pq pqVar = this.e[i2];
        if (pqVar.e) {
            pqVar.b = i;
            return;
        }
        if (pqVar.d.k() == 0) {
            pqVar.e = true;
            pqVar.b = i;
            return;
        }
        pq k2 = k();
        if (i < 0) {
            k2.b = i * (-1);
            k2.d.c(el1Var, 1.0f);
        } else {
            k2.b = i;
            k2.d.c(el1Var, -1.0f);
        }
        c(k2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(el1 el1Var, el1 el1Var2, int i, int i2) {
        boolean z = false;
        if (i2 == 8 && el1Var2.f && el1Var.c == -1) {
            el1Var.e = el1Var2.e + i;
            el1Var.f = true;
            int i3 = el1Var.j;
            for (int i4 = 0; i4 < i3; i4++) {
                el1Var.i[i4].g(el1Var, false);
            }
            el1Var.j = 0;
            return;
        }
        pq k = k();
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            k.b = i;
            if (z) {
                k.d.c(el1Var, 1.0f);
                k.d.c(el1Var2, -1.0f);
                if (i2 != 8) {
                    k.a(this, i2);
                }
                c(k);
            }
        }
        k.d.c(el1Var, -1.0f);
        k.d.c(el1Var2, 1.0f);
        if (i2 != 8) {
        }
        c(k);
    }

    public final void f(el1 el1Var, el1 el1Var2, int i, int i2) {
        pq k = k();
        el1 l = l();
        l.d = 0;
        k.b(el1Var, el1Var2, l, i);
        if (i2 != 8) {
            k.d.c(i(i2), (int) (k.d.i(l) * (-1.0f)));
        }
        c(k);
    }

    public final void g(el1 el1Var, el1 el1Var2, int i, int i2) {
        pq k = k();
        el1 l = l();
        l.d = 0;
        k.c(el1Var, el1Var2, l, i);
        if (i2 != 8) {
            k.d.c(i(i2), (int) (k.d.i(l) * (-1.0f)));
        }
        c(k);
    }

    public final void h(pq pqVar) {
        boolean z = p;
        hm1 hm1Var = this.k;
        if (z) {
            pq pqVar2 = this.e[this.i];
            if (pqVar2 != null) {
                ((q81) hm1Var.c).b(pqVar2);
            }
        } else {
            pq pqVar3 = this.e[this.i];
            if (pqVar3 != null) {
                ((q81) hm1Var.d).b(pqVar3);
            }
        }
        pq[] pqVarArr = this.e;
        int i = this.i;
        pqVarArr[i] = pqVar;
        el1 el1Var = pqVar.f469a;
        el1Var.c = i;
        this.i = i + 1;
        el1Var.d(pqVar);
    }

    public final el1 i(int i) {
        if (this.h + 1 >= this.d) {
            n();
        }
        el1 a2 = a(4);
        int i2 = this.f756a + 1;
        this.f756a = i2;
        this.h++;
        a2.b = i2;
        a2.d = i;
        ((el1[]) this.k.f)[i2] = a2;
        n91 n91Var = this.b;
        n91Var.i.c = a2;
        float[] fArr = a2.h;
        Arrays.fill(fArr, 0.0f);
        fArr[a2.d] = 1.0f;
        n91Var.i(a2);
        return a2;
    }

    public final el1 j(Object obj) {
        el1 el1Var = null;
        if (obj == null) {
            return null;
        }
        if (this.h + 1 >= this.d) {
            n();
        }
        if (obj instanceof ay) {
            ay ayVar = (ay) obj;
            el1Var = ayVar.g;
            if (el1Var == null) {
                ayVar.i();
                el1Var = ayVar.g;
            }
            int i = el1Var.b;
            hm1 hm1Var = this.k;
            if (i == -1 || i > this.f756a || ((el1[]) hm1Var.f)[i] == null) {
                if (i != -1) {
                    el1Var.c();
                }
                int i2 = this.f756a + 1;
                this.f756a = i2;
                this.h++;
                el1Var.b = i2;
                el1Var.l = 1;
                ((el1[]) hm1Var.f)[i2] = el1Var;
            }
        }
        return el1Var;
    }

    public final pq k() {
        boolean z = p;
        hm1 hm1Var = this.k;
        if (z) {
            pq pqVar = (pq) ((q81) hm1Var.c).a();
            if (pqVar == null) {
                return new xy0(hm1Var);
            }
            pqVar.f469a = null;
            pqVar.d.clear();
            pqVar.b = 0.0f;
            pqVar.e = false;
            return pqVar;
        }
        pq pqVar2 = (pq) ((q81) hm1Var.d).a();
        if (pqVar2 == null) {
            return new pq(hm1Var);
        }
        pqVar2.f469a = null;
        pqVar2.d.clear();
        pqVar2.b = 0.0f;
        pqVar2.e = false;
        return pqVar2;
    }

    public final el1 l() {
        if (this.h + 1 >= this.d) {
            n();
        }
        el1 a2 = a(3);
        int i = this.f756a + 1;
        this.f756a = i;
        this.h++;
        a2.b = i;
        ((el1[]) this.k.f)[i] = a2;
        return a2;
    }

    public final void n() {
        int i = this.c * 2;
        this.c = i;
        this.e = (pq[]) Arrays.copyOf(this.e, i);
        hm1 hm1Var = this.k;
        hm1Var.f = (el1[]) Arrays.copyOf((el1[]) hm1Var.f, this.c);
        int i2 = this.c;
        this.g = new boolean[i2];
        this.d = i2;
        this.j = i2;
    }

    public final void o(n91 n91Var) {
        hm1 hm1Var;
        int i = 0;
        while (true) {
            if (i >= this.i) {
                break;
            }
            pq pqVar = this.e[i];
            int i2 = 1;
            if (pqVar.f469a.l != 1) {
                float f = 0.0f;
                if (pqVar.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            int i8 = this.i;
                            hm1Var = this.k;
                            if (i6 >= i8) {
                                break;
                            }
                            pq pqVar2 = this.e[i6];
                            if (pqVar2.f469a.l != i2 && !pqVar2.e && pqVar2.b < f) {
                                int i9 = i2;
                                while (i9 < this.h) {
                                    el1 el1Var = ((el1[]) hm1Var.f)[i9];
                                    float i10 = pqVar2.d.i(el1Var);
                                    if (i10 > f) {
                                        for (int i11 = 0; i11 < 9; i11++) {
                                            float f3 = el1Var.g[i11] / i10;
                                            if ((f3 < f2 && i11 == i7) || i11 > i7) {
                                                i7 = i11;
                                                f2 = f3;
                                                i4 = i6;
                                                i5 = i9;
                                            }
                                        }
                                    }
                                    i9++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            pq pqVar3 = this.e[i4];
                            pqVar3.f469a.c = -1;
                            pqVar3.f(((el1[]) hm1Var.f)[i5]);
                            el1 el1Var2 = pqVar3.f469a;
                            el1Var2.c = i4;
                            el1Var2.d(pqVar3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.h / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        p(n91Var);
        for (int i12 = 0; i12 < this.i; i12++) {
            pq pqVar4 = this.e[i12];
            pqVar4.f469a.e = pqVar4.b;
        }
    }

    public final void p(pq pqVar) {
        for (int i = 0; i < this.h; i++) {
            this.g[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.h * 2) {
                return;
            }
            el1 el1Var = pqVar.f469a;
            if (el1Var != null) {
                this.g[el1Var.b] = true;
            }
            el1 d = pqVar.d(this.g);
            if (d != null) {
                boolean[] zArr = this.g;
                int i3 = d.b;
                if (zArr[i3]) {
                    return;
                } else {
                    zArr[i3] = true;
                }
            }
            if (d != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.i; i5++) {
                    pq pqVar2 = this.e[i5];
                    if (pqVar2.f469a.l != 1 && !pqVar2.e && pqVar2.d.d(d)) {
                        float i6 = pqVar2.d.i(d);
                        if (i6 < 0.0f) {
                            float f2 = (-pqVar2.b) / i6;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    pq pqVar3 = this.e[i4];
                    pqVar3.f469a.c = -1;
                    pqVar3.f(d);
                    el1 el1Var2 = pqVar3.f469a;
                    el1Var2.c = i4;
                    el1Var2.d(pqVar3);
                }
            } else {
                z = true;
            }
        }
    }

    public final void q() {
        boolean z = p;
        hm1 hm1Var = this.k;
        int i = 0;
        if (z) {
            while (true) {
                pq[] pqVarArr = this.e;
                if (i >= pqVarArr.length) {
                    return;
                }
                pq pqVar = pqVarArr[i];
                if (pqVar != null) {
                    ((q81) hm1Var.c).b(pqVar);
                }
                this.e[i] = null;
                i++;
            }
        } else {
            while (true) {
                pq[] pqVarArr2 = this.e;
                if (i >= pqVarArr2.length) {
                    return;
                }
                pq pqVar2 = pqVarArr2[i];
                if (pqVar2 != null) {
                    ((q81) hm1Var.d).b(pqVar2);
                }
                this.e[i] = null;
                i++;
            }
        }
    }

    public final void r() {
        hm1 hm1Var;
        int i = 0;
        while (true) {
            hm1Var = this.k;
            el1[] el1VarArr = (el1[]) hm1Var.f;
            if (i >= el1VarArr.length) {
                break;
            }
            el1 el1Var = el1VarArr[i];
            if (el1Var != null) {
                el1Var.c();
            }
            i++;
        }
        q81 q81Var = (q81) hm1Var.e;
        el1[] el1VarArr2 = this.l;
        int i2 = this.m;
        q81Var.getClass();
        if (i2 > el1VarArr2.length) {
            i2 = el1VarArr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            el1 el1Var2 = el1VarArr2[i3];
            int i4 = q81Var.c;
            Object[] objArr = q81Var.b;
            if (i4 < objArr.length) {
                objArr[i4] = el1Var2;
                q81Var.c = i4 + 1;
            }
        }
        this.m = 0;
        Arrays.fill((el1[]) hm1Var.f, (Object) null);
        this.f756a = 0;
        n91 n91Var = this.b;
        n91Var.h = 0;
        n91Var.b = 0.0f;
        this.h = 1;
        for (int i5 = 0; i5 < this.i; i5++) {
            this.e[i5].getClass();
        }
        q();
        this.i = 0;
        if (p) {
            this.n = new xy0(hm1Var);
        } else {
            this.n = new pq(hm1Var);
        }
    }
}
