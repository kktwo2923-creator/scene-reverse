package a;

import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class qc extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ed1 h;
    public final /* synthetic */ ActivityModuleUpload i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(ed1 ed1Var, ActivityModuleUpload activityModuleUpload, kz kzVar) {
        super(2, kzVar);
        this.h = ed1Var;
        this.i = activityModuleUpload;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qc(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityModuleUpload activityModuleUpload = this.i;
        try {
        } catch (Exception unused) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            pc pcVar = new pc(activityModuleUpload, null);
            this.g = 2;
            if (q30.L1(y01Var, pcVar, this) == m00Var) {
                return m00Var;
            }
        }
        if (i == 0) {
            xk1.B1(obj);
            MagiskModuleUnofficial o = new xg1().o((String) this.h.c);
            y01 y01Var2 = a11.f10a;
            oc ocVar = new oc(o, activityModuleUpload, null);
            this.g = 1;
            if (q30.L1(y01Var2, ocVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((qc) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
