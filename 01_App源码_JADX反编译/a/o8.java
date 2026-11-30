package a;

import android.view.MenuItem;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFiles;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;

/* loaded from: classes.dex */
public final /* synthetic */ class o8 implements s81 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o8(Object obj, Object obj2, Object obj3, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    /* JADX WARN: Type inference failed for: r14v6, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    @Override // a.s81
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        int i2 = 1;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                w51 w51Var = (w51) obj3;
                ff1 ff1Var = (ff1) obj2;
                ActivityFiles activityFiles = (ActivityFiles) obj;
                xk1.A(w51Var, "$fileOpen");
                xk1.A(ff1Var, "$file");
                xk1.A(activityFiles, "this$0");
                if (menuItem.getItemId() != R.id.mode_open) {
                    if (menuItem.getItemId() == R.id.mode_run) {
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle(ff1Var.b);
                        runnableNode.setDesc("sh '" + ff1Var.c + "'");
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(11);
                        nt ntVar2 = new nt(12);
                        String str = "sh '" + ff1Var.c + "'";
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, str, null, false);
                        h.W(activityFiles.getSupportFragmentManager(), "");
                        h.V(false);
                        break;
                    }
                } else {
                    w51Var.e(ff1Var);
                    break;
                }
                break;
            default:
                ActivityMiuiCloudProfile activityMiuiCloudProfile = (ActivityMiuiCloudProfile) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                ex0[] ex0VarArr = ActivityMiuiCloudProfile.v;
                xk1.A(activityMiuiCloudProfile, "this$0");
                xk1.A(str2, "$db");
                xk1.A(str3, "$configName");
                i9 i9Var = new i9(activityMiuiCloudProfile, i2, menuItem);
                int i3 = w80.f674a;
                q30.K0(q30.c0(activityMiuiCloudProfile), za0.b, new ec(activityMiuiCloudProfile, str2, str3, nv1.K(activityMiuiCloudProfile, null), i9Var, null), 2);
                break;
        }
        return true;
    }
}
