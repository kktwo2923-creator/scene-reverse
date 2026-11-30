package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityApplications;

/* loaded from: classes.dex */
public final class h5 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ ActivityApplications h;
    public final /* synthetic */ ActivityApplications i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(v80 v80Var, ActivityApplications activityApplications, ActivityApplications activityApplications2, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = activityApplications;
        this.i = activityApplications2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new h5(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        int i = w80.f674a;
        String string = this.i.getString(R.string.apps_batch_uninstall_no_sync);
        xk1.z(string, "getString(R.string.apps_batch_uninstall_no_sync)");
        return nv1.H(this.h, string, null);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((h5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
