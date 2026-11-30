package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class l7 extends om1 implements as0 {
    public final /* synthetic */ ActivityFastShare g;
    public final /* synthetic */ vf0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(ActivityFastShare activityFastShare, vf0 vf0Var, kz kzVar) {
        super(2, kzVar);
        this.g = activityFastShare;
        this.h = vf0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new l7(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityFastShare.P;
        ActivityFastShare activityFastShare = this.g;
        activityFastShare.y().setVisibility(0);
        vf0 vf0Var = this.h;
        if (vf0Var != null) {
            if (vf0Var.d == uf0.h) {
                ActivityFastShare.s(activityFastShare, vf0Var);
                return ur1.f627a;
            }
        }
        activityFastShare.v().setText(activityFastShare.getString(R.string.fs_canceled));
        activityFastShare.w().setIndeterminate(false);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        l7 l7Var = (l7) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        l7Var.e(ur1Var);
        return ur1Var;
    }
}
