package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityInstaller;

/* loaded from: classes.dex */
public final class qb extends om1 implements as0 {
    public final /* synthetic */ ActivityInstaller g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(ActivityInstaller activityInstaller, kz kzVar) {
        super(2, kzVar);
        this.g = activityInstaller;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qb(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        ActivityInstaller activityInstaller = this.g;
        String string = activityInstaller.getString(R.string.installer_copy_failed);
        xk1.z(string, "getString(R.string.installer_copy_failed)");
        nv1.Y(string, 0);
        activityInstaller.finish();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        qb qbVar = (qb) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        qbVar.e(ur1Var);
        return ur1Var;
    }
}
