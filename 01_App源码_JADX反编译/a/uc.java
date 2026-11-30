package a;

import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class uc extends om1 implements as0 {
    public int g;
    public final /* synthetic */ MagiskModuleUnofficial h;
    public final /* synthetic */ ActivityModuleUpload i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(MagiskModuleUnofficial magiskModuleUnofficial, ActivityModuleUpload activityModuleUpload, kz kzVar) {
        super(2, kzVar);
        this.h = magiskModuleUnofficial;
        this.i = activityModuleUpload;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new uc(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ActivityModuleUpload activityModuleUpload = this.i;
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                xg1 xg1Var = new xg1();
                String dbId = this.h.getDbId();
                xk1.x(dbId);
                String str = activityModuleUpload.o;
                xk1.x(str);
                boolean n = xg1Var.n(dbId, str);
                y01 y01Var = a11.f10a;
                tc tcVar = new tc(n, activityModuleUpload, null);
                this.g = 1;
                if (q30.L1(y01Var, tcVar, this) == m00Var) {
                    return m00Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((uc) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
