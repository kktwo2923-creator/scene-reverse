package a;

import android.content.Intent;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityPerfOptions;

/* loaded from: classes.dex */
public final /* synthetic */ class p6 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityCpuControl d;

    public /* synthetic */ p6(ActivityCpuControl activityCpuControl, int i) {
        this.c = i;
        this.d = activityCpuControl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        int i2 = 0;
        int i3 = 1;
        int i4 = 2;
        ActivityCpuControl activityCpuControl = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                activityCpuControl.A();
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                Intent intent = new Intent(activityCpuControl.getContext(), (Class<?>) ActivityPerfOptions.class);
                intent.putExtra("config", R.raw.perf_controller);
                intent.putExtra("title", "Sched");
                activityCpuControl.startActivity(intent);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String str = activityCpuControl.D.cpusetBg;
                xk1.z(str, "status.cpusetBg");
                activityCpuControl.t(str, new v6(activityCpuControl, 0));
                break;
            case 3:
                ex0[] ex0VarArr4 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String str2 = activityCpuControl.D.cpusetSysBg;
                xk1.z(str2, "status.cpusetSysBg");
                activityCpuControl.t(str2, new v6(activityCpuControl, 1));
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String str3 = activityCpuControl.D.cpusetFg;
                xk1.z(str3, "status.cpusetFg");
                activityCpuControl.t(str3, new v6(activityCpuControl, 2));
                break;
            case 5:
                ex0[] ex0VarArr6 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String str4 = activityCpuControl.D.cpusetTop;
                xk1.z(str4, "status.cpusetTop");
                activityCpuControl.t(str4, new v6(activityCpuControl, 3));
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr7 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String string = activityCpuControl.getString(R.string.perf_choose_gpu_min);
                xk1.z(string, "getString(R.string.perf_choose_gpu_min)");
                activityCpuControl.x(string, ActivityCpuControl.z(activityCpuControl.z), sq.f2(activityCpuControl.z, activityCpuControl.D.gpuMinFreq), new z6(i2, view, activityCpuControl));
                break;
            case 7:
                ex0[] ex0VarArr8 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String string2 = activityCpuControl.getString(R.string.perf_choose_gpu_max);
                xk1.z(string2, "getString(R.string.perf_choose_gpu_max)");
                activityCpuControl.x(string2, ActivityCpuControl.z(activityCpuControl.z), sq.f2(activityCpuControl.z, activityCpuControl.D.gpuMaxFreq), new z6(i3, view, activityCpuControl));
                break;
            default:
                ex0[] ex0VarArr9 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String string3 = activityCpuControl.getString(R.string.perf_choose_gpu_governor);
                xk1.z(string3, "getString(R.string.perf_choose_gpu_governor)");
                activityCpuControl.x(string3, ActivityCpuControl.D(activityCpuControl.A), sq.f2(activityCpuControl.A, activityCpuControl.D.adrenoGovernor), new z6(i4, view, activityCpuControl));
                break;
        }
    }
}
