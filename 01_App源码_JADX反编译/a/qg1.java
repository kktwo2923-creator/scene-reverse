package a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.omarea.Scene;

/* loaded from: classes.dex */
public final class qg1 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        xk1.A(activity, "activity");
        fq fqVar = Scene.e;
        if (xk1.g(Scene.i, activity)) {
            Scene.i = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        xk1.A(activity, "activity");
        fq fqVar = Scene.e;
        Scene.i = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        xk1.A(activity, "activity");
        xk1.A(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        xk1.A(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        xk1.A(activity, "activity");
        fq fqVar = Scene.e;
        if (xk1.g(Scene.i, activity)) {
            Scene.i = null;
        }
    }
}
