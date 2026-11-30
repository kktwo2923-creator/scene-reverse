package a;

import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.krscript.model.SwitchNode;
import com.omarea.ui.BatteryRealtimeStatus;
import com.omarea.vtools.activities.ActivityChargeStat;
import java.io.Serializable;

/* loaded from: classes.dex */
public final /* synthetic */ class q1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;

    public /* synthetic */ q1(Object obj, Serializable serializable, boolean z, Object obj2, int i) {
        this.c = i;
        this.d = obj;
        this.e = serializable;
        this.f = z;
        this.g = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.c;
        boolean z = this.f;
        Object obj = this.g;
        Serializable serializable = this.e;
        Object obj2 = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                c2 c2Var = (c2) obj2;
                SwitchNode switchNode = (SwitchNode) serializable;
                Runnable runnable = (Runnable) obj;
                int i3 = c2.d0;
                xk1.A(c2Var, "this$0");
                xk1.A(switchNode, "$item");
                xk1.A(runnable, "$onCompleted");
                String setState = switchNode.getSetState();
                if (setState != null) {
                    c2Var.U(switchNode, setState, runnable, new b2(z));
                    break;
                }
                break;
            case 1:
                c2 c2Var2 = (c2) obj2;
                SwitchNode switchNode2 = (SwitchNode) serializable;
                Runnable runnable2 = (Runnable) obj;
                int i4 = c2.d0;
                xk1.A(c2Var2, "this$0");
                xk1.A(switchNode2, "$item");
                xk1.A(runnable2, "$onCompleted");
                String setState2 = switchNode2.getSetState();
                if (setState2 != null) {
                    c2Var2.U(switchNode2, setState2, runnable2, new b2(z));
                    break;
                }
                break;
            default:
                ActivityChargeStat activityChargeStat = (ActivityChargeStat) obj2;
                String str = (String) serializable;
                String str2 = (String) obj;
                ex0[] ex0VarArr = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                xk1.A(str, "$title");
                xk1.A(str2, "$sumInfo");
                activityChargeStat.setTitle(str);
                ex0[] ex0VarArr2 = ActivityChargeStat.C;
                ((BatteryRealtimeStatus) activityChargeStat.r.a(ex0VarArr2[14])).setVisibility(z ? 0 : 8);
                if (activityChargeStat.x) {
                    switch (cv.g.f422a) {
                        case 20:
                            i = cv.h;
                            break;
                        default:
                            i = a91.j;
                            break;
                    }
                    activityChargeStat.y = i;
                }
                activityChargeStat.p().j(activityChargeStat.y);
                activityChargeStat.q().j(activityChargeStat.y);
                TextView textView = (TextView) activityChargeStat.e.a(ex0VarArr2[1]);
                textView.setText(str2);
                textView.setVisibility(str2.length() != 0 ? 0 : 8);
                break;
        }
    }
}
