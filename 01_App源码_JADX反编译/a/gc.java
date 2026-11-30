package a;

import com.omarea.vtools.activities.ActivityMiuiCloudProfile;

/* loaded from: classes.dex */
public final class gc extends om1 implements as0 {
    public final /* synthetic */ ActivityMiuiCloudProfile g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(ActivityMiuiCloudProfile activityMiuiCloudProfile, kz kzVar) {
        super(2, kzVar);
        this.g = activityMiuiCloudProfile;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new gc(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        mz.j(this.g.l);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        gc gcVar = (gc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        gcVar.e(ur1Var);
        return ur1Var;
    }
}
