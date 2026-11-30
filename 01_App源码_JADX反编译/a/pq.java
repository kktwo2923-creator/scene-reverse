package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class pq {
    public oq d;

    /* renamed from: a, reason: collision with root package name */
    public el1 f469a = null;
    public float b = 0.0f;
    public ArrayList c = new ArrayList();
    public boolean e = false;

    public pq(hm1 hm1Var) {
        this.d = new lq(this, hm1Var);
    }

    public final void a(yy0 yy0Var, int i) {
        this.d.c(yy0Var.i(i), 1.0f);
        this.d.c(yy0Var.i(i), -1.0f);
    }

    public final void b(el1 el1Var, el1 el1Var2, el1 el1Var3, int i) {
        boolean z;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            } else {
                z = false;
            }
            this.b = i;
            if (z) {
                this.d.c(el1Var, 1.0f);
                this.d.c(el1Var2, -1.0f);
                this.d.c(el1Var3, -1.0f);
                return;
            }
        }
        this.d.c(el1Var, -1.0f);
        this.d.c(el1Var2, 1.0f);
        this.d.c(el1Var3, 1.0f);
    }

    public final void c(el1 el1Var, el1 el1Var2, el1 el1Var3, int i) {
        boolean z;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            } else {
                z = false;
            }
            this.b = i;
            if (z) {
                this.d.c(el1Var, 1.0f);
                this.d.c(el1Var2, -1.0f);
                this.d.c(el1Var3, 1.0f);
                return;
            }
        }
        this.d.c(el1Var, -1.0f);
        this.d.c(el1Var2, 1.0f);
        this.d.c(el1Var3, -1.0f);
    }

    public el1 d(boolean[] zArr) {
        return e(zArr, null);
    }

    public final el1 e(boolean[] zArr, el1 el1Var) {
        int i;
        int k = this.d.k();
        el1 el1Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < k; i2++) {
            float a2 = this.d.a(i2);
            if (a2 < 0.0f) {
                el1 f2 = this.d.f(i2);
                if ((zArr == null || !zArr[f2.b]) && f2 != el1Var && (((i = f2.l) == 3 || i == 4) && a2 < f)) {
                    f = a2;
                    el1Var2 = f2;
                }
            }
        }
        return el1Var2;
    }

    public final void f(el1 el1Var) {
        el1 el1Var2 = this.f469a;
        if (el1Var2 != null) {
            this.d.c(el1Var2, -1.0f);
            this.f469a = null;
        }
        float h = this.d.h(el1Var, true) * (-1.0f);
        this.f469a = el1Var;
        if (h == 1.0f) {
            return;
        }
        this.b /= h;
        this.d.g(h);
    }

    public final void g(el1 el1Var, boolean z) {
        if (el1Var.f) {
            float i = this.d.i(el1Var);
            this.b = (el1Var.e * i) + this.b;
            this.d.h(el1Var, z);
            if (z) {
                el1Var.b(this);
            }
        }
    }

    public void h(pq pqVar, boolean z) {
        float b = this.d.b(pqVar, z);
        this.b = (pqVar.b * b) + this.b;
        if (z) {
            pqVar.f469a.b(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String e = wk1.e(this.f469a == null ? "0" : "" + this.f469a, " = ");
        if (this.b != 0.0f) {
            e = e + this.b;
            z = true;
        } else {
            z = false;
        }
        int k = this.d.k();
        for (int i = 0; i < k; i++) {
            el1 f = this.d.f(i);
            if (f != null) {
                float a2 = this.d.a(i);
                if (a2 != 0.0f) {
                    String el1Var = f.toString();
                    if (!z) {
                        if (a2 < 0.0f) {
                            e = wk1.e(e, "- ");
                            a2 *= -1.0f;
                        }
                        e = a2 == 1.0f ? wk1.e(e, el1Var) : e + a2 + " " + el1Var;
                        z = true;
                    } else if (a2 > 0.0f) {
                        e = wk1.e(e, " + ");
                        if (a2 == 1.0f) {
                        }
                        z = true;
                    } else {
                        e = wk1.e(e, " - ");
                        a2 *= -1.0f;
                        if (a2 == 1.0f) {
                        }
                        z = true;
                    }
                }
            }
        }
        return !z ? wk1.e(e, "0.0") : e;
    }
}
