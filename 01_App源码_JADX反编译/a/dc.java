package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;

/* loaded from: classes.dex */
public final class dc extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ ed1 h;
    public final /* synthetic */ ed1 i;
    public final /* synthetic */ ActivityMiuiCloudProfile j;
    public final /* synthetic */ String k;
    public final /* synthetic */ ed1 l;
    public final /* synthetic */ zc1 m;
    public final /* synthetic */ lr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(v80 v80Var, ed1 ed1Var, ed1 ed1Var2, ActivityMiuiCloudProfile activityMiuiCloudProfile, String str, ed1 ed1Var3, zc1 zc1Var, lr0 lr0Var, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = ed1Var;
        this.i = ed1Var2;
        this.j = activityMiuiCloudProfile;
        this.k = str;
        this.l = ed1Var3;
        this.m = zc1Var;
        this.n = lr0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new dc(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        vw0 vw0Var = (vw0) this.h.c;
        Object obj2 = this.i.c;
        ur1 ur1Var = ur1.f627a;
        ActivityMiuiCloudProfile activityMiuiCloudProfile = this.j;
        if (obj2 != null || vw0Var == null) {
            fq fqVar = Scene.e;
            String str = (String) obj2;
            if (str == null) {
                str = activityMiuiCloudProfile.getString(R.string.miui_format_error3);
                xk1.z(str, "getString(R.string.miui_format_error3)");
            }
            nv1.Y(str, 0);
            return ur1Var;
        }
        activityMiuiCloudProfile.o = vw0Var;
        activityMiuiCloudProfile.t = this.k;
        activityMiuiCloudProfile.x((String) this.l.c);
        if (this.m.c) {
            fq fqVar2 = Scene.e;
            String string = activityMiuiCloudProfile.getString(R.string.miui_format_error3);
            xk1.z(string, "getString(R.string.miui_format_error3)");
            nv1.Y(string, 0);
        }
        this.n.b();
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((dc) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
