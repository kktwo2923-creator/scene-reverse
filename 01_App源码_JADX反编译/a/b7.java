package a;

import android.widget.Switch;
import com.omarea.Scene;
import com.omarea.model.CpuStatus;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.activities.ActivityCpuControl;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class b7 extends om1 implements as0 {
    public final /* synthetic */ ActivityCpuControl g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(ActivityCpuControl activityCpuControl, kz kzVar) {
        super(2, kzVar);
        this.g = activityCpuControl;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b7(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityCpuControl activityCpuControl = this.g;
        activityCpuControl.G.getClass();
        activityCpuControl.v = rt.d().size();
        String[] split = lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_available_governors").split("[ ]+");
        xk1.z(split, "cpuUtil.availableGovernors");
        activityCpuControl.F = split;
        int i = activityCpuControl.v;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            HashMap hashMap = activityCpuControl.E;
            Integer valueOf = Integer.valueOf(i3);
            String[] c = rt.c(i3);
            xk1.z(c, "cpuUtil.getAvailableFrequencies(cluster)");
            hashMap.put(valueOf, c);
        }
        activityCpuControl.w = rt.f();
        ls0 ls0Var = activityCpuControl.H;
        ls0Var.getClass();
        boolean z = ls0.i() || ls0.k();
        activityCpuControl.y = z;
        if (z) {
            String[] e = ls0.e();
            xk1.z(e, "gpuUtils.governors");
            activityCpuControl.A = e;
            String[] c2 = ls0Var.c();
            xk1.z(c2, "gpuUtils.frequencies");
            activityCpuControl.z = c2;
        }
        p00 p00Var = new p00(activityCpuControl.getContext());
        String str = activityCpuControl.u;
        if (str == null) {
            str = p00Var.c;
        }
        activityCpuControl.C = (CpuStatus) p00Var.d(str);
        ex0[] ex0VarArr = ActivityCpuControl.J;
        ((Switch) activityCpuControl.e.a(ex0VarArr[1])).setChecked(activityCpuControl.C != null);
        if (activityCpuControl.u != null) {
            ((BlurViewLinearLayout) activityCpuControl.d.a(ex0VarArr[0])).setVisibility(8);
            if (activityCpuControl.C != null) {
                a41 a41Var = new a41();
                String str2 = activityCpuControl.u;
                xk1.x(str2);
                String packageName = activityCpuControl.getPackageName();
                xk1.z(packageName, "packageName");
                a41Var.e(str2, packageName, "manual");
                CpuStatus cpuStatus = activityCpuControl.C;
                xk1.x(cpuStatus);
                activityCpuControl.D = cpuStatus;
            }
        }
        fq fqVar = Scene.e;
        nv1.M(new n6(activityCpuControl, i2));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        b7 b7Var = (b7) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        b7Var.e(ur1Var);
        return ur1Var;
    }
}
