package a;

import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class g9 extends om1 implements as0 {
    public final /* synthetic */ ActivityFpsSession g;
    public final /* synthetic */ long h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(ActivityFpsSession activityFpsSession, long j, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSession;
        this.h = j;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new g9(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        try {
            ActivityFpsSession.p(this.g, this.h);
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        g9 g9Var = (g9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        g9Var.e(ur1Var);
        return ur1Var;
    }
}
