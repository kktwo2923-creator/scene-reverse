package a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class oy0 extends g00 implements u40 {
    public static final AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(oy0.class, "runningWorkers");
    public final g00 e;
    public final int f;
    public final /* synthetic */ u40 g;
    public final l01 h;
    public final Object i;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public oy0(g00 g00Var, int i) {
        this.e = g00Var;
        this.f = i;
        u40 u40Var = g00Var instanceof u40 ? (u40) g00Var : null;
        this.g = u40Var == null ? x30.f699a : u40Var;
        this.h = new l01();
        this.i = new Object();
    }

    @Override // a.u40
    public final cb0 b(long j2, Runnable runnable, c00 c00Var) {
        return this.g.b(j2, runnable, c00Var);
    }

    @Override // a.u40
    public final void f(long j2, gu guVar) {
        this.g.f(j2, guVar);
    }

    @Override // a.g00
    public final void h(c00 c00Var, Runnable runnable) {
        this.h.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j;
        if (atomicIntegerFieldUpdater.get(this) < this.f) {
            synchronized (this.i) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable l = l();
                if (l == null) {
                    return;
                }
                this.e.h(this, new i2(this, 16, l));
            }
        }
    }

    public final Runnable l() {
        while (true) {
            Runnable runnable = (Runnable) this.h.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.i) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.h.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
