package a;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class gu extends ya0 implements fu, n00 {
    public static final AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(gu.class, "_decisionAndIndex");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(gu.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(gu.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;
    public final kz f;
    public final c00 g;

    public gu(kz kzVar) {
        super(1);
        this.f = kzVar;
        this.g = kzVar.h();
        this._decisionAndIndex = 536870911;
        this._state = d3.c;
    }

    public static void t(cu cuVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + cuVar + ", already has " + obj).toString());
    }

    public static void w(gu guVar, Object obj, int i2) {
        guVar.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj2 = atomicReferenceFieldUpdater.get(guVar);
            if (!(obj2 instanceof f51)) {
                if (obj2 instanceof ju) {
                    ju juVar = (ju) obj2;
                    juVar.getClass();
                    if (ju.c.compareAndSet(juVar, 0, 1)) {
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object y = y((f51) obj2, obj, i2, null);
            while (!atomicReferenceFieldUpdater.compareAndSet(guVar, obj2, y)) {
                if (atomicReferenceFieldUpdater.get(guVar) != obj2) {
                    break;
                }
            }
            if (!guVar.s()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
                cb0 cb0Var = (cb0) atomicReferenceFieldUpdater2.get(guVar);
                if (cb0Var != null) {
                    cb0Var.c();
                    atomicReferenceFieldUpdater2.set(guVar, e51.c);
                }
            }
            guVar.m(i2);
            return;
        }
    }

    public static Object y(f51 f51Var, Object obj, int i2, wr0 wr0Var) {
        if ((obj instanceof ix) || !q30.A0(i2)) {
            return obj;
        }
        if (wr0Var != null || (f51Var instanceof cu)) {
            return new gx(obj, f51Var instanceof cu ? (cu) f51Var : null, wr0Var, (CancellationException) null, 16);
        }
        return obj;
    }

    @Override // a.ya0
    public final void a(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof f51) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof ix) {
                return;
            }
            if (!(obj2 instanceof gx)) {
                gx gxVar = new gx(obj2, (cu) null, (wr0) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, gxVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            gx gxVar2 = (gx) obj2;
            if (!(!(gxVar2.e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            gx a2 = gx.a(gxVar2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            cu cuVar = gxVar2.b;
            if (cuVar != null) {
                i(cuVar, cancellationException);
            }
            wr0 wr0Var = gxVar2.c;
            if (wr0Var != null) {
                k(wr0Var, cancellationException);
                return;
            }
            return;
        }
    }

    @Override // a.ya0
    public final kz b() {
        return this.f;
    }

    @Override // a.ya0
    public final Throwable c(Object obj) {
        Throwable c = super.c(obj);
        if (c != null) {
            return c;
        }
        return null;
    }

    @Override // a.ya0
    public final Object d(Object obj) {
        return obj instanceof gx ? ((gx) obj).f199a : obj;
    }

    @Override // a.n00
    public final n00 f() {
        kz kzVar = this.f;
        if (kzVar instanceof n00) {
            return (n00) kzVar;
        }
        return null;
    }

    @Override // a.ya0
    public final Object g() {
        return i.get(this);
    }

    @Override // a.kz
    public final c00 h() {
        return this.g;
    }

    public final void i(cu cuVar, Throwable th) {
        try {
            cuVar.a(th);
        } catch (Throwable th2) {
            q30.r0(this.g, new sm0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // a.kz
    public final void j(Object obj) {
        Throwable a2 = te1.a(obj);
        if (a2 != null) {
            obj = new ix(a2, false);
        }
        w(this, obj, this.e);
    }

    public final void k(wr0 wr0Var, Throwable th) {
        try {
            wr0Var.i(th);
        } catch (Throwable th2) {
            q30.r0(this.g, new sm0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof f51) {
                ju juVar = new ju(this, th, obj instanceof cu);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, juVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                if (((f51) obj) instanceof cu) {
                    i((cu) obj, th);
                }
                if (!s()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
                    cb0 cb0Var = (cb0) atomicReferenceFieldUpdater2.get(this);
                    if (cb0Var != null) {
                        cb0Var.c();
                        atomicReferenceFieldUpdater2.set(this, e51.c);
                    }
                }
                m(this.e);
                return;
            }
            return;
        }
    }

    public final void m(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = h;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z = i2 == 4;
                kz kzVar = this.f;
                if (z || !(kzVar instanceof wa0) || q30.A0(i2) != q30.A0(this.e)) {
                    q30.q1(this, kzVar, z);
                    return;
                }
                g00 g00Var = ((wa0) kzVar).f;
                c00 h2 = kzVar.h();
                if (g00Var.j()) {
                    g00Var.h(h2, this);
                    return;
                }
                me0 a2 = bp1.a();
                if (a2.e >= 4294967296L) {
                    kq kqVar = a2.g;
                    if (kqVar == null) {
                        kqVar = new kq();
                        a2.g = kqVar;
                    }
                    kqVar.addLast(this);
                    return;
                }
                a2.n(true);
                try {
                    q30.q1(this, kzVar, true);
                    do {
                    } while (a2.p());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public Throwable n(uw0 uw0Var) {
        return uw0Var.w();
    }

    public final Object o() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean s = s();
        do {
            atomicIntegerFieldUpdater = h;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (s) {
                    v();
                }
                Object obj = i.get(this);
                if (obj instanceof ix) {
                    throw ((ix) obj).f263a;
                }
                if (q30.A0(this.e)) {
                    lw0 lw0Var = (lw0) this.g.g(mz.f);
                    if (lw0Var != null && !lw0Var.a()) {
                        CancellationException w = ((uw0) lw0Var).w();
                        a(obj, w);
                        throw w;
                    }
                }
                return d(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((cb0) j.get(this)) == null) {
            q();
        }
        if (s) {
            v();
        }
        return m00.c;
    }

    public final void p() {
        cb0 q = q();
        if (q != null && (!(i.get(this) instanceof f51))) {
            q.c();
            j.set(this, e51.c);
        }
    }

    public final cb0 q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        lw0 lw0Var = (lw0) this.g.g(mz.f);
        if (lw0Var == null) {
            return null;
        }
        cb0 y0 = q30.y0(lw0Var, true, new tv(this), 2);
        do {
            atomicReferenceFieldUpdater = j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, y0)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return y0;
    }

    public final void r(wr0 wr0Var) {
        cu db0Var = wr0Var instanceof cu ? (cu) wr0Var : new db0(1, wr0Var);
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof d3) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, db0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof cu) {
                t(db0Var, obj);
                throw null;
            }
            boolean z = obj instanceof ix;
            if (z) {
                ix ixVar = (ix) obj;
                ixVar.getClass();
                if (!ix.b.compareAndSet(ixVar, 0, 1)) {
                    t(db0Var, obj);
                    throw null;
                }
                if (obj instanceof ju) {
                    if (!z) {
                        ixVar = null;
                    }
                    i(db0Var, ixVar != null ? ixVar.f263a : null);
                    return;
                }
                return;
            }
            if (!(obj instanceof gx)) {
                gx gxVar = new gx(obj, db0Var, (wr0) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, gxVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            gx gxVar2 = (gx) obj;
            if (gxVar2.b != null) {
                t(db0Var, obj);
                throw null;
            }
            Throwable th = gxVar2.e;
            if (th != null) {
                i(db0Var, th);
                return;
            }
            gx a2 = gx.a(gxVar2, db0Var, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    public final boolean s() {
        if (this.e == 2) {
            kz kzVar = this.f;
            xk1.y(kzVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (wa0.j.get((wa0) kzVar) != null) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(u());
        sb.append('(');
        sb.append(q30.J1(this.f));
        sb.append("){");
        Object obj = i.get(this);
        sb.append(obj instanceof f51 ? "Active" : obj instanceof ju ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(q30.a0(this));
        return sb.toString();
    }

    public String u() {
        return "CancellableContinuation";
    }

    public final void v() {
        kz kzVar = this.f;
        Throwable th = null;
        wa0 wa0Var = kzVar instanceof wa0 ? (wa0) kzVar : null;
        if (wa0Var != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wa0.j;
                Object obj = atomicReferenceFieldUpdater.get(wa0Var);
                up1 up1Var = xk1.f;
                if (obj == up1Var) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(wa0Var, up1Var, this)) {
                        if (atomicReferenceFieldUpdater.get(wa0Var) != up1Var) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(wa0Var, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(wa0Var) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
            cb0 cb0Var = (cb0) atomicReferenceFieldUpdater2.get(this);
            if (cb0Var != null) {
                cb0Var.c();
                atomicReferenceFieldUpdater2.set(this, e51.c);
            }
            l(th);
        }
    }

    public final void x(g00 g00Var) {
        ur1 ur1Var = ur1.f627a;
        kz kzVar = this.f;
        wa0 wa0Var = kzVar instanceof wa0 ? (wa0) kzVar : null;
        w(this, ur1Var, (wa0Var != null ? wa0Var.f : null) == g00Var ? 4 : this.e);
    }
}
