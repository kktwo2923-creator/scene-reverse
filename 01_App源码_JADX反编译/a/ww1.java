package a;

import android.os.Build;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public final class ww1 {

    /* renamed from: a, reason: collision with root package name */
    public vw1 f694a;

    public ww1(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f694a = new uw1(d0.k(i, interpolator, j));
        } else {
            this.f694a = new sw1(i, interpolator, j);
        }
    }
}
