package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;

/* loaded from: classes.dex */
public final class ic extends om1 implements as0 {
    public final /* synthetic */ String g;
    public final /* synthetic */ ActivityMiuiCloudProfile h;
    public final /* synthetic */ v80 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(String str, ActivityMiuiCloudProfile activityMiuiCloudProfile, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.g = str;
        this.h = activityMiuiCloudProfile;
        this.i = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ic(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        vw0 vw0Var;
        vw0 vw0Var2;
        ur1 ur1Var = ur1.f627a;
        ActivityMiuiCloudProfile activityMiuiCloudProfile = this.h;
        xk1.B1(obj);
        try {
            jw0 jw0Var = new jw0(this.g);
            if (!xk1.g(activityMiuiCloudProfile.t, activityMiuiCloudProfile.r) ? !((vw0Var = activityMiuiCloudProfile.o) == null || !vw0Var.d(jw0Var, "common_config")) : !((vw0Var2 = activityMiuiCloudProfile.o) == null || !vw0Var2.d(jw0Var, "booster_config"))) {
                fq fqVar = Scene.e;
                nv1.Y(">_<!", 0);
            } else {
                fq fqVar2 = Scene.e;
                String string = activityMiuiCloudProfile.getString(R.string.miui_ok_need_reboot);
                xk1.z(string, "getString(R.string.miui_ok_need_reboot)");
                nv1.Y(string, 0);
                activityMiuiCloudProfile.p();
            }
            this.i.a();
            return ur1Var;
        } catch (Exception unused) {
            fq fqVar3 = Scene.e;
            String string2 = activityMiuiCloudProfile.getString(R.string.miui_format_error);
            xk1.z(string2, "getString(R.string.miui_format_error)");
            nv1.Y(string2, 0);
            return ur1Var;
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ic) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
