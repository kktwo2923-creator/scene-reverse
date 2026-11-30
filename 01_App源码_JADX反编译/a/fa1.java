package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fa1 extends lz {
    public ArrayList f;
    public /* synthetic */ Object g;
    public final /* synthetic */ ga1 h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa1(ga1 ga1Var, kz kzVar) {
        super(kzVar);
        this.h = ga1Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.g(null, this);
    }
}
