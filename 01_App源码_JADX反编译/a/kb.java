package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityInstaller;

/* loaded from: classes.dex */
public final class kb extends om1 implements as0 {
    public final /* synthetic */ String g;
    public final /* synthetic */ ActivityInstaller h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(String str, ActivityInstaller activityInstaller, kz kzVar) {
        super(2, kzVar);
        this.g = str;
        this.h = activityInstaller;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new kb(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityInstaller activityInstaller = this.h;
        String str = this.g;
        if (str == null || str.length() == 0) {
            ActivityInstaller.a(activityInstaller);
        } else {
            fq fqVar = Scene.e;
            nv1.Y(str, 0);
            activityInstaller.finish();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        kb kbVar = (kb) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        kbVar.e(ur1Var);
        return ur1Var;
    }
}
