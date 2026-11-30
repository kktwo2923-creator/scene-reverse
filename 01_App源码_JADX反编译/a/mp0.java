package a;

import com.omarea.Scene;

/* loaded from: classes.dex */
public final class mp0 extends om1 implements as0 {
    public final /* synthetic */ ph1 g;
    public final /* synthetic */ pp0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(ph1 ph1Var, pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.g = ph1Var;
        this.h = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new mp0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        String F = nv1.F("CLOUD_PROFILE_BRANCH", null);
        if (F == null) {
            F = "normal";
        }
        long o = this.g.o(F);
        if (o > 0 && o != nv1.E().getLong("CLOUD_PROFILE_VERSION", 0L)) {
            boolean z = !nv1.E().getBoolean("dynamic_control", false);
            ex0[] ex0VarArr = pp0.x0;
            this.h.a0(F, z);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        mp0 mp0Var = (mp0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        mp0Var.e(ur1Var);
        return ur1Var;
    }
}
