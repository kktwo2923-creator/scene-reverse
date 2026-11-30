package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityInstaller;

/* loaded from: classes.dex */
public final class pb extends om1 implements as0 {
    public final /* synthetic */ jb g;
    public final /* synthetic */ ActivityInstaller h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(jb jbVar, ActivityInstaller activityInstaller, kz kzVar) {
        super(2, kzVar);
        this.g = jbVar;
        this.h = activityInstaller;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pb(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        String message = this.g.getMessage();
        ActivityInstaller activityInstaller = this.h;
        if (message == null) {
            message = activityInstaller.getString(R.string.installer_copy_failed);
            xk1.z(message, "getString(R.string.installer_copy_failed)");
        }
        nv1.Y(message, 0);
        activityInstaller.finish();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pb pbVar = (pb) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        pbVar.e(ur1Var);
        return ur1Var;
    }
}
