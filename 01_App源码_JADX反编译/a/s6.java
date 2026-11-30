package a;

import android.view.View;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityCpuControl;

/* loaded from: classes.dex */
public final class s6 implements r6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f538a;
    public final /* synthetic */ ActivityCpuControl b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public /* synthetic */ s6(ActivityCpuControl activityCpuControl, int i, View view, int i2) {
        this.f538a = i2;
        this.b = activityCpuControl;
        this.c = i;
        this.d = view;
    }

    @Override // a.r6
    public final void a(String str) {
        int i = this.f538a;
        View view = this.d;
        int i2 = this.c;
        ActivityCpuControl activityCpuControl = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "result");
                activityCpuControl.G.getClass();
                if (!xk1.g(rt.k(i2), str)) {
                    activityCpuControl.G.w(str, i2);
                    activityCpuControl.D.clusters.get(i2).min_freq = str;
                }
                ActivityCpuControl.B((TextView) view, ActivityCpuControl.E(str));
                break;
            case 1:
                xk1.A(str, "result");
                activityCpuControl.G.getClass();
                if (!xk1.g(rt.j(i2), str)) {
                    activityCpuControl.G.v(str, i2);
                    activityCpuControl.D.clusters.get(i2).max_freq = str;
                }
                ActivityCpuControl.B((TextView) view, ActivityCpuControl.E(str));
                break;
            default:
                xk1.A(str, "result");
                activityCpuControl.G.getClass();
                if (!xk1.g(rt.m(i2), str)) {
                    activityCpuControl.G.getClass();
                    rt.u(str, i2);
                    activityCpuControl.D.clusters.get(i2).governor = str;
                }
                ActivityCpuControl.B((TextView) view, str);
                break;
        }
    }
}
