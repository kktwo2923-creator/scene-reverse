package a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class zt0 extends y01 implements u40 {
    private volatile zt0 _immediate;
    public final Handler e;
    public final String f;
    public final boolean g;
    public final zt0 h;

    public zt0(Handler handler) {
        this(handler, null, false);
    }

    public zt0(Handler handler, String str, boolean z) {
        this.e = handler;
        this.f = str;
        this.g = z;
        this._immediate = z ? this : null;
        zt0 zt0Var = this._immediate;
        if (zt0Var == null) {
            zt0Var = new zt0(handler, str, true);
            this._immediate = zt0Var;
        }
        this.h = zt0Var;
    }

    @Override // a.u40
    public final cb0 b(long j, final Runnable runnable, c00 c00Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.e.postDelayed(runnable, j)) {
            return new cb0() { // from class: a.yt0
                @Override // a.cb0
                public final void c() {
                    zt0.this.e.removeCallbacks(runnable);
                }
            };
        }
        l(c00Var, runnable);
        return e51.c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zt0) && ((zt0) obj).e == this.e;
    }

    @Override // a.u40
    public final void f(long j, gu guVar) {
        i2 i2Var = new i2(guVar, this, 15);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.e.postDelayed(i2Var, j)) {
            guVar.r(new ef1(this, 12, i2Var));
        } else {
            l(guVar.g, i2Var);
        }
    }

    @Override // a.g00
    public final void h(c00 c00Var, Runnable runnable) {
        if (this.e.post(runnable)) {
            return;
        }
        l(c00Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.e);
    }

    @Override // a.g00
    public final boolean j() {
        return (this.g && xk1.g(Looper.myLooper(), this.e.getLooper())) ? false : true;
    }

    public final void l(c00 c00Var, Runnable runnable) {
        q30.j(c00Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        za0.b.h(c00Var, runnable);
    }

    @Override // a.g00
    public final String toString() {
        zt0 zt0Var;
        String str;
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        if (this == y01Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                zt0Var = ((zt0) y01Var).h;
            } catch (UnsupportedOperationException unused) {
                zt0Var = null;
            }
            str = this == zt0Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f;
        if (str2 == null) {
            str2 = this.e.toString();
        }
        return this.g ? wk1.e(str2, ".immediate") : str2;
    }
}
