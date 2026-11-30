package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final class dd extends om1 implements as0 {
    public final /* synthetic */ ActivityOplusORMS g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(ActivityOplusORMS activityOplusORMS, kz kzVar) {
        super(2, kzVar);
        this.g = activityOplusORMS;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new dd(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        ActivityOplusORMS activityOplusORMS = this.g;
        String string = activityOplusORMS.getString(R.string.orms_no_change);
        xk1.z(string, "getString(R.string.orms_no_change)");
        nv1.Y(string, 0);
        ta1 ta1Var = activityOplusORMS.g;
        if (ta1Var != null) {
            ta1Var.a();
            return ur1.f627a;
        }
        xk1.C1("progressBarDialog");
        throw null;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        dd ddVar = (dd) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ddVar.e(ur1Var);
        return ur1Var;
    }
}
