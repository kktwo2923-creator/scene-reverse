package a;

import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class n9 extends om1 implements as0 {
    public final /* synthetic */ ActivityFpsSession g;
    public final /* synthetic */ StringBuilder h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(ActivityFpsSession activityFpsSession, StringBuilder sb, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSession;
        this.h = sb;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new n9(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityFpsSession.R0;
        this.g.r(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        n9 n9Var = (n9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        n9Var.e(ur1Var);
        return ur1Var;
    }
}
