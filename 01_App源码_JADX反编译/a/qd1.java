package a;

/* loaded from: classes.dex */
public final class qd1 extends tx0 implements lr0 {
    public final /* synthetic */ sd1 d;
    public final /* synthetic */ CharSequence e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd1(sd1 sd1Var, CharSequence charSequence, int i) {
        super(0);
        this.d = sd1Var;
        this.e = charSequence;
        this.f = i;
    }

    @Override // a.lr0
    public final Object b() {
        return this.d.a(this.f, this.e);
    }
}
