package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final /* synthetic */ class vd implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityPowerBench d;

    public /* synthetic */ vd(ActivityPowerBench activityPowerBench, int i) {
        this.c = i;
        this.d = activityPowerBench;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityPowerBench activityPowerBench = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityPowerBench.U;
                xk1.A(activityPowerBench, "this$0");
                activityPowerBench.E().setKeepScreenOn(false);
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityPowerBench.U;
                xk1.A(activityPowerBench, "this$0");
                activityPowerBench.E().setKeepScreenOn(false);
                break;
            default:
                xk1.A(activityPowerBench, "this$0");
                int i2 = w80.f674a;
                q30.K0(q30.b(za0.b), null, new de(activityPowerBench, nv1.K(activityPowerBench, null), null), 3);
                break;
        }
    }
}
