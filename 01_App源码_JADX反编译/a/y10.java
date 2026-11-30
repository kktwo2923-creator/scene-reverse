package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y10 extends lz {
    public ArrayList f;
    public /* synthetic */ Object g;
    public final /* synthetic */ f30 h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y10(f30 f30Var, kz kzVar) {
        super(kzVar);
        this.h = f30Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.n(this);
    }
}
