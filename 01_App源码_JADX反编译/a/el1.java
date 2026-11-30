package a;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class el1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f133a;
    public float e;
    public int l;
    public int b = -1;
    public int c = -1;
    public int d = 0;
    public boolean f = false;
    public final float[] g = new float[9];
    public final float[] h = new float[9];
    public pq[] i = new pq[16];
    public int j = 0;
    public int k = 0;

    public el1(int i) {
        this.l = i;
    }

    public final void a(pq pqVar) {
        int i = 0;
        while (true) {
            int i2 = this.j;
            if (i >= i2) {
                pq[] pqVarArr = this.i;
                if (i2 >= pqVarArr.length) {
                    this.i = (pq[]) Arrays.copyOf(pqVarArr, pqVarArr.length * 2);
                }
                pq[] pqVarArr2 = this.i;
                int i3 = this.j;
                pqVarArr2[i3] = pqVar;
                this.j = i3 + 1;
                return;
            }
            if (this.i[i] == pqVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(pq pqVar) {
        int i = this.j;
        int i2 = 0;
        while (i2 < i) {
            if (this.i[i2] == pqVar) {
                while (i2 < i - 1) {
                    pq[] pqVarArr = this.i;
                    int i3 = i2 + 1;
                    pqVarArr[i2] = pqVarArr[i3];
                    i2 = i3;
                }
                this.j--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.l = 5;
        this.d = 0;
        this.b = -1;
        this.c = -1;
        this.e = 0.0f;
        this.f = false;
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2] = null;
        }
        this.j = 0;
        this.k = 0;
        this.f133a = false;
        Arrays.fill(this.h, 0.0f);
    }

    public final void d(pq pqVar) {
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            this.i[i2].h(pqVar, false);
        }
        this.j = 0;
    }

    public final String toString() {
        return "" + this.b;
    }
}
