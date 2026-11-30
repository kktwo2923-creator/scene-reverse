package a;

import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class oc extends om1 implements as0 {
    public final /* synthetic */ MagiskModuleUnofficial g;
    public final /* synthetic */ ActivityModuleUpload h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(MagiskModuleUnofficial magiskModuleUnofficial, ActivityModuleUpload activityModuleUpload, kz kzVar) {
        super(2, kzVar);
        this.g = magiskModuleUnofficial;
        this.h = activityModuleUpload;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new oc(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityModuleUpload activityModuleUpload = this.h;
        MagiskModuleUnofficial magiskModuleUnofficial = this.g;
        if (magiskModuleUnofficial != null) {
            try {
                ex0[] ex0VarArr = ActivityModuleUpload.q;
                activityModuleUpload.p(activityModuleUpload, magiskModuleUnofficial);
            } catch (Exception unused) {
                activityModuleUpload.finishAfterTransition();
            }
        } else {
            activityModuleUpload.finishAfterTransition();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        oc ocVar = (oc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ocVar.e(ur1Var);
        return ur1Var;
    }
}
