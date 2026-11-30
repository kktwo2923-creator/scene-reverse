package a;

import com.omarea.vtools.activities.ActivityAppContents;

/* loaded from: classes.dex */
public final class i4 extends om1 implements as0 {
    public final /* synthetic */ ActivityAppContents g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(ActivityAppContents activityAppContents, kz kzVar) {
        super(2, kzVar);
        this.g = activityAppContents;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new i4(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityAppContents activityAppContents = this.g;
        ta1 ta1Var = activityAppContents.m;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        activityAppContents.s(activityAppContents.o, activityAppContents.p());
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        i4 i4Var = (i4) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        i4Var.e(ur1Var);
        return ur1Var;
    }
}
