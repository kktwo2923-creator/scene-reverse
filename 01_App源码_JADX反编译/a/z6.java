package a;

import android.view.View;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityCpuControl;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class z6 implements r6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f760a;
    public final /* synthetic */ ActivityCpuControl b;
    public final /* synthetic */ View c;

    public /* synthetic */ z6(int i, View view, ActivityCpuControl activityCpuControl) {
        this.f760a = i;
        this.b = activityCpuControl;
        this.c = view;
    }

    @Override // a.r6
    public final void a(String str) {
        int i = this.f760a;
        View view = this.c;
        ActivityCpuControl activityCpuControl = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "result");
                ls0 ls0Var = activityCpuControl.H;
                ls0Var.getClass();
                f30 f30Var = f30.f142a;
                if (f30.u().equals("root")) {
                    f30.z(new String[]{"@gpu_freq_min", str});
                } else if (ls0.j()) {
                    u01.a2(12582912, Arrays.asList(ls0Var.f356a).indexOf(str));
                } else if (ls0.i()) {
                    xa1.Z1(1115701248, Arrays.asList(ls0Var.f356a).indexOf(str));
                }
                activityCpuControl.D.gpuMinFreq = str;
                ActivityCpuControl.B((TextView) view, ActivityCpuControl.F(str));
                break;
            case 1:
                xk1.A(str, "result");
                ls0 ls0Var2 = activityCpuControl.H;
                ls0Var2.getClass();
                f30 f30Var2 = f30.f142a;
                if (f30.u().equals("root")) {
                    f30.z(new String[]{"@gpu_freq_max", str});
                } else if (ls0.j()) {
                    u01.a2(12599296, Arrays.asList(ls0Var2.f356a).indexOf(str));
                } else if (ls0.i()) {
                    xa1.Z1(1115717632, Arrays.asList(ls0Var2.f356a).indexOf(str));
                }
                activityCpuControl.D.gpuMaxFreq = str;
                ActivityCpuControl.B((TextView) view, ActivityCpuControl.F(str));
                break;
            default:
                xk1.A(str, "result");
                activityCpuControl.H.getClass();
                if (!xk1.g(ls0.d(), str)) {
                    activityCpuControl.H.getClass();
                    lx0 lx0Var = lx0.f363a;
                    lx0.l(ls0.f() + "/governor", str);
                    activityCpuControl.D.adrenoGovernor = str;
                    ActivityCpuControl.B((TextView) view, str);
                    break;
                }
                break;
        }
    }
}
