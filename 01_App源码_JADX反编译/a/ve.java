package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final /* synthetic */ class ve implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ ActivityProcess e;
    public final /* synthetic */ ProcessInfo f;

    public /* synthetic */ ve(u80 u80Var, ActivityProcess activityProcess, ProcessInfo processInfo) {
        this.c = 1;
        this.d = u80Var;
        this.e = activityProcess;
        this.f = processInfo;
    }

    public /* synthetic */ ve(ActivityProcess activityProcess, ProcessInfo processInfo, u80 u80Var, int i) {
        this.c = i;
        this.e = activityProcess;
        this.f = processInfo;
        this.d = u80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        u80 u80Var = this.d;
        ProcessInfo processInfo = this.f;
        ActivityProcess activityProcess = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityProcess.x;
                xk1.A(activityProcess, "this$0");
                xk1.A(processInfo, "$detail");
                xk1.A(u80Var, "$dialog");
                wi0 wi0Var = new wi0(activityProcess.getBaseContext());
                int i2 = processInfo.pid;
                String str = processInfo.friendlyName;
                xk1.z(str, "detail.friendlyName");
                wi0Var.c(str, i2);
                u80Var.a();
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityProcess.x;
                xk1.A(u80Var, "$dialog");
                xk1.A(activityProcess, "this$0");
                xk1.A(processInfo, "$detail");
                u80Var.a();
                int i3 = w80.f674a;
                q30.K0(q30.b(za0.b), null, new ef(processInfo, nv1.K(activityProcess, activityProcess.getString(R.string.process_force_empty)), null), 3);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityProcess.x;
                xk1.A(activityProcess, "this$0");
                xk1.A(processInfo, "$detail");
                xk1.A(u80Var, "$dialog");
                activityProcess.s.getClass();
                String str2 = processInfo.name;
                xk1.z(str2, "name");
                if (am1.d2(str2, ":")) {
                    str2 = str2.substring(0, am1.j2(str2, ":", 0, false, 6));
                    xk1.z(str2, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                f30 f30Var = f30.f142a;
                f30.l(3000L, dl1.m(new Object[]{str2, str2, str2}, 3, "killall -9 %s;am force-stop %s;am kill %s", "format(format, *args)"));
                f30.l(3000L, "kill -9 " + processInfo.pid);
                u80Var.a();
                break;
            default:
                ex0[] ex0VarArr4 = ActivityProcess.x;
                xk1.A(activityProcess, "this$0");
                xk1.A(processInfo, "$detail");
                xk1.A(u80Var, "$dialog");
                int i4 = processInfo.pid;
                activityProcess.s.getClass();
                f30 f30Var2 = f30.f142a;
                f30.l(3000L, "kill -9 " + i4);
                u80Var.a();
                break;
        }
    }
}
