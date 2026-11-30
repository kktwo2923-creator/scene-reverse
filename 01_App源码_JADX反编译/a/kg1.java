package a;

import com.omarea.Scene;

/* loaded from: classes.dex */
public final class kg1 extends om1 implements as0 {
    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new kg1(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        nv1.E().edit().putString("su_alias7", q30.m0(true)).apply();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        kg1 kg1Var = (kg1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        kg1Var.e(ur1Var);
        return ur1Var;
    }
}
