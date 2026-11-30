package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final class ed extends om1 implements as0 {
    public final /* synthetic */ ActivityOplusORMS g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(ActivityOplusORMS activityOplusORMS, kz kzVar) {
        super(2, kzVar);
        this.g = activityOplusORMS;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ed(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        nv1.Y(">_<!", 0);
        ta1 ta1Var = this.g.g;
        if (ta1Var != null) {
            ta1Var.a();
            return ur1.f627a;
        }
        xk1.C1("progressBarDialog");
        throw null;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ed edVar = (ed) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        edVar.e(ur1Var);
        return ur1Var;
    }
}
