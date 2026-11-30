package a;

/* loaded from: classes.dex */
public final class od1 extends lz {
    public /* synthetic */ Object f;
    public final /* synthetic */ pd1 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od1(pd1 pd1Var, kz kzVar) {
        super(kzVar);
        this.g = pd1Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.a(null, this);
    }
}
