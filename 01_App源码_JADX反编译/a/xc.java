package a;

import com.omarea.vtools.activities.ActivityModules;

/* loaded from: classes.dex */
public final class xc extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityModules h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(ActivityModules activityModules, kz kzVar) {
        super(2, kzVar);
        this.h = activityModules;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new xc(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityModules activityModules = this.h;
        if (i == 0) {
            xk1.B1(obj);
            sn snVar = activityModules.j;
            xk1.x(snVar);
            this.g = 1;
            if (snVar.w(this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                activityModules.n = false;
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        if (!activityModules.isDestroyed()) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            wc wcVar = new wc(activityModules, null);
            this.g = 2;
            if (q30.L1(y01Var, wcVar, this) == m00Var) {
                return m00Var;
            }
            activityModules.n = false;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((xc) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
