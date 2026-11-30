package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u3 extends om1 implements as0 {
    public final /* synthetic */ nj g;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(nj njVar, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.g = njVar;
        this.h = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new u3(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        nj njVar = this.g;
        njVar.getClass();
        ArrayList arrayList = this.h;
        xk1.A(arrayList, "list");
        ArrayList arrayList2 = njVar.d;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        String str = njVar.f;
        xk1.A(str, "text");
        njVar.f = str;
        njVar.h = njVar.a(str, arrayList2);
        njVar.notifyDataSetChanged();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        u3 u3Var = (u3) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        u3Var.e(ur1Var);
        return ur1Var;
    }
}
