package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class lz extends nr {
    public final c00 d;
    public transient kz e;

    public lz(kz kzVar) {
        this(kzVar, kzVar != null ? kzVar.h() : null);
    }

    public lz(kz kzVar, c00 c00Var) {
        super(kzVar);
        this.d = c00Var;
    }

    @Override // a.kz
    public final c00 h() {
        c00 c00Var = this.d;
        xk1.x(c00Var);
        return c00Var;
    }

    @Override // a.nr
    public final void k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        kz kzVar = this.e;
        if (kzVar != null && kzVar != this) {
            c00 c00Var = this.d;
            xk1.x(c00Var);
            a00 g = c00Var.g(mz.c);
            xk1.x(g);
            wa0 wa0Var = (wa0) kzVar;
            do {
                atomicReferenceFieldUpdater = wa0.j;
            } while (atomicReferenceFieldUpdater.get(wa0Var) == xk1.f);
            Object obj = atomicReferenceFieldUpdater.get(wa0Var);
            gu guVar = obj instanceof gu ? (gu) obj : null;
            if (guVar != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = gu.j;
                cb0 cb0Var = (cb0) atomicReferenceFieldUpdater2.get(guVar);
                if (cb0Var != null) {
                    cb0Var.c();
                    atomicReferenceFieldUpdater2.set(guVar, e51.c);
                }
            }
        }
        this.e = hx.c;
    }
}
