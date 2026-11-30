package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final /* synthetic */ class yf implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityStartSplash d;

    public /* synthetic */ yf(ActivityStartSplash activityStartSplash, int i) {
        this.c = i;
        this.d = activityStartSplash;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        ActivityStartSplash activityStartSplash = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc0 fc0Var = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.finishAfterTransition();
                break;
            case 1:
                fc0 fc0Var2 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.t(new xf(activityStartSplash, 4));
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                fc0 fc0Var3 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.t(new xf(activityStartSplash, 3));
                break;
            default:
                fc0 fc0Var4 = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                activityStartSplash.t(new xf(activityStartSplash, 6));
                break;
        }
    }
}
