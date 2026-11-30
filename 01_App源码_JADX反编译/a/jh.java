package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityThreadsStat;

/* loaded from: classes.dex */
public final class jh extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ ActivityThreadsStat h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh(v80 v80Var, ActivityThreadsStat activityThreadsStat, boolean z, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = activityThreadsStat;
        this.i = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new jh(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        fq fqVar = Scene.e;
        String string = this.h.getString(this.i ? R.string.fps_export_success : R.string.fps_export_fail);
        xk1.z(string, "getString(\n             …                        )");
        nv1.Y(string, 0);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        jh jhVar = (jh) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        jhVar.e(ur1Var);
        return ur1Var;
    }
}
