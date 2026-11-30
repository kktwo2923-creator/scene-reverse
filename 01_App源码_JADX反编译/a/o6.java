package a;

import android.content.Intent;
import android.view.View;
import android.widget.CheckBox;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.CpuClusterStatus;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityPerfOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class o6 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityCpuControl d;
    public final /* synthetic */ int e;

    public /* synthetic */ o6(ActivityCpuControl activityCpuControl, int i, int i2) {
        this.c = i2;
        this.d = activityCpuControl;
        this.e = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 0;
        int i2 = this.c;
        int i3 = 1;
        int i4 = 2;
        int i5 = this.e;
        ActivityCpuControl activityCpuControl = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CheckBox");
                boolean isChecked = ((CheckBox) view).isChecked();
                activityCpuControl.G.getClass();
                rt.t(i5, isChecked);
                activityCpuControl.D.coreOnline.set(i5, Boolean.valueOf(isChecked));
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String[] w = activityCpuControl.w(i5);
                String string = activityCpuControl.getString(R.string.perf_choose_cpu_min);
                xk1.z(string, "getString(R.string.perf_choose_cpu_min)");
                ArrayList y = ActivityCpuControl.y(w);
                String str = activityCpuControl.D.clusters.get(i5).min_freq;
                xk1.z(str, "status.clusters[cluster].min_freq");
                activityCpuControl.x(string, y, sq.f2(w, ActivityCpuControl.v(str, w)), new s6(activityCpuControl, i5, view, i));
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String[] w2 = activityCpuControl.w(i5);
                String string2 = activityCpuControl.getString(R.string.perf_choose_cpu_max);
                xk1.z(string2, "getString(R.string.perf_choose_cpu_max)");
                ArrayList y2 = ActivityCpuControl.y(w2);
                String str2 = activityCpuControl.D.clusters.get(i5).max_freq;
                xk1.z(str2, "status.clusters[cluster].max_freq");
                activityCpuControl.x(string2, y2, sq.f2(w2, ActivityCpuControl.v(str2, w2)), new s6(activityCpuControl, i5, view, i3));
                break;
            case 3:
                ex0[] ex0VarArr4 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                String string3 = activityCpuControl.getString(R.string.perf_choose_cpu_governor);
                xk1.z(string3, "getString(R.string.perf_choose_cpu_governor)");
                activityCpuControl.x(string3, ActivityCpuControl.D(activityCpuControl.F), sq.f2(activityCpuControl.F, activityCpuControl.D.clusters.get(i5).governor), new s6(activityCpuControl, i5, view, i4));
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                CpuClusterStatus cpuClusterStatus = activityCpuControl.D.clusters.get(i5);
                activityCpuControl.G.getClass();
                cpuClusterStatus.governor_params = mz.P(rt.n(i5));
                Intent intent = new Intent(activityCpuControl, (Class<?>) ActivityPerfOptions.class);
                intent.putExtra("dir", rt.n(i5));
                activityCpuControl.startActivity(intent);
                break;
            default:
                ex0[] ex0VarArr6 = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                activityCpuControl.G.getClass();
                String q = rt.q(i5);
                StringBuilder sb = new StringBuilder();
                xk1.z(q, "result");
                if (q.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = am1.w2(q, new String[]{"\n"}, 0, 6).iterator();
                    long j = 0;
                    while (it.hasNext()) {
                        List w22 = am1.w2((String) it.next(), new String[]{" "}, 0, 6);
                        if (w22.size() == 2) {
                            j += Long.parseLong((String) w22.get(1));
                            arrayList.add(new t6(w22));
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    xk1.z(it2, "data.iterator()");
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        sb.append(ActivityCpuControl.E((String) entry.getKey()));
                        sb.append("    ");
                        sb.append(((Number) entry.getValue()).longValue());
                        sb.append("    ");
                        sb.append(((long) ((((Number) entry.getValue()).doubleValue() * 10000.0d) / j)) / 100.0d);
                        sb.append("%\n");
                    }
                }
                int i6 = w80.f674a;
                String string4 = activityCpuControl.getString(R.string.perf_time_in_state);
                xk1.z(string4, "getString(R.string.perf_time_in_state)");
                String sb2 = sb.toString();
                xk1.z(sb2, "msg.toString()");
                nv1.G(activityCpuControl, string4, sb2, null);
                break;
        }
    }
}
