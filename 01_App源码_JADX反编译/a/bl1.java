package a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public final class bl1 {
    public static bl1 e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f52a = new Object();
    public final Handler b = new Handler(Looper.getMainLooper(), new zk1(this));
    public al1 c;
    public al1 d;

    public static bl1 b() {
        if (e == null) {
            e = new bl1();
        }
        return e;
    }

    public final boolean a(al1 al1Var, int i) {
        xr xrVar = (xr) al1Var.f25a.get();
        if (xrVar == null) {
            return false;
        }
        this.b.removeCallbacksAndMessages(al1Var);
        Handler handler = as.x;
        handler.sendMessage(handler.obtainMessage(1, i, 0, xrVar.f723a));
        return true;
    }

    public final boolean c(xr xrVar) {
        al1 al1Var = this.c;
        return (al1Var == null || xrVar == null || al1Var.f25a.get() != xrVar) ? false : true;
    }

    public final void d(xr xrVar) {
        synchronized (this.f52a) {
            try {
                if (c(xrVar)) {
                    al1 al1Var = this.c;
                    if (!al1Var.c) {
                        al1Var.c = true;
                        this.b.removeCallbacksAndMessages(al1Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(xr xrVar) {
        synchronized (this.f52a) {
            try {
                if (c(xrVar)) {
                    al1 al1Var = this.c;
                    if (al1Var.c) {
                        al1Var.c = false;
                        f(al1Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(al1 al1Var) {
        int i = al1Var.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        Handler handler = this.b;
        handler.removeCallbacksAndMessages(al1Var);
        handler.sendMessageDelayed(Message.obtain(handler, 0, al1Var), i);
    }

    public final void g() {
        al1 al1Var = this.d;
        if (al1Var != null) {
            this.c = al1Var;
            this.d = null;
            xr xrVar = (xr) al1Var.f25a.get();
            if (xrVar == null) {
                this.c = null;
            } else {
                Handler handler = as.x;
                handler.sendMessage(handler.obtainMessage(0, xrVar.f723a));
            }
        }
    }
}
