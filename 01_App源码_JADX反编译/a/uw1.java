package a;

import android.view.WindowInsetsAnimation;

/* loaded from: classes.dex */
public final class uw1 extends vw1 {
    public final WindowInsetsAnimation e;

    public uw1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // a.vw1
    public final long a() {
        long durationMillis;
        durationMillis = this.e.getDurationMillis();
        return durationMillis;
    }

    @Override // a.vw1
    public final float b() {
        float interpolatedFraction;
        interpolatedFraction = this.e.getInterpolatedFraction();
        return interpolatedFraction;
    }

    @Override // a.vw1
    public final int c() {
        int typeMask;
        typeMask = this.e.getTypeMask();
        return typeMask;
    }

    @Override // a.vw1
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
