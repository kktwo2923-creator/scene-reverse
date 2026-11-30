package a;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
public abstract class x91 {
    public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        xk1.A(activity, "activity");
        xk1.A(activityLifecycleCallbacks, "callback");
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
