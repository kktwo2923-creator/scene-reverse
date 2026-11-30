package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class p extends xk1 {
    public final AtomicReferenceFieldUpdater E;
    public final AtomicReferenceFieldUpdater F;
    public final AtomicReferenceFieldUpdater G;
    public final AtomicReferenceFieldUpdater H;
    public final AtomicReferenceFieldUpdater I;

    public p(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.E = atomicReferenceFieldUpdater;
        this.F = atomicReferenceFieldUpdater2;
        this.G = atomicReferenceFieldUpdater3;
        this.H = atomicReferenceFieldUpdater4;
        this.I = atomicReferenceFieldUpdater5;
    }

    @Override // a.xk1
    public final void V0(r rVar, r rVar2) {
        this.F.lazySet(rVar, rVar2);
    }

    @Override // a.xk1
    public final void W0(r rVar, Thread thread) {
        this.E.lazySet(rVar, thread);
    }

    @Override // a.xk1
    public final boolean t(s sVar, o oVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        o oVar2 = o.b;
        do {
            atomicReferenceFieldUpdater = this.H;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, oVar, oVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == oVar);
        return false;
    }

    @Override // a.xk1
    public final boolean u(s sVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.I;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == obj);
        return false;
    }

    @Override // a.xk1
    public final boolean v(s sVar, r rVar, r rVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.G;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, rVar, rVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == rVar);
        return false;
    }
}
