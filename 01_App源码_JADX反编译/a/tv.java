package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class tv extends nw0 {
    public final gu g;

    public tv(gu guVar) {
        this.g = guVar;
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        o((Throwable) obj);
        return ur1.f627a;
    }

    @Override // a.pw0
    public final void o(Throwable th) {
        uw0 n = n();
        gu guVar = this.g;
        Throwable n2 = guVar.n(n);
        if (guVar.s()) {
            kz kzVar = guVar.f;
            xk1.y(kzVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            wa0 wa0Var = (wa0) kzVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wa0.j;
                Object obj = atomicReferenceFieldUpdater.get(wa0Var);
                up1 up1Var = xk1.f;
                if (!xk1.g(obj, up1Var)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(wa0Var, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(wa0Var) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(wa0Var, up1Var, n2)) {
                    if (atomicReferenceFieldUpdater.get(wa0Var) != up1Var) {
                        break;
                    }
                }
                return;
            }
        }
        guVar.l(n2);
        if (guVar.s()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = gu.j;
        cb0 cb0Var = (cb0) atomicReferenceFieldUpdater2.get(guVar);
        if (cb0Var == null) {
            return;
        }
        cb0Var.c();
        atomicReferenceFieldUpdater2.set(guVar, e51.c);
    }
}
