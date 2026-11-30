package a;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public abstract class ya0 extends on1 {
    public int e;

    public ya0(int i) {
        super(0L, sn1.g);
        this.e = i;
    }

    public abstract void a(Object obj, CancellationException cancellationException);

    public abstract kz b();

    public Throwable c(Object obj) {
        ix ixVar = obj instanceof ix ? (ix) obj : null;
        if (ixVar != null) {
            return ixVar.f263a;
        }
        return null;
    }

    public Object d(Object obj) {
        return obj;
    }

    public final void e(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            xk1.b(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        xk1.x(th);
        q30.r0(b().h(), new g51("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = ur1.f627a;
        fc0 fc0Var = this.d;
        try {
            kz b = b();
            xk1.y(b, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            wa0 wa0Var = (wa0) b;
            kz kzVar = wa0Var.g;
            Object obj2 = wa0Var.i;
            c00 h = kzVar.h();
            Object P1 = xk1.P1(h, obj2);
            sr1 K1 = P1 != xk1.x ? q30.K1(kzVar, h, P1) : null;
            try {
                c00 h2 = kzVar.h();
                Object g = g();
                Throwable c = c(g);
                lw0 lw0Var = (c == null && q30.A0(this.e)) ? (lw0) h2.g(mz.f) : null;
                if (lw0Var != null && !lw0Var.a()) {
                    CancellationException w = ((uw0) lw0Var).w();
                    a(g, w);
                    kzVar.j(xk1.R(w));
                } else if (c != null) {
                    kzVar.j(xk1.R(c));
                } else {
                    kzVar.j(d(g));
                }
                if (K1 == null || K1.T()) {
                    xk1.k1(h, P1);
                }
                try {
                    fc0Var.getClass();
                } catch (Throwable th) {
                    obj = xk1.R(th);
                }
                e(null, te1.a(obj));
            } catch (Throwable th2) {
                if (K1 == null || K1.T()) {
                    xk1.k1(h, P1);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                fc0Var.getClass();
            } catch (Throwable th4) {
                obj = xk1.R(th4);
            }
            e(th3, te1.a(obj));
        }
    }
}
