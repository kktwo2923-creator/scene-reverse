package a;

import android.content.SharedPreferences;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.google.android.material.chip.Chip;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import com.omarea.ui.procs.ProcessGroupView;
import com.omarea.vtools.activities.ActivityAppContents;
import com.omarea.vtools.activities.ActivityAppDetails;
import com.omarea.vtools.activities.ActivityChargeControl;
import com.omarea.vtools.activities.ActivityProcess;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class aw implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aw(int i, Object obj) {
        this.f33a = i;
        this.b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.f33a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) this.b).k;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                    return;
                }
                return;
            case 1:
                pb1 pb1Var = (pb1) this.b;
                xk1.A(pb1Var, "this$0");
                xk1.A(compoundButton, "compoundButton");
                if (z) {
                    pb1Var.a(compoundButton);
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityAppContents activityAppContents = (ActivityAppContents) this.b;
                ex0[] ex0VarArr = ActivityAppContents.q;
                xk1.A(activityAppContents, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                if (activityAppContents.l != z) {
                    activityAppContents.l = z;
                    activityAppContents.getSharedPreferences("app_contents", 0).edit().putBoolean("show_all", z).apply();
                    activityAppContents.s(activityAppContents.o, activityAppContents.p());
                    return;
                }
                return;
            case 3:
                ActivityAppDetails activityAppDetails = (ActivityAppDetails) this.b;
                ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                xk1.A(activityAppDetails, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                activityAppDetails.t().setVisibility(z ? 0 : 8);
                if (((Boolean) activityAppDetails.V.h.a()).booleanValue()) {
                    ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                    ((LinearLayout) activityAppDetails.q.a(ex0VarArr3[15])).setVisibility(((LinearLayout) activityAppDetails.o.a(ex0VarArr3[13])).getVisibility());
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ActivityChargeControl activityChargeControl = (ActivityChargeControl) this.b;
                ex0[] ex0VarArr4 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                ex0[] ex0VarArr5 = ActivityChargeControl.L;
                ((LinearLayout) activityChargeControl.e.a(ex0VarArr5[1])).setVisibility(z ? 0 : 8);
                if (z) {
                    return;
                }
                ((Switch) activityChargeControl.j.a(ex0VarArr5[6])).setChecked(false);
                SharedPreferences sharedPreferences = activityChargeControl.H;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putBoolean("sleep_time", false).apply();
                    return;
                } else {
                    xk1.C1("spf");
                    throw null;
                }
            case 5:
                ActivityProcess activityProcess = (ActivityProcess) this.b;
                ex0[] ex0VarArr6 = ActivityProcess.x;
                xk1.A(activityProcess, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                if (activityProcess.n == z) {
                    activityProcess.r();
                    return;
                }
                activityProcess.n = z;
                activityProcess.getSharedPreferences("process_manager", 0).edit().putBoolean("group_mode", z).apply();
                activityProcess.r();
                ArrayList<ProcessInfo> arrayList = activityProcess.r;
                if (arrayList == null) {
                    return;
                }
                if (z) {
                    ProcessGroupView v = activityProcess.v();
                    v.i(activityProcess.o);
                    int i = activityProcess.p;
                    if (v.k != i) {
                        v.k = i;
                        v.g();
                    }
                    int i2 = activityProcess.q;
                    if (v.l != i2) {
                        v.l = i2;
                        v.g();
                    }
                    v.setList(arrayList);
                    return;
                }
                qk qkVar = activityProcess.m;
                if (qkVar != null) {
                    String str = activityProcess.o;
                    xk1.A(str, "keywords");
                    qkVar.h = str;
                    qkVar.s();
                    qkVar.i = activityProcess.p;
                    qkVar.s();
                    qkVar.j = activityProcess.q;
                    qkVar.s();
                    qkVar.g = arrayList;
                    qkVar.r();
                    qkVar.s();
                    return;
                }
                return;
            default:
                ActivityThreadsStat activityThreadsStat = (ActivityThreadsStat) this.b;
                ex0[] ex0VarArr7 = ActivityThreadsStat.v;
                xk1.A(activityThreadsStat, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                if (activityThreadsStat.t != z) {
                    activityThreadsStat.t = z;
                    activityThreadsStat.q();
                    return;
                }
                return;
        }
    }
}
