package a;

import com.omarea.vtools.activities.ActivityFreezeApps;

/* loaded from: classes.dex */
public final class va extends om1 implements as0 {
    public final /* synthetic */ ActivityFreezeApps g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(ActivityFreezeApps activityFreezeApps, kz kzVar) {
        super(2, kzVar);
        this.g = activityFreezeApps;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new va(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ta1 ta1Var;
        xk1.B1(obj);
        ActivityFreezeApps activityFreezeApps = this.g;
        ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        activityFreezeApps.loadData();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        va vaVar = (va) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        vaVar.e(ur1Var);
        return ur1Var;
    }
}
