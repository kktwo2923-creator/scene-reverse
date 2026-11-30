package a;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class vw1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f665a;
    public float b;
    public final Interpolator c;
    public final long d;

    public vw1(int i, Interpolator interpolator, long j) {
        this.f665a = i;
        this.c = interpolator;
        this.d = j;
    }

    public long a() {
        return this.d;
    }

    public float b() {
        Interpolator interpolator = this.c;
        return interpolator != null ? interpolator.getInterpolation(this.b) : this.b;
    }

    public int c() {
        return this.f665a;
    }

    public void d(float f) {
        this.b = f;
    }
}
