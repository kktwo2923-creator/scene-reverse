package a;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes.dex */
public final class z91 extends rd0 {
    final /* synthetic */ ba1 this$0;

    public z91(ba1 ba1Var) {
        this.this$0 = ba1Var;
    }

    @Override // a.rd0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        xk1.A(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i = xd1.d;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            xk1.y(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((xd1) findFragmentByTag).c = this.this$0.j;
        }
    }

    @Override // a.rd0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        xk1.A(activity, "activity");
        ba1 ba1Var = this.this$0;
        int i = ba1Var.d - 1;
        ba1Var.d = i;
        if (i == 0) {
            Handler handler = ba1Var.g;
            xk1.x(handler);
            handler.postDelayed(ba1Var.i, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        xk1.A(activity, "activity");
        x91.a(activity, new y91(this.this$0));
    }

    @Override // a.rd0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        xk1.A(activity, "activity");
        ba1 ba1Var = this.this$0;
        int i = ba1Var.c - 1;
        ba1Var.c = i;
        if (i == 0 && ba1Var.e) {
            ba1Var.h.e(dy0.ON_STOP);
            ba1Var.f = true;
        }
    }
}
