package a;

/* loaded from: classes.dex */
public final class df1 extends lz {
    public /* synthetic */ Object f;
    public final /* synthetic */ mz g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df1(mz mzVar, kz kzVar) {
        super(kzVar);
        this.g = mzVar;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.Z(null, null, null, this);
    }
}
