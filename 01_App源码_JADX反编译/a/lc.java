package a;

import com.omarea.vtools.activities.ActivityModuleDetail;

/* loaded from: classes.dex */
public final class lc extends om1 implements as0 {
    public final /* synthetic */ ActivityModuleDetail g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(ActivityModuleDetail activityModuleDetail, kz kzVar) {
        super(2, kzVar);
        this.g = activityModuleDetail;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new lc(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.finishAfterTransition();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        lc lcVar = (lc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        lcVar.e(ur1Var);
        return ur1Var;
    }
}
