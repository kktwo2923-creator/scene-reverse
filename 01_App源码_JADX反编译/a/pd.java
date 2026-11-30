package a;

import com.omarea.vtools.activities.ActivityPerfBench;

/* loaded from: classes.dex */
public final class pd extends om1 implements as0 {
    public final /* synthetic */ ActivityPerfBench g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(ActivityPerfBench activityPerfBench, kz kzVar) {
        super(2, kzVar);
        this.g = activityPerfBench;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pd(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityPerfBench.z;
        this.g.p();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pd pdVar = (pd) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        pdVar.e(ur1Var);
        return ur1Var;
    }
}
