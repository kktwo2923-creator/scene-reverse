package a;

/* loaded from: classes.dex */
public final class nv extends lz {
    public rv f;
    public String g;
    public /* synthetic */ Object h;
    public final /* synthetic */ rv i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv(rv rvVar, kz kzVar) {
        super(kzVar);
        this.i = rvVar;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return this.i.a(this);
    }
}
