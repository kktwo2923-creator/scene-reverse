package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class w50 extends lz {
    public e60 f;
    public v80 g;
    public StringBuilder h;
    public Iterator i;
    public boolean j;
    public /* synthetic */ Object k;
    public final /* synthetic */ e60 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w50(e60 e60Var, kz kzVar) {
        super(kzVar);
        this.l = e60Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        return e60.c(this.l, false, this);
    }
}
