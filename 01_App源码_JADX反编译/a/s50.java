package a;

import android.app.Activity;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class s50 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ e60 d;

    public /* synthetic */ s50(e60 e60Var, int i) {
        this.c = i;
        this.d = e60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        e60 e60Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(e60Var, "this$0");
                Iterator it = e60Var.b.iterator();
                while (it.hasNext()) {
                    e60Var.i(((AppInfo) it.next()).getPackageName());
                }
                e60Var.c.a();
                break;
            case 1:
                xk1.A(e60Var, "this$0");
                if (!e60.m() || xk1.K0() || (!e60.n("/system/app") && !e60.n("/system/priv-app"))) {
                    e60Var.a();
                    break;
                } else {
                    int i2 = w80.f674a;
                    Activity activity = e60Var.f127a;
                    String string = activity.getString(R.string.apps_op_magisk_clash);
                    xk1.z(string, "context.getString(R.string.apps_op_magisk_clash)");
                    String string2 = activity.getString(R.string.apps_op_magisk_clash_desc);
                    xk1.z(string2, "context.getString(R.stri…pps_op_magisk_clash_desc)");
                    String string3 = activity.getString(R.string.btn_continue);
                    xk1.z(string3, "context.getString(R.string.btn_continue)");
                    nv1.g(activity, string, string2, new t80(string3, new s50(e60Var, 2), 4), null);
                    break;
                }
                break;
            default:
                xk1.A(e60Var, "this$0");
                e60Var.a();
                break;
        }
    }
}
