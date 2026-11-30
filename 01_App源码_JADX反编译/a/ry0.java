package a;

import android.view.View;

/* loaded from: classes.dex */
public final class ry0 {

    /* renamed from: a, reason: collision with root package name */
    public m61 f529a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public ry0() {
        d();
    }

    public final void a() {
        this.c = this.d ? this.f529a.h() : this.f529a.i();
    }

    public final void b(View view, int i) {
        if (this.d) {
            this.c = this.f529a.k() + this.f529a.d(view);
        } else {
            this.c = this.f529a.f(view);
        }
        this.b = i;
    }

    public final void c(View view, int i) {
        int k = this.f529a.k();
        if (k >= 0) {
            b(view, i);
            return;
        }
        this.b = i;
        if (!this.d) {
            int f = this.f529a.f(view);
            int i2 = f - this.f529a.i();
            this.c = f;
            if (i2 > 0) {
                int h = (this.f529a.h() - Math.min(0, (this.f529a.h() - k) - this.f529a.d(view))) - (this.f529a.e(view) + f);
                if (h < 0) {
                    this.c -= Math.min(i2, -h);
                    return;
                }
                return;
            }
            return;
        }
        int h2 = (this.f529a.h() - k) - this.f529a.d(view);
        this.c = this.f529a.h() - h2;
        if (h2 > 0) {
            int e = this.c - this.f529a.e(view);
            int i3 = this.f529a.i();
            int min = e - (Math.min(this.f529a.f(view) - i3, 0) + i3);
            if (min < 0) {
                this.c = Math.min(h2, -min) + this.c;
            }
        }
    }

    public final void d() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
