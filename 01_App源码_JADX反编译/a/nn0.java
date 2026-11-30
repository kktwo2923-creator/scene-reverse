package a;

/* loaded from: classes.dex */
public final class nn0 extends om1 implements as0 {
    public final /* synthetic */ do0 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn0(do0 do0Var, int i, kz kzVar) {
        super(2, kzVar);
        this.g = do0Var;
        this.h = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new nn0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str;
        xk1.B1(obj);
        do0 do0Var = this.g;
        mk1 mk1Var = new mk1(do0Var.M());
        sm1 sm1Var = (sm1) do0Var.N0.a();
        if (((String) sm1Var.i.a()) != null) {
            String str2 = ((String) sm1Var.i.a()) + " " + this.h;
            xk1.A(str2, "shell");
            f30 f30Var = f30.f142a;
            str = f30.m(str2);
        } else {
            str = "Fail!";
        }
        return mk1Var.a(str, false);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((nn0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
