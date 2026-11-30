package a;

/* loaded from: classes.dex */
public class li1 extends f implements n00 {
    public final kz f;

    public li1(kz kzVar, c00 c00Var) {
        super(c00Var, true);
        this.f = kzVar;
    }

    @Override // a.uw0
    public final boolean H() {
        return true;
    }

    @Override // a.n00
    public final n00 f() {
        kz kzVar = this.f;
        if (kzVar instanceof n00) {
            return (n00) kzVar;
        }
        return null;
    }

    @Override // a.uw0
    public void m(Object obj) {
        xk1.l1(xk1.A0(this.f), q30.k1(obj), null);
    }

    @Override // a.uw0
    public void n(Object obj) {
        this.f.j(q30.k1(obj));
    }
}
