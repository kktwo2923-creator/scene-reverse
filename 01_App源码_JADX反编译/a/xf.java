package a;

import android.content.Context;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final /* synthetic */ class xf implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityStartSplash d;

    public /* synthetic */ xf(ActivityStartSplash activityStartSplash, int i) {
        this.c = i;
        this.d = activityStartSplash;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityStartSplash activityStartSplash = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc0 fc0Var = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                if (activityStartSplash.o().getVisibility() != 0) {
                    int top = activityStartSplash.p().getTop();
                    int top2 = activityStartSplash.q().getTop();
                    activityStartSplash.o().setAlpha(0.0f);
                    activityStartSplash.o().setVisibility(0);
                    activityStartSplash.o().getViewTreeObserver().addOnPreDrawListener(new vg(activityStartSplash, top, top2));
                    break;
                }
                break;
            case 1:
                fc0 fc0Var2 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                fq fqVar = Scene.e;
                nv1.M(new xf(activityStartSplash, 5));
                Context applicationContext = activityStartSplash.getApplicationContext();
                xk1.z(applicationContext, "applicationContext");
                c3 c3Var = new c3(applicationContext);
                if (!c3Var.c().getActivated()) {
                    q30.K0(q30.b(za0.b), null, new lg(c3Var, activityStartSplash, null), 3);
                    break;
                } else {
                    q30.K0(q30.b(za0.b), null, new ig(c3Var, activityStartSplash, null), 3);
                    break;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                fc0 fc0Var3 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.n();
                break;
            case 3:
                fc0 fc0Var4 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.k();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                fc0 fc0Var5 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.l();
                break;
            case 5:
                fc0 fc0Var6 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.r().setText(activityStartSplash.getString(R.string.user_activate_sync));
                break;
            default:
                fc0 fc0Var7 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.m();
                break;
        }
    }
}
