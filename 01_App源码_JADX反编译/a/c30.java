package a;

/* loaded from: classes.dex */
public final class c30 extends lz {
    public f30 f;
    public String g;
    public /* synthetic */ Object h;
    public final /* synthetic */ f30 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(f30 f30Var, kz kzVar) {
        super(kzVar);
        this.i = f30Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return this.i.R(null, this);
    }
}
