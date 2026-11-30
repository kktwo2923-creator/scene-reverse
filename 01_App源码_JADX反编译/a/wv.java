package a;

/* loaded from: classes.dex */
public final class wv {

    /* renamed from: a, reason: collision with root package name */
    public long f691a = 0;
    public wv b;

    public final void a(int i) {
        if (i < 64) {
            this.f691a &= ~(1 << i);
            return;
        }
        wv wvVar = this.b;
        if (wvVar != null) {
            wvVar.a(i - 64);
        }
    }

    public final int b(int i) {
        wv wvVar = this.b;
        if (wvVar == null) {
            return i >= 64 ? Long.bitCount(this.f691a) : Long.bitCount(this.f691a & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.f691a & ((1 << i) - 1));
        }
        return Long.bitCount(this.f691a) + wvVar.b(i - 64);
    }

    public final void c() {
        if (this.b == null) {
            this.b = new wv();
        }
    }

    public final boolean d(int i) {
        if (i < 64) {
            return (this.f691a & (1 << i)) != 0;
        }
        c();
        return this.b.d(i - 64);
    }

    public final void e(int i, boolean z) {
        if (i >= 64) {
            c();
            this.b.e(i - 64, z);
            return;
        }
        long j = this.f691a;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.f691a = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            h(i);
        } else {
            a(i);
        }
        if (z2 || this.b != null) {
            c();
            this.b.e(0, z2);
        }
    }

    public final boolean f(int i) {
        if (i >= 64) {
            c();
            return this.b.f(i - 64);
        }
        long j = 1 << i;
        long j2 = this.f691a;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.f691a = j3;
        long j4 = j - 1;
        this.f691a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        wv wvVar = this.b;
        if (wvVar != null) {
            if (wvVar.d(0)) {
                h(63);
            }
            this.b.f(0);
        }
        return z;
    }

    public final void g() {
        this.f691a = 0L;
        wv wvVar = this.b;
        if (wvVar != null) {
            wvVar.g();
        }
    }

    public final void h(int i) {
        if (i < 64) {
            this.f691a |= 1 << i;
        } else {
            c();
            this.b.h(i - 64);
        }
    }

    public final String toString() {
        if (this.b == null) {
            return Long.toBinaryString(this.f691a);
        }
        return this.b.toString() + "xx" + Long.toBinaryString(this.f691a);
    }
}
