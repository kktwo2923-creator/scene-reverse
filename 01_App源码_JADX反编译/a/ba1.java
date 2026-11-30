package a;

import android.os.Handler;

/* loaded from: classes.dex */
public final class ba1 implements ly0 {
    public static final ba1 k = new ba1();
    public int c;
    public int d;
    public Handler g;
    public boolean e = true;
    public boolean f = true;
    public final androidx.lifecycle.a h = new androidx.lifecycle.a(this);
    public final lx i = new lx(3, this);
    public final aa1 j = new aa1(this);

    public final void a() {
        int i = this.d + 1;
        this.d = i;
        if (i == 1) {
            if (this.e) {
                this.h.e(dy0.ON_RESUME);
                this.e = false;
            } else {
                Handler handler = this.g;
                xk1.x(handler);
                handler.removeCallbacks(this.i);
            }
        }
    }

    @Override // a.ly0
    public final fy0 getLifecycle() {
        return this.h;
    }
}
