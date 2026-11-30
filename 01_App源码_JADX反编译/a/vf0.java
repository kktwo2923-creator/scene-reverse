package a;

/* loaded from: classes.dex */
public final class vf0 {

    /* renamed from: a, reason: collision with root package name */
    public final tf0 f645a;
    public final wf0 b;
    public final String c;
    public final uf0 d;
    public final sf0 e;
    public final String f;
    public final long g;
    public final long h;
    public final long i;

    public vf0(tf0 tf0Var, wf0 wf0Var, String str, uf0 uf0Var, sf0 sf0Var, String str2, long j, long j2, long j3) {
        this.f645a = tf0Var;
        this.b = wf0Var;
        this.c = str;
        this.d = uf0Var;
        this.e = sf0Var;
        this.f = str2;
        this.g = j;
        this.h = j2;
        this.i = j3;
    }

    public final float a() {
        long j = this.g;
        if (j > 0) {
            return this.h / j;
        }
        return 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vf0)) {
            return false;
        }
        vf0 vf0Var = (vf0) obj;
        return this.f645a == vf0Var.f645a && this.b == vf0Var.b && xk1.g(this.c, vf0Var.c) && this.d == vf0Var.d && this.e == vf0Var.e && xk1.g(this.f, vf0Var.f) && this.g == vf0Var.g && this.h == vf0Var.h && this.i == vf0Var.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + ((Long.hashCode(this.h) + ((Long.hashCode(this.g) + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.f645a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "FastShareStatus(mode=" + this.f645a + ", transport=" + this.b + ", projectId=" + this.c + ", phase=" + this.d + ", exit=" + this.e + ", err=" + this.f + ", totalSize=" + this.g + ", transSize=" + this.h + ", speed=" + this.i + ")";
    }
}
