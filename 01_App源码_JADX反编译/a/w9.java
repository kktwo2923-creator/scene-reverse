package a;

import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class w9 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFpsSession h;
    public final /* synthetic */ FpsWatchSession i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(ActivityFpsSession activityFpsSession, FpsWatchSession fpsWatchSession, kz kzVar) {
        super(2, kzVar);
        this.h = activityFpsSession;
        this.i = fpsWatchSession;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w9(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityFpsSession activityFpsSession = this.h;
            q01 q01Var = new q01(activityFpsSession.getContext(), false, 6);
            String str = this.i.packageName;
            xk1.z(str, "item.packageName");
            lp X1 = q01Var.X1(str);
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            v9 v9Var = new v9(activityFpsSession, X1.b, null);
            this.g = 1;
            if (q30.L1(y01Var, v9Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((w9) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
