package a;

/* loaded from: classes.dex */
public final class gx0 extends lz {
    public /* synthetic */ Object f;
    public final /* synthetic */ lx0 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx0(lx0 lx0Var, kz kzVar) {
        super(kzVar);
        this.g = lx0Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.b(null, this);
    }
}
