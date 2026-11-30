package a;

/* loaded from: classes.dex */
public final class op1 extends li1 implements Runnable {
    public final long g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public op1(long j, pp1 pp1Var) {
        super(pp1Var, r0);
        c00 c00Var = pp1Var.d;
        xk1.x(c00Var);
        this.g = j;
    }

    @Override // a.f, a.uw0
    public final String J() {
        return super.J() + "(timeMillis=" + this.g + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        q30.T(this.e);
        p(new np1("Timed out waiting for " + this.g + " ms", this));
    }
}
