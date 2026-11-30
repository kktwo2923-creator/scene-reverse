package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAppConfig2;

/* loaded from: classes.dex */
public final class b4 extends tx0 implements as0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityAppConfig2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b4(ActivityAppConfig2 activityAppConfig2, int i) {
        super(2);
        this.d = i;
        this.e = activityAppConfig2;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ur1 ur1Var = ur1.f627a;
        ActivityAppConfig2 activityAppConfig2 = this.e;
        int i = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                mj1 mj1Var = (mj1) obj;
                ((Number) obj2).intValue();
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(mj1Var, "<anonymous parameter 0>");
                        ActivityAppConfig2.u(activityAppConfig2);
                        break;
                    default:
                        xk1.A(mj1Var, "<anonymous parameter 0>");
                        ActivityAppConfig2.u(activityAppConfig2);
                        break;
                }
            default:
                mj1 mj1Var2 = (mj1) obj;
                ((Number) obj2).intValue();
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(mj1Var2, "<anonymous parameter 0>");
                        ActivityAppConfig2.u(activityAppConfig2);
                        break;
                    default:
                        xk1.A(mj1Var2, "<anonymous parameter 0>");
                        ActivityAppConfig2.u(activityAppConfig2);
                        break;
                }
        }
        return ur1Var;
    }
}
