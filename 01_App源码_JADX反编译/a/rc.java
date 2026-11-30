package a;

import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class rc extends om1 implements as0 {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ ActivityModuleUpload h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc(boolean z, ActivityModuleUpload activityModuleUpload, kz kzVar) {
        super(2, kzVar);
        this.g = z;
        this.h = activityModuleUpload;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rc(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        boolean z = this.g;
        ActivityModuleUpload activityModuleUpload = this.h;
        if (z) {
            fq fqVar = Scene.e;
            Toast.makeText(nv1.u(), "OK, ^_^", 0).show();
            if (!activityModuleUpload.isDestroyed()) {
                activityModuleUpload.setResult(-1);
                activityModuleUpload.finishAfterTransition();
            }
        } else {
            fq fqVar2 = Scene.e;
            Toast.makeText(nv1.u(), ">_<!", 0).show();
        }
        ta1 ta1Var = activityModuleUpload.p;
        if (ta1Var != null) {
            ta1Var.a();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        rc rcVar = (rc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        rcVar.e(ur1Var);
        return ur1Var;
    }
}
