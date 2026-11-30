package a;

import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.activities.ActivityModuleDetail;

/* loaded from: classes.dex */
public final class kc extends om1 implements as0 {
    public final /* synthetic */ MagiskModuleUnofficial g;
    public final /* synthetic */ ActivityModuleDetail h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(MagiskModuleUnofficial magiskModuleUnofficial, ActivityModuleDetail activityModuleDetail, kz kzVar) {
        super(2, kzVar);
        this.g = magiskModuleUnofficial;
        this.h = activityModuleDetail;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new kc(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityModuleDetail activityModuleDetail = this.h;
        MagiskModuleUnofficial magiskModuleUnofficial = this.g;
        if (magiskModuleUnofficial != null) {
            try {
                ActivityModuleDetail.p(activityModuleDetail, activityModuleDetail, magiskModuleUnofficial);
            } catch (Exception unused) {
                activityModuleDetail.finishAfterTransition();
            }
        } else {
            activityModuleDetail.finishAfterTransition();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        kc kcVar = (kc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        kcVar.e(ur1Var);
        return ur1Var;
    }
}
