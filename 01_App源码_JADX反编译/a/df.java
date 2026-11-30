package a;

import com.omarea.model.ProcessInfo;
import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final class df extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityProcess h;
    public final /* synthetic */ ProcessInfo i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(ProcessInfo processInfo, ActivityProcess activityProcess, kz kzVar) {
        super(2, kzVar);
        this.h = activityProcess;
        this.i = processInfo;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new df(this.i, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityProcess activityProcess = this.h;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            obj = ActivityProcess.p(this.i, activityProcess, this);
            if (obj == m00Var) {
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
        cf cfVar = new cf((ProcessInfo) obj, activityProcess, null);
        this.g = 2;
        if (q30.L1(y01Var, cfVar, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((df) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
