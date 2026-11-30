package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurViewRelativeLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class yd extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityPowerBench e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yd(ActivityPowerBench activityPowerBench, int i) {
        super(0);
        this.d = i;
        this.e = activityPowerBench;
    }

    public final Integer a() {
        int i;
        int i2 = this.d;
        Integer num = null;
        ActivityPowerBench activityPowerBench = this.e;
        switch (i2) {
            case 3:
                activityPowerBench.F.getClass();
                ArrayList d = rt.d();
                xk1.z(d, "cpuUtil.clusterInfo");
                Object D2 = ww.D2(d);
                xk1.z(D2, "cpuUtil.clusterInfo.last()");
                Object h2 = sq.h2((Object[]) D2);
                xk1.z(h2, "cpuUtil.clusterInfo.last().last()");
                return Integer.valueOf(rt.h(Integer.parseInt((String) h2)));
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                activityPowerBench.F.getClass();
                Iterator it = rt.d().iterator();
                int i3 = Integer.MAX_VALUE;
                while (it.hasNext()) {
                    String[] strArr = (String[]) it.next();
                    xk1.z(strArr, "cpu");
                    Object d2 = sq.d2(strArr);
                    xk1.z(d2, "cpu.first()");
                    int parseInt = Integer.parseInt((String) d2);
                    activityPowerBench.F.getClass();
                    lx0 lx0Var = lx0.f363a;
                    try {
                        i = Integer.parseInt(lx0.d("/sys/devices/system/cpu/cpu" + parseInt + "/cpufreq/cpuinfo_min_freq"));
                    } catch (Exception unused) {
                        i = -1;
                    }
                    if (i < i3) {
                        i3 = i;
                    }
                }
                return Integer.valueOf(i3);
            case 5:
                ex0[] ex0VarArr = ActivityPowerBench.U;
                Iterator it2 = activityPowerBench.B().iterator();
                if (it2.hasNext()) {
                    num = Integer.valueOf(((Number) it2.next()).intValue());
                    while (it2.hasNext()) {
                        Integer valueOf = Integer.valueOf(((Number) it2.next()).intValue());
                        if (num.compareTo(valueOf) < 0) {
                            num = valueOf;
                        }
                    }
                }
                return Integer.valueOf(num != null ? num.intValue() : 0);
            default:
                ex0[] ex0VarArr2 = ActivityPowerBench.U;
                Iterator it3 = activityPowerBench.B().iterator();
                if (it3.hasNext()) {
                    num = Integer.valueOf(((Number) it3.next()).intValue());
                    while (it3.hasNext()) {
                        Integer valueOf2 = Integer.valueOf(((Number) it3.next()).intValue());
                        if (num.compareTo(valueOf2) > 0) {
                            num = valueOf2;
                        }
                    }
                }
                return Integer.valueOf(num != null ? num.intValue() : 0);
        }
    }

    @Override // a.lr0
    public final Object b() {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        ActivityPowerBench activityPowerBench = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityPowerBench.U;
                Set keySet = ((LinkedHashMap) activityPowerBench.O.a()).keySet();
                xk1.z(keySet, "calcOptions.keys");
                return (String[]) keySet.toArray(new String[0]);
            case 1:
                y61[] y61VarArr = {new y61("int", activityPowerBench.getString(R.string.pb_int_full)), new y61("float", activityPowerBench.getString(R.string.pb_float_full)), new y61("pi", activityPowerBench.getString(R.string.pb_pi_full)), new y61("json", activityPowerBench.getString(R.string.pb_json_full)), new y61("chess", activityPowerBench.getString(R.string.pb_cheese_full))};
                LinkedHashMap linkedHashMap = new LinkedHashMap(xk1.G0(5));
                sq.i2(linkedHashMap, y61VarArr);
                return linkedHashMap;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                y61[] y61VarArr2 = {new y61("int", activityPowerBench.getString(R.string.pb_int)), new y61("float", activityPowerBench.getString(R.string.pb_float)), new y61("pi", " π "), new y61("chess", activityPowerBench.getString(R.string.pb_cheese))};
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(xk1.G0(4));
                sq.i2(linkedHashMap2, y61VarArr2);
                return linkedHashMap2;
            case 3:
                return a();
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return a();
            case 5:
                return a();
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return a();
            case 7:
                c();
                return ur1Var;
            case 8:
                c();
                return ur1Var;
            case 9:
                c();
                return ur1Var;
            default:
                return new y81(activityPowerBench.getBaseContext());
        }
    }

    public final void c() {
        int i = this.d;
        ActivityPowerBench activityPowerBench = this.e;
        switch (i) {
            case 7:
                ex0[] ex0VarArr = ActivityPowerBench.U;
                activityPowerBench.z().setVisibility(8);
                activityPowerBench.y().setVisibility(8);
                ((BlurViewRelativeLayout) activityPowerBench.v.a(ActivityPowerBench.U[21])).setVisibility(0);
                activityPowerBench.u().setText((CharSequence) null);
                activityPowerBench.u().setVisibility(0);
                activityPowerBench.E().setKeepScreenOn(true);
                activityPowerBench.K = q30.K0(q30.b(za0.b), null, new zd(activityPowerBench, null), 3);
                break;
            case 8:
                int i2 = w80.f674a;
                nv1.o(activityPowerBench, R.layout.dialog_power_bench_faq);
                break;
            default:
                activityPowerBench.F.getClass();
                if (mz.I()) {
                    f30 f30Var = f30.f142a;
                    f30.z(new String[]{"@ioctl", "/proc/perfmgr_powerhal/ioctl_powerhal", "0x40046703", "1"});
                    break;
                }
                break;
        }
    }
}
