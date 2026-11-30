package a;

import android.content.Context;
import com.omarea.vtools.activities.ActivityPowerStat;

/* loaded from: classes.dex */
public final class te extends om1 implements as0 {
    public int g;
    public final /* synthetic */ mz h;
    public final /* synthetic */ ActivityPowerStat i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(mz mzVar, ActivityPowerStat activityPowerStat, kz kzVar) {
        super(2, kzVar);
        this.h = mzVar;
        this.i = activityPowerStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new te(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityPowerStat activityPowerStat = this.i;
        mz mzVar = this.h;
        if (i == 0) {
            xk1.B1(obj);
            Context applicationContext = activityPowerStat.getApplicationContext();
            xk1.z(applicationContext, "applicationContext");
            mzVar.getClass();
            mz.U(applicationContext);
            f30 f30Var = f30.f142a;
            f30.E(null);
            this.g = 1;
            if (q30.I(500L, this) == m00Var) {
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
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        se seVar = new se(mzVar, activityPowerStat, null);
        this.g = 2;
        if (q30.L1(y01Var, seVar, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((te) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
