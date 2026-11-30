package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class a3 extends lz {
    public c3 f;
    public Object g;
    public Object h;
    public Serializable i;
    public Serializable j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ c3 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(c3 c3Var, kz kzVar) {
        super(kzVar);
        this.m = c3Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.a(null, this);
    }
}
