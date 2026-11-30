package a;

/* loaded from: classes.dex */
public final class l20 extends lz {
    public /* synthetic */ Object f;
    public final /* synthetic */ f30 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l20(f30 f30Var, kz kzVar) {
        super(kzVar);
        this.g = f30Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.y(0, null, this);
    }
}
