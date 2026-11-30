package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final class bf extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityProcess e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf(ActivityProcess activityProcess, int i) {
        super(1);
        this.d = i;
        this.e = activityProcess;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        ActivityProcess activityProcess = this.e;
        int i = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ProcessInfo processInfo = (ProcessInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(processInfo, "process");
                        ex0[] ex0VarArr = ActivityProcess.x;
                        activityProcess.getClass();
                        q30.K0(q30.b(za0.b), null, new df(processInfo, activityProcess, null), 3);
                        break;
                    default:
                        xk1.A(processInfo, "process");
                        ex0[] ex0VarArr2 = ActivityProcess.x;
                        activityProcess.getClass();
                        q30.K0(q30.b(za0.b), null, new df(processInfo, activityProcess, null), 3);
                        break;
                }
            default:
                ProcessInfo processInfo2 = (ProcessInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(processInfo2, "process");
                        ex0[] ex0VarArr3 = ActivityProcess.x;
                        activityProcess.getClass();
                        q30.K0(q30.b(za0.b), null, new df(processInfo2, activityProcess, null), 3);
                        break;
                    default:
                        xk1.A(processInfo2, "process");
                        ex0[] ex0VarArr4 = ActivityProcess.x;
                        activityProcess.getClass();
                        q30.K0(q30.b(za0.b), null, new df(processInfo2, activityProcess, null), 3);
                        break;
                }
        }
        return ur1Var;
    }
}
