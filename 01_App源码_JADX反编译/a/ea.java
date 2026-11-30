package a;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ea extends om1 implements as0 {
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(List list, kz kzVar) {
        super(2, kzVar);
        this.g = list;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ea(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        mh1 mh1Var = new mh1();
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            mh1Var.m((String) it.next());
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ea eaVar = (ea) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        eaVar.e(ur1Var);
        return ur1Var;
    }
}
