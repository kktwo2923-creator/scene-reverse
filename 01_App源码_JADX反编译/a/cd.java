package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final class cd extends om1 implements as0 {
    public final /* synthetic */ ActivityOplusORMS g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(ActivityOplusORMS activityOplusORMS, String str, kz kzVar) {
        super(2, kzVar);
        this.g = activityOplusORMS;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new cd(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityOplusORMS.i;
        ActivityOplusORMS activityOplusORMS = this.g;
        activityOplusORMS.q().setText(this.h);
        fq fqVar = Scene.e;
        nv1.Y("OK, ^_^", 0);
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
        cd cdVar = (cd) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        cdVar.e(ur1Var);
        return ur1Var;
    }
}
