package a;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class fk0 extends lz {
    public gk0 f;
    public StringBuilder g;
    public Iterator h;
    public Map.Entry i;
    public /* synthetic */ Object j;
    public final /* synthetic */ gk0 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk0(gk0 gk0Var, kz kzVar) {
        super(kzVar);
        this.k = gk0Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return gk0.a(this.k, this);
    }
}
