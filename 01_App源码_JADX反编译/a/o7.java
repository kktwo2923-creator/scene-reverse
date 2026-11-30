package a;

import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class o7 extends om1 implements as0 {
    public final /* synthetic */ ActivityFastShare g;
    public final /* synthetic */ vf0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(ActivityFastShare activityFastShare, vf0 vf0Var, kz kzVar) {
        super(2, kzVar);
        this.g = activityFastShare;
        this.h = vf0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new o7(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityFastShare activityFastShare = this.g;
        activityFastShare.H = false;
        vf0 vf0Var = this.h;
        if (vf0Var != null) {
            tf0 tf0Var = tf0.d;
            uf0 uf0Var = uf0.g;
            uf0 uf0Var2 = uf0.h;
            uf0 uf0Var3 = vf0Var.d;
            tf0 tf0Var2 = vf0Var.f645a;
            if (tf0Var2 != tf0Var) {
                ActivityFastShare.s(activityFastShare, vf0Var);
                if (uf0Var3 != uf0Var2 && uf0Var3 != uf0Var) {
                    activityFastShare.B(false);
                }
            }
            String str = activityFastShare.D;
            if (str != null && str.length() != 0 && (tf0Var2 == tf0Var || uf0Var3 == uf0Var2 || uf0Var3 == uf0Var)) {
                activityFastShare.A(new k7(activityFastShare, 3), false);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        o7 o7Var = (o7) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        o7Var.e(ur1Var);
        return ur1Var;
    }
}
