package a;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class ys extends f {
    public final Thread f;
    public final me0 g;

    public ys(c00 c00Var, Thread thread, me0 me0Var) {
        super(c00Var, true);
        this.f = thread;
        this.g = me0Var;
    }

    @Override // a.uw0
    public final void m(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f;
        if (xk1.g(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
