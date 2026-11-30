package a;

import android.view.ViewTreeObserver;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class vg implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ActivityStartSplash c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public vg(ActivityStartSplash activityStartSplash, int i, int i2) {
        this.c = activityStartSplash;
        this.d = i;
        this.e = i2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        fc0 fc0Var = ActivityStartSplash.q;
        ActivityStartSplash activityStartSplash = this.c;
        activityStartSplash.o().getViewTreeObserver().removeOnPreDrawListener(this);
        float f = 120 * activityStartSplash.getResources().getDisplayMetrics().density;
        activityStartSplash.p().setTranslationY(this.d - activityStartSplash.p().getTop());
        activityStartSplash.q().setTranslationY(this.e - activityStartSplash.q().getTop());
        activityStartSplash.o().setTranslationY(f);
        activityStartSplash.o().animate().translationY(0.0f).alpha(1.0f).setDuration(1400L).start();
        activityStartSplash.p().animate().translationY(0.0f).alpha(0.1f).setDuration(1400L).start();
        activityStartSplash.q().animate().translationY(0.0f).setDuration(1400L).start();
        return true;
    }
}
