package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x01 extends om1 implements as0 {
    public /* synthetic */ Object g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ sn i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x01(ArrayList arrayList, sn snVar, kz kzVar) {
        super(2, kzVar);
        this.h = arrayList;
        this.i = snVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        x01 x01Var = new x01(this.h, this.i, kzVar);
        x01Var.g = obj;
        return x01Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        return q30.d((l00) this.g, null, new w01(this.h, this.i, null), 3);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((x01) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
