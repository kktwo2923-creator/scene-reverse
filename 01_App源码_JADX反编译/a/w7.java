package a;

import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class w7 extends om1 implements as0 {
    public final /* synthetic */ ActivityFastShare g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(ActivityFastShare activityFastShare, kz kzVar) {
        super(2, kzVar);
        this.g = activityFastShare;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w7(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityFastShare.P;
        ActivityFastShare activityFastShare = this.g;
        activityFastShare.y().setVisibility(8);
        v80 v80Var = activityFastShare.N;
        if (v80Var != null) {
            v80Var.a();
        }
        activityFastShare.N = null;
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        w7 w7Var = (w7) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        w7Var.e(ur1Var);
        return ur1Var;
    }
}
