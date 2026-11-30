package a;

import android.view.MenuItem;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;
import com.omarea.vtools.activities.ActivityMiuiThermal;
import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final /* synthetic */ class kf1 implements s81 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kf1(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // a.s81
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                wr0 wr0Var = (wr0) obj;
                xk1.A(wr0Var, "$listener");
                xk1.z(menuItem, "item");
                return ((Boolean) wr0Var.i(menuItem)).booleanValue();
            case 1:
                ActivityApplications activityApplications = (ActivityApplications) obj;
                ex0[] ex0VarArr = ActivityApplications.o;
                xk1.A(activityApplications, "this$0");
                xk1.z(menuItem, "it");
                return activityApplications.onOptionsItemSelected(menuItem);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityMiuiCloudProfile activityMiuiCloudProfile = (ActivityMiuiCloudProfile) obj;
                xk1.A(activityMiuiCloudProfile, "this$0");
                xk1.z(menuItem, "it");
                return activityMiuiCloudProfile.onOptionsItemSelected(menuItem);
            case 3:
                ActivityMiuiThermal activityMiuiThermal = (ActivityMiuiThermal) obj;
                ex0[] ex0VarArr2 = ActivityMiuiThermal.j;
                xk1.A(activityMiuiThermal, "this$0");
                xk1.z(menuItem, "it");
                return activityMiuiThermal.onOptionsItemSelected(menuItem);
            default:
                ActivityOplusORMS activityOplusORMS = (ActivityOplusORMS) obj;
                ex0[] ex0VarArr3 = ActivityOplusORMS.i;
                xk1.A(activityOplusORMS, "this$0");
                xk1.z(menuItem, "it");
                activityOplusORMS.onOptionsItemSelected(menuItem);
                return true;
        }
    }
}
