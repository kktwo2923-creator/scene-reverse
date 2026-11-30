package a;

import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class hp0 extends om1 implements as0 {
    public final /* synthetic */ pp0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.g = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hp0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        String m = this.g.m(R.string.schedule_cloud_get_failure);
        xk1.z(m, "getString(R.string.schedule_cloud_get_failure)");
        nv1.Y(m, 0);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        hp0 hp0Var = (hp0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        hp0Var.e(ur1Var);
        return ur1Var;
    }
}
