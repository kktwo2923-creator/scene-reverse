package a;

import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.activities.ActivityModuleDetail;

/* loaded from: classes.dex */
public final class mc extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ed1 h;
    public final /* synthetic */ ActivityModuleDetail i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(ed1 ed1Var, ActivityModuleDetail activityModuleDetail, kz kzVar) {
        super(2, kzVar);
        this.h = ed1Var;
        this.i = activityModuleDetail;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new mc(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityModuleDetail activityModuleDetail = this.i;
        try {
        } catch (Exception unused) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            lc lcVar = new lc(activityModuleDetail, null);
            this.g = 2;
            if (q30.L1(y01Var, lcVar, this) == m00Var) {
                return m00Var;
            }
        }
        if (i == 0) {
            xk1.B1(obj);
            MagiskModuleUnofficial o = new xg1().o((String) this.h.c);
            y01 y01Var2 = a11.f10a;
            kc kcVar = new kc(o, activityModuleDetail, null);
            this.g = 1;
            if (q30.L1(y01Var2, kcVar, this) == m00Var) {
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
        return ((mc) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
