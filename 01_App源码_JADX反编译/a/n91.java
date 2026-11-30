package a;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class n91 extends pq {
    public el1[] f;
    public el1[] g;
    public int h;
    public m91 i;

    @Override // a.pq
    public final el1 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            el1[] el1VarArr = this.f;
            el1 el1Var = el1VarArr[i2];
            if (!zArr[el1Var.b]) {
                m91 m91Var = this.i;
                m91Var.c = el1Var;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = m91Var.c.h[i3];
                        if (f <= 0.0f) {
                            if (f < 0.0f) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    el1 el1Var2 = el1VarArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = el1Var2.h[i3];
                            float f3 = m91Var.c.h[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 >= f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // a.pq
    public final void h(pq pqVar, boolean z) {
        el1 el1Var = pqVar.f469a;
        if (el1Var == null) {
            return;
        }
        oq oqVar = pqVar.d;
        int k = oqVar.k();
        for (int i = 0; i < k; i++) {
            el1 f = oqVar.f(i);
            float a2 = oqVar.a(i);
            m91 m91Var = this.i;
            m91Var.c = f;
            boolean z2 = f.f133a;
            float[] fArr = el1Var.h;
            if (z2) {
                boolean z3 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = m91Var.c.h;
                    float f2 = (fArr[i2] * a2) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        m91Var.c.h[i2] = 0.0f;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    m91Var.d.j(m91Var.c);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * a2;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        m91Var.c.h[i3] = f4;
                    } else {
                        m91Var.c.h[i3] = 0.0f;
                    }
                }
                i(f);
            }
            this.b = (pqVar.b * a2) + this.b;
        }
        j(el1Var);
    }

    public final void i(el1 el1Var) {
        int i;
        int i2 = this.h + 1;
        el1[] el1VarArr = this.f;
        if (i2 > el1VarArr.length) {
            el1[] el1VarArr2 = (el1[]) Arrays.copyOf(el1VarArr, el1VarArr.length * 2);
            this.f = el1VarArr2;
            this.g = (el1[]) Arrays.copyOf(el1VarArr2, el1VarArr2.length * 2);
        }
        el1[] el1VarArr3 = this.f;
        int i3 = this.h;
        el1VarArr3[i3] = el1Var;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && el1VarArr3[i3].b > el1Var.b) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                i = this.h;
                if (i6 >= i) {
                    break;
                }
                this.g[i6] = this.f[i6];
                i6++;
            }
            Arrays.sort(this.g, 0, i, new l91(i5, this));
            while (i5 < this.h) {
                this.f[i5] = this.g[i5];
                i5++;
            }
        }
        el1Var.f133a = true;
        el1Var.a(this);
    }

    public final void j(el1 el1Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == el1Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        el1Var.f133a = false;
                        return;
                    } else {
                        el1[] el1VarArr = this.f;
                        int i3 = i + 1;
                        el1VarArr[i] = el1VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // a.pq
    public final String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            el1 el1Var = this.f[i];
            m91 m91Var = this.i;
            m91Var.c = el1Var;
            str = str + m91Var + " ";
        }
        return str;
    }
}
