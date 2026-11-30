package a;

/* loaded from: classes.dex */
public final class rw0 extends pw0 {
    public final uw0 g;
    public final sw0 h;
    public final vv i;
    public final Object j;

    public rw0(uw0 uw0Var, sw0 sw0Var, vv vvVar, Object obj) {
        this.g = uw0Var;
        this.h = sw0Var;
        this.i = vvVar;
        this.j = obj;
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        o((Throwable) obj);
        return ur1.f627a;
    }

    @Override // a.pw0
    public final void o(Throwable th) {
        uw0 uw0Var = this.g;
        uw0Var.getClass();
        vv K = uw0.K(this.i);
        sw0 sw0Var = this.h;
        Object obj = this.j;
        if (K != null) {
            while (q30.y0(K.g, false, new rw0(uw0Var, sw0Var, K, obj), 1) == e51.c) {
                K = uw0.K(K);
                if (K == null) {
                }
            }
            return;
        }
        uw0Var.m(uw0Var.v(sw0Var, obj));
    }
}
