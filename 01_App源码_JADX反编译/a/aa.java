package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFpsSessions;

/* loaded from: classes.dex */
public final /* synthetic */ class aa implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityFpsSessions d;

    public /* synthetic */ aa(ActivityFpsSessions activityFpsSessions, int i) {
        this.c = i;
        this.d = activityFpsSessions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityFpsSessions activityFpsSessions = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityFpsSessions.t;
                xk1.A(activityFpsSessions, "this$0");
                activityFpsSessions.q();
                break;
            default:
                ex0[] ex0VarArr2 = ActivityFpsSessions.t;
                xk1.A(activityFpsSessions, "this$0");
                activityFpsSessions.q = q30.K0(q30.b(za0.b), null, new ia(activityFpsSessions, null), 3);
                break;
        }
    }
}
