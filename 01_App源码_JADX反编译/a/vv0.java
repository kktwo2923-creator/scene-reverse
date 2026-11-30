package a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class vv0 extends nw0 {
    public static final AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(vv0.class, "_invoked");
    private volatile int _invoked;
    public final wr0 g;

    public vv0(pw0 pw0Var) {
        this.g = pw0Var;
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        o((Throwable) obj);
        return ur1.f627a;
    }

    @Override // a.pw0
    public final void o(Throwable th) {
        if (h.compareAndSet(this, 0, 1)) {
            this.g.i(th);
        }
    }
}
