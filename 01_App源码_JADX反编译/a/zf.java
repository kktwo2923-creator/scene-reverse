package a;

import android.view.View;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final /* synthetic */ class zf implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ ActivityStartSplash e;

    public /* synthetic */ zf(u80 u80Var, ActivityStartSplash activityStartSplash, int i) {
        this.c = i;
        this.d = u80Var;
        this.e = activityStartSplash;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        ActivityStartSplash activityStartSplash = this.e;
        u80 u80Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc0 fc0Var = ActivityStartSplash.q;
                xk1.A(u80Var, "$dialog");
                xk1.A(activityStartSplash, "this$0");
                u80Var.a();
                fq fqVar = Scene.e;
                nv1.E().edit().putBoolean("agreement_v6", true).apply();
                activityStartSplash.j();
                break;
            default:
                fc0 fc0Var2 = ActivityStartSplash.q;
                xk1.A(u80Var, "$dialog");
                xk1.A(activityStartSplash, "this$0");
                u80Var.a();
                activityStartSplash.n();
                break;
        }
    }
}
