package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class pw0 extends k01 implements cb0, yu0, wr0 {
    public uw0 f;

    @Override // a.yu0
    public final boolean a() {
        return true;
    }

    @Override // a.cb0
    public final void c() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        uw0 n = n();
        while (true) {
            Object C = n.C();
            if (C instanceof pw0) {
                if (C != this) {
                    return;
                }
                qd0 qd0Var = xk1.o;
                do {
                    atomicReferenceFieldUpdater2 = uw0.c;
                    if (atomicReferenceFieldUpdater2.compareAndSet(n, C, qd0Var)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(n) == C);
            } else {
                if (!(C instanceof yu0) || ((yu0) C).f() == null) {
                    return;
                }
                while (true) {
                    Object k = k();
                    if (k instanceof ud1) {
                        k01 k01Var = ((ud1) k).f613a;
                        return;
                    }
                    if (k == this) {
                        return;
                    }
                    xk1.y(k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    k01 k01Var2 = (k01) k;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = k01.e;
                    ud1 ud1Var = (ud1) atomicReferenceFieldUpdater3.get(k01Var2);
                    if (ud1Var == null) {
                        ud1Var = new ud1(k01Var2);
                        atomicReferenceFieldUpdater3.lazySet(k01Var2, ud1Var);
                    }
                    do {
                        atomicReferenceFieldUpdater = k01.c;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, k, ud1Var)) {
                            k01Var2.h();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == k);
                }
            }
        }
    }

    @Override // a.yu0
    public final d51 f() {
        return null;
    }

    public final uw0 n() {
        uw0 uw0Var = this.f;
        if (uw0Var != null) {
            return uw0Var;
        }
        xk1.C1("job");
        throw null;
    }

    public abstract void o(Throwable th);

    @Override // a.k01
    public final String toString() {
        return getClass().getSimpleName() + '@' + q30.a0(this) + "[job@" + q30.a0(n()) + ']';
    }
}
