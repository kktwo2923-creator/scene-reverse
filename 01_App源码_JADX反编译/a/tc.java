package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class tc extends om1 implements as0 {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ ActivityModuleUpload h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(boolean z, ActivityModuleUpload activityModuleUpload, kz kzVar) {
        super(2, kzVar);
        this.g = z;
        this.h = activityModuleUpload;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new tc(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        if (this.g) {
            ActivityModuleUpload activityModuleUpload = this.h;
            if (!activityModuleUpload.isDestroyed()) {
                activityModuleUpload.setResult(-1);
                activityModuleUpload.finishAfterTransition();
            }
        } else {
            fq fqVar = Scene.e;
            nv1.Y(">_<!", 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        tc tcVar = (tc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        tcVar.e(ur1Var);
        return ur1Var;
    }
}
