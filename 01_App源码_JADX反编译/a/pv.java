package a;

import com.omarea.Scene;

/* loaded from: classes.dex */
public final class pv extends om1 implements as0 {
    public final /* synthetic */ rv g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(rv rvVar, kz kzVar) {
        super(2, kzVar);
        this.g = rvVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pv(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        String m0 = q30.m0(false);
        fq fqVar = Scene.e;
        nv1.P("su_alias7", m0);
        this.g.b.run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pv pvVar = (pv) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        pvVar.e(ur1Var);
        return ur1Var;
    }
}
