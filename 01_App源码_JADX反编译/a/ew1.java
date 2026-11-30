package a;

/* loaded from: classes.dex */
public abstract class ew1 implements x40 {

    /* renamed from: a, reason: collision with root package name */
    public int f140a;
    public py b;
    public mf1 c;
    public int d;
    public final va0 e = new va0(this);
    public int f = 0;
    public boolean g = false;
    public final z40 h = new z40(this);
    public final z40 i = new z40(this);
    public int j = 1;

    public ew1(py pyVar) {
        this.b = pyVar;
    }

    public static void b(z40 z40Var, z40 z40Var2, int i) {
        z40Var.l.add(z40Var2);
        z40Var.f = i;
        z40Var2.k.add(z40Var);
    }

    public static z40 h(ay ayVar) {
        ay ayVar2 = ayVar.d;
        if (ayVar2 == null) {
            return null;
        }
        int C = dl1.C(ayVar2.c);
        py pyVar = ayVar2.b;
        if (C == 1) {
            return pyVar.d.h;
        }
        if (C == 2) {
            return pyVar.e.h;
        }
        if (C == 3) {
            return pyVar.d.i;
        }
        if (C == 4) {
            return pyVar.e.i;
        }
        if (C != 5) {
            return null;
        }
        return pyVar.e.k;
    }

    public static z40 i(ay ayVar, int i) {
        ay ayVar2 = ayVar.d;
        if (ayVar2 == null) {
            return null;
        }
        py pyVar = ayVar2.b;
        ew1 ew1Var = i == 0 ? pyVar.d : pyVar.e;
        int C = dl1.C(ayVar2.c);
        if (C == 1 || C == 2) {
            return ew1Var.h;
        }
        if (C == 3 || C == 4) {
            return ew1Var.i;
        }
        return null;
    }

    public final void c(z40 z40Var, z40 z40Var2, int i, va0 va0Var) {
        z40Var.l.add(z40Var2);
        z40Var.l.add(this.e);
        z40Var.h = i;
        z40Var.i = va0Var;
        z40Var2.k.add(z40Var);
        va0Var.k.add(z40Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        int max;
        if (i2 == 0) {
            py pyVar = this.b;
            int i3 = pyVar.n;
            max = Math.max(pyVar.m, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max == i) {
                return i;
            }
        } else {
            py pyVar2 = this.b;
            int i4 = pyVar2.q;
            max = Math.max(pyVar2.p, i);
            if (i4 > 0) {
                max = Math.min(i4, i);
            }
            if (max == i) {
                return i;
            }
        }
        return max;
    }

    public long j() {
        if (this.e.j) {
            return r0.g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(ay ayVar, ay ayVar2, int i) {
        z40 h = h(ayVar);
        z40 h2 = h(ayVar2);
        if (h.j && h2.j) {
            int c = ayVar.c() + h.g;
            int c2 = h2.g - ayVar2.c();
            int i2 = c2 - c;
            va0 va0Var = this.e;
            if (!va0Var.j && this.d == 3) {
                int i3 = this.f140a;
                if (i3 == 0) {
                    va0Var.d(g(i2, i));
                } else if (i3 == 1) {
                    va0Var.d(Math.min(g(va0Var.m, i), i2));
                } else if (i3 == 2) {
                    py pyVar = this.b;
                    py pyVar2 = pyVar.I;
                    if (pyVar2 != null) {
                        if ((i == 0 ? pyVar2.d : pyVar2.e).e.j) {
                            va0Var.d(g((int) ((r6.g * (i == 0 ? pyVar.o : pyVar.r)) + 0.5f), i));
                        }
                    }
                } else if (i3 == 3) {
                    py pyVar3 = this.b;
                    ew1 ew1Var = pyVar3.d;
                    int i4 = ew1Var.d;
                    ew1 ew1Var2 = pyVar3.e;
                    if (i4 != 3 || ew1Var.f140a != 3 || ew1Var2.d != 3 || ew1Var2.f140a != 3) {
                        if (i == 0) {
                            ew1Var = ew1Var2;
                        }
                        if (ew1Var.e.j) {
                            float f = pyVar3.L;
                            va0Var.d(i == 1 ? (int) ((r6.g / f) + 0.5f) : (int) ((f * r6.g) + 0.5f));
                        }
                    }
                }
            }
            if (va0Var.j) {
                int i5 = va0Var.g;
                z40 z40Var = this.i;
                z40 z40Var2 = this.h;
                if (i5 == i2) {
                    z40Var2.d(c);
                    z40Var.d(c2);
                    return;
                }
                py pyVar4 = this.b;
                float f2 = i == 0 ? pyVar4.S : pyVar4.T;
                if (h == h2) {
                    c = h.g;
                    c2 = h2.g;
                    f2 = 0.5f;
                }
                z40Var2.d((int) ((((c2 - c) - i5) * f2) + c + 0.5f));
                z40Var.d(z40Var2.g + va0Var.g);
            }
        }
    }
}
