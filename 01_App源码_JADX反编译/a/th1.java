package a;

/* loaded from: classes.dex */
public final class th1 extends lz {
    public /* synthetic */ Object f;
    public final /* synthetic */ xg1 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(xg1 xg1Var, kz kzVar) {
        super(kzVar);
        this.g = xg1Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.r(null, this);
    }
}
