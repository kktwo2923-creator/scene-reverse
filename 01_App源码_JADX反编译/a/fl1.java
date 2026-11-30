package a;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class fl1 implements oq {

    /* renamed from: a, reason: collision with root package name */
    public int f156a = 16;
    public final int[] b = new int[16];
    public int[] c = new int[16];
    public int[] d = new int[16];
    public float[] e = new float[16];
    public int[] f = new int[16];
    public int[] g = new int[16];
    public int h = 0;
    public int i = -1;
    public final pq j;
    public final hm1 k;

    public fl1(pq pqVar, hm1 hm1Var) {
        this.j = pqVar;
        this.k = hm1Var;
        clear();
    }

    @Override // a.oq
    public final float a(int i) {
        int i2 = this.h;
        int i3 = this.i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.e[i3];
            }
            i3 = this.g[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // a.oq
    public final float b(pq pqVar, boolean z) {
        float i = i(pqVar.f469a);
        h(pqVar.f469a, z);
        fl1 fl1Var = (fl1) pqVar.d;
        int i2 = fl1Var.h;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = fl1Var.d[i4];
            if (i5 != -1) {
                e(((el1[]) this.k.f)[i5], fl1Var.e[i4] * i, z);
                i3++;
            }
            i4++;
        }
        return i;
    }

    @Override // a.oq
    public final void c(el1 el1Var, float f) {
        if (f > -0.001f && f < 0.001f) {
            h(el1Var, true);
            return;
        }
        int i = 0;
        if (this.h == 0) {
            m(0, el1Var, f);
            l(el1Var, 0);
            this.i = 0;
            return;
        }
        int n = n(el1Var);
        if (n != -1) {
            this.e[n] = f;
            return;
        }
        int i2 = this.h + 1;
        int i3 = this.f156a;
        if (i2 >= i3) {
            int i4 = i3 * 2;
            this.d = Arrays.copyOf(this.d, i4);
            this.e = Arrays.copyOf(this.e, i4);
            this.f = Arrays.copyOf(this.f, i4);
            this.g = Arrays.copyOf(this.g, i4);
            this.c = Arrays.copyOf(this.c, i4);
            for (int i5 = this.f156a; i5 < i4; i5++) {
                this.d[i5] = -1;
                this.c[i5] = -1;
            }
            this.f156a = i4;
        }
        int i6 = this.h;
        int i7 = this.i;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.d[i7];
            int i11 = el1Var.b;
            if (i10 == i11) {
                this.e[i7] = f;
                return;
            }
            if (i10 < i11) {
                i8 = i7;
            }
            i7 = this.g[i7];
            if (i7 == -1) {
                break;
            }
        }
        while (true) {
            if (i >= this.f156a) {
                i = -1;
                break;
            } else if (this.d[i] == -1) {
                break;
            } else {
                i++;
            }
        }
        m(i, el1Var, f);
        if (i8 != -1) {
            this.f[i] = i8;
            int[] iArr = this.g;
            iArr[i] = iArr[i8];
            iArr[i8] = i;
        } else {
            this.f[i] = -1;
            if (this.h > 0) {
                this.g[i] = this.i;
                this.i = i;
            } else {
                this.g[i] = -1;
            }
        }
        int i12 = this.g[i];
        if (i12 != -1) {
            this.f[i12] = i;
        }
        l(el1Var, i);
    }

    @Override // a.oq
    public final void clear() {
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            el1 f = f(i2);
            if (f != null) {
                f.b(this.j);
            }
        }
        for (int i3 = 0; i3 < this.f156a; i3++) {
            this.d[i3] = -1;
            this.c[i3] = -1;
        }
        for (int i4 = 0; i4 < 16; i4++) {
            this.b[i4] = -1;
        }
        this.h = 0;
        this.i = -1;
    }

    @Override // a.oq
    public final boolean d(el1 el1Var) {
        return n(el1Var) != -1;
    }

    @Override // a.oq
    public final void e(el1 el1Var, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int n = n(el1Var);
            if (n == -1) {
                c(el1Var, f);
                return;
            }
            float[] fArr = this.e;
            float f2 = fArr[n] + f;
            fArr[n] = f2;
            if (f2 <= -0.001f || f2 >= 0.001f) {
                return;
            }
            fArr[n] = 0.0f;
            h(el1Var, z);
        }
    }

    @Override // a.oq
    public final el1 f(int i) {
        int i2 = this.h;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return ((el1[]) this.k.f)[this.d[i3]];
            }
            i3 = this.g[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // a.oq
    public final void g(float f) {
        int i = this.h;
        int i2 = this.i;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.e;
            fArr[i2] = fArr[i2] / f;
            i2 = this.g[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // a.oq
    public final float h(el1 el1Var, boolean z) {
        int[] iArr;
        int i;
        int n = n(el1Var);
        if (n == -1) {
            return 0.0f;
        }
        int i2 = el1Var.b;
        int i3 = i2 % 16;
        int[] iArr2 = this.b;
        int i4 = iArr2[i3];
        if (i4 != -1) {
            if (this.d[i4] == i2) {
                int[] iArr3 = this.c;
                iArr2[i3] = iArr3[i4];
                iArr3[i4] = -1;
            } else {
                while (true) {
                    iArr = this.c;
                    i = iArr[i4];
                    if (i == -1 || this.d[i] == i2) {
                        break;
                    }
                    i4 = i;
                }
                if (i != -1 && this.d[i] == i2) {
                    iArr[i4] = iArr[i];
                    iArr[i] = -1;
                }
            }
        }
        float f = this.e[n];
        if (this.i == n) {
            this.i = this.g[n];
        }
        this.d[n] = -1;
        int[] iArr4 = this.f;
        int i5 = iArr4[n];
        if (i5 != -1) {
            int[] iArr5 = this.g;
            iArr5[i5] = iArr5[n];
        }
        int i6 = this.g[n];
        if (i6 != -1) {
            iArr4[i6] = iArr4[n];
        }
        this.h--;
        el1Var.k--;
        if (z) {
            el1Var.b(this.j);
        }
        return f;
    }

    @Override // a.oq
    public final float i(el1 el1Var) {
        int n = n(el1Var);
        if (n != -1) {
            return this.e[n];
        }
        return 0.0f;
    }

    @Override // a.oq
    public final void j() {
        int i = this.h;
        int i2 = this.i;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.e;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.g[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // a.oq
    public final int k() {
        return this.h;
    }

    public final void l(el1 el1Var, int i) {
        int[] iArr;
        int i2 = el1Var.b % 16;
        int[] iArr2 = this.b;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.c;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.c[i] = -1;
    }

    public final void m(int i, el1 el1Var, float f) {
        this.d[i] = el1Var.b;
        this.e[i] = f;
        this.f[i] = -1;
        this.g[i] = -1;
        el1Var.a(this.j);
        el1Var.k++;
        this.h++;
    }

    public final int n(el1 el1Var) {
        if (this.h == 0) {
            return -1;
        }
        int i = el1Var.b;
        int i2 = this.b[i % 16];
        if (i2 == -1) {
            return -1;
        }
        if (this.d[i2] == i) {
            return i2;
        }
        do {
            i2 = this.c[i2];
            if (i2 == -1) {
                break;
            }
        } while (this.d[i2] != i);
        if (i2 != -1 && this.d[i2] == i) {
            return i2;
        }
        return -1;
    }

    public final String toString() {
        String str = hashCode() + " { ";
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            el1 f = f(i2);
            if (f != null) {
                String str2 = str + f + " = " + a(i2) + " ";
                int n = n(f);
                String e = wk1.e(str2, "[p: ");
                int i3 = this.f[n];
                hm1 hm1Var = this.k;
                String e2 = wk1.e(i3 != -1 ? e + ((el1[]) hm1Var.f)[this.d[this.f[n]]] : wk1.e(e, "none"), ", n: ");
                str = wk1.e(this.g[n] != -1 ? e2 + ((el1[]) hm1Var.f)[this.d[this.g[n]]] : wk1.e(e2, "none"), "]");
            }
        }
        return wk1.e(str, " }");
    }
}
