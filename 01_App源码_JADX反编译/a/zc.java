package a;

import com.omarea.vtools.activities.ActivityModules;
import java.util.ArrayList;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zc extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityModules h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(ActivityModules activityModules, kz kzVar) {
        super(2, kzVar);
        this.h = activityModules;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new zc(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ActivityModules activityModules = this.h;
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                FutureTask futureTask = new FutureTask(new bi1(new xg1(), 3));
                q30.K0(q30.b(za0.b), null, new wg1(futureTask, null), 3);
                activityModules.k = (ArrayList) futureTask.get(10L, TimeUnit.SECONDS);
                y01 y01Var = a11.f10a;
                yc ycVar = new yc(activityModules, null);
                this.g = 1;
                if (q30.L1(y01Var, ycVar, this) == m00Var) {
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
        return ((zc) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
