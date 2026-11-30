package a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class wd1 implements Application.ActivityLifecycleCallbacks {
    public static final vd1 Companion = new vd1();

    public static final void registerIn(Activity activity) {
        Companion.getClass();
        xk1.A(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new wd1());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        xk1.A(activity, "activity");
        int i = xd1.d;
        fc0.e(activity, dy0.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        xk1.A(activity, "activity");
        int i = xd1.d;
        fc0.e(activity, dy0.ON_RESUME);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        xk1.A(activity, "activity");
        int i = xd1.d;
        fc0.e(activity, dy0.ON_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
        xk1.A(activity, "activity");
        int i = xd1.d;
        fc0.e(activity, dy0.ON_DESTROY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        xk1.A(activity, "activity");
        int i = xd1.d;
        fc0.e(activity, dy0.ON_PAUSE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
        xk1.A(activity, "activity");
        int i = xd1.d;
        fc0.e(activity, dy0.ON_STOP);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        xk1.A(activity, "activity");
        xk1.A(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        xk1.A(activity, "activity");
    }
}
