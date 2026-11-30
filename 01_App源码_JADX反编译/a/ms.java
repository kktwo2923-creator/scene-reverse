package a;

import com.omarea.data.customer.BatteryReceiver;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.activities.ActivityChargeStat;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityProcess;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class ms extends TimerTask {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ms(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((BatteryReceiver) this.d).governorRun();
                break;
            case 1:
                long currentTimeMillis = System.currentTimeMillis();
                AccessibilitySceneMode accessibilitySceneMode = (AccessibilitySceneMode) this.d;
                if (currentTimeMillis - accessibilitySceneMode.x > accessibilitySceneMode.y) {
                    accessibilitySceneMode.f();
                    break;
                } else {
                    accessibilitySceneMode.b(null);
                    break;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityChargeStat activityChargeStat = (ActivityChargeStat) this.d;
                ex0[] ex0VarArr = ActivityChargeStat.C;
                activityChargeStat.r();
                break;
            case 3:
                ActivityCpuControl activityCpuControl = (ActivityCpuControl) this.d;
                if (activityCpuControl.B) {
                    q30.K0(q30.b(za0.b), null, new a7(activityCpuControl, null), 3);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ActivityProcess activityProcess = (ActivityProcess) this.d;
                sn snVar = activityProcess.s;
                snVar.getClass();
                ca1 ca1Var = ca1.e;
                xw0 xw0Var = new xw0();
                ca1Var.i(xw0Var);
                String jw0Var = xw0Var.toString();
                xk1.z(jw0Var, "json{\n                \"m…\n            }.toString()");
                f30 f30Var = f30.f142a;
                List w2 = am1.w2(f30.M("top", jw0Var, 1000L), new String[]{"\n"}, 0, 6);
                ArrayList arrayList = new ArrayList();
                Iterator it = w2.iterator();
                while (it.hasNext()) {
                    ProcessInfo D = snVar.D((String) it.next());
                    if (D != null) {
                        arrayList.add(D);
                    }
                }
                activityProcess.r = arrayList;
                activityProcess.x().post(new zb(activityProcess, 5, arrayList));
                break;
            case 5:
                ((ActivitySwap) this.d).V.b();
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                q30.K0(q30.b(za0.b), null, new pn0((do0) this.d, null), 3);
                break;
            case 7:
                q30.K0(q30.b(za0.b), null, new ci0((gi0) this.d, null), 3);
                break;
            case 8:
                q30.K0(q30.b(za0.b), null, new ji0((li0) this.d, null), 3);
                break;
            case 9:
                bk0 bk0Var = (bk0) this.d;
                uh0 uh0Var = bk0.g;
                bk0Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                if (currentTimeMillis2 - bk0.k >= 3000 && currentTimeMillis2 - bk0.j >= 3000) {
                    bk0Var.b.post(new zb(bk0Var, 25, bk0Var.c.g()));
                    break;
                }
                break;
            default:
                q30.K0(q30.b(za0.b), null, new dk0((gk0) this.d, null), 3);
                break;
        }
    }
}
