package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class tw0 extends vq {
    public final k01 b;
    public k01 c;
    public final /* synthetic */ uw0 d;
    public final /* synthetic */ Object e;

    public tw0(k01 k01Var, uw0 uw0Var, Object obj) {
        this.d = uw0Var;
        this.e = obj;
        this.b = k01Var;
    }

    @Override // a.vq
    public final void b(Object obj, Object obj2) {
        k01 k01Var = (k01) obj;
        boolean z = obj2 == null;
        k01 k01Var2 = this.b;
        k01 k01Var3 = z ? k01Var2 : this.c;
        if (k01Var3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k01.c;
            while (!atomicReferenceFieldUpdater.compareAndSet(k01Var, this, k01Var3)) {
                if (atomicReferenceFieldUpdater.get(k01Var) != this) {
                    return;
                }
            }
            if (z) {
                k01 k01Var4 = this.c;
                xk1.x(k01Var4);
                k01Var2.j(k01Var4);
            }
        }
    }

    @Override // a.vq
    public final up1 c(Object obj) {
        if (this.d.C() == this.e) {
            return null;
        }
        return q30.q;
    }
}
