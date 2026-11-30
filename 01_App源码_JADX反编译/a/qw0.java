package a;

/* loaded from: classes.dex */
public final class qw0 extends gu {
    public final uw0 k;

    public qw0(kz kzVar, uw0 uw0Var) {
        super(kzVar);
        this.k = uw0Var;
    }

    @Override // a.gu
    public final Throwable n(uw0 uw0Var) {
        Throwable c;
        Object C = this.k.C();
        return (!(C instanceof sw0) || (c = ((sw0) C).c()) == null) ? C instanceof ix ? ((ix) C).f263a : uw0Var.w() : c;
    }

    @Override // a.gu
    public final String u() {
        return "AwaitContinuation";
    }
}
