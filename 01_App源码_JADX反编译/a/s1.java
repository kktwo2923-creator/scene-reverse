package a;

import android.os.BatteryManager;
import android.os.Handler;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.PickerNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAppContents;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class s1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ s1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                PickerNode pickerNode = (PickerNode) obj5;
                ActionParamInfo actionParamInfo = (ActionParamInfo) obj4;
                c2 c2Var = (c2) obj3;
                Handler handler = (Handler) obj2;
                Runnable runnable = (Runnable) obj;
                int i2 = c2.d0;
                xk1.A(pickerNode, "$item");
                xk1.A(actionParamInfo, "$paramInfo");
                xk1.A(c2Var, "this$0");
                xk1.A(handler, "$handler");
                xk1.A(runnable, "$onCompleted");
                if (pickerNode.getGetState() != null) {
                    String getState = pickerNode.getGetState();
                    xk1.x(getState);
                    String N = q30.N(c2Var.M(), getState, pickerNode);
                    xk1.z(N, "executeResultRoot(requir…hellScript, nodeInfoBase)");
                    actionParamInfo.setValueFromShell(N);
                }
                ArrayList V = c2Var.V(actionParamInfo, pickerNode);
                if (V != null) {
                    ArrayList B = nv1.B(actionParamInfo);
                    int size = V.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Object obj6 = V.get(i3);
                        xk1.z(obj6, "options[index]");
                        ((mj1) V.get(i3)).d = B != null && ww.v2(B, ((mj1) obj6).c);
                    }
                } else {
                    V = null;
                }
                handler.post(new w1(c2Var, V, pickerNode, runnable, 0));
                break;
            case 1:
                ListView listView = (ListView) obj5;
                uh uhVar = (uh) obj4;
                WeakReference weakReference = (WeakReference) obj3;
                ActivityAppContents activityAppContents = (ActivityAppContents) obj2;
                String str = (String) obj;
                ex0[] ex0VarArr = ActivityAppContents.q;
                xk1.A(listView, "$lv");
                xk1.A(uhVar, "$adapterObj");
                xk1.A(weakReference, "$adapterAppList");
                xk1.A(activityAppContents, "this$0");
                xk1.A(str, "$type");
                try {
                    listView.setAdapter((ListAdapter) uhVar);
                    listView.setOnItemClickListener(new t3(weakReference, activityAppContents, str));
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                dd1 dd1Var = (dd1) obj5;
                ql qlVar = (ql) obj4;
                zc1 zc1Var = (zc1) obj2;
                TextView textView = (TextView) obj;
                xk1.A(dd1Var, "$currentNow");
                xk1.A(qlVar, "this$0");
                xk1.A((cd1) obj3, "$unit");
                xk1.A(zc1Var, "$double");
                long longProperty = ((BatteryManager) qlVar.f).getLongProperty(2);
                dd1Var.c = longProperty;
                try {
                    long j = (longProperty / r5.c) * (zc1Var.c ? 2 : 1);
                    textView.setText((j >= 0 ? "+" : "") + j + "mA");
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
