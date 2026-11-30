package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityCpuControl;

/* loaded from: classes.dex */
public final class v6 implements q6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f635a;
    public final /* synthetic */ ActivityCpuControl b;

    public /* synthetic */ v6(ActivityCpuControl activityCpuControl, int i) {
        this.f635a = i;
        this.b = activityCpuControl;
    }

    @Override // a.q6
    public final void a(boolean[] zArr) {
        int i = this.f635a;
        ActivityCpuControl activityCpuControl = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                activityCpuControl.D.cpusetBg = ActivityCpuControl.p(activityCpuControl, zArr);
                lx0 lx0Var = lx0.f363a;
                String str = activityCpuControl.D.cpusetBg;
                xk1.z(str, "status.cpusetBg");
                lx0.l("/dev/cpuset/background/cpus", str);
                break;
            case 1:
                activityCpuControl.D.cpusetSysBg = ActivityCpuControl.p(activityCpuControl, zArr);
                lx0 lx0Var2 = lx0.f363a;
                String str2 = activityCpuControl.D.cpusetSysBg;
                xk1.z(str2, "status.cpusetSysBg");
                lx0.l("/dev/cpuset/system-background/cpus", str2);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                activityCpuControl.D.cpusetFg = ActivityCpuControl.p(activityCpuControl, zArr);
                lx0 lx0Var3 = lx0.f363a;
                String str3 = activityCpuControl.D.cpusetFg;
                xk1.z(str3, "status.cpusetFg");
                lx0.l("/dev/cpuset/foreground/cpus", str3);
                break;
            default:
                activityCpuControl.D.cpusetTop = ActivityCpuControl.p(activityCpuControl, zArr);
                lx0 lx0Var4 = lx0.f363a;
                String str4 = activityCpuControl.D.cpusetTop;
                xk1.z(str4, "status.cpusetTop");
                lx0.l("/dev/cpuset/top-app/cpus", str4);
                break;
        }
    }
}
