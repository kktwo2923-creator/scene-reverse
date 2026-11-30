package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hh1 extends lz {
    public kh1 f;
    public ArrayList g;
    public ArrayList h;
    public /* synthetic */ Object i;
    public final /* synthetic */ kh1 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(kh1 kh1Var, kz kzVar) {
        super(kzVar);
        this.j = kh1Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.j.f(this);
    }
}
