package a;

import android.app.Activity;

/* loaded from: classes.dex */
public final class y91 extends rd0 {
    final /* synthetic */ ba1 this$0;

    public y91(ba1 ba1Var) {
        this.this$0 = ba1Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        xk1.A(activity, "activity");
        this.this$0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        xk1.A(activity, "activity");
        ba1 ba1Var = this.this$0;
        int i = ba1Var.c + 1;
        ba1Var.c = i;
        if (i == 1 && ba1Var.f) {
            ba1Var.h.e(dy0.ON_START);
            ba1Var.f = false;
        }
    }
}
