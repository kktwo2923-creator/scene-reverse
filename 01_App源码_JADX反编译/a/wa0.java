package a;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class wa0 extends ya0 implements n00, kz {
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(wa0.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public final g00 f;
    public final kz g;
    public Object h;
    public final Object i;

    public wa0(g00 g00Var, lz lzVar) {
        super(-1);
        this.f = g00Var;
        this.g = lzVar;
        this.h = xk1.e;
        c00 c00Var = lzVar.d;
        xk1.x(c00Var);
        Object k = c00Var.k(0, ap1.e);
        xk1.x(k);
        this.i = k;
    }

    @Override // a.ya0
    public final void a(Object obj, CancellationException cancellationException) {
        if (obj instanceof jx) {
            ((jx) obj).b.i(cancellationException);
        }
    }

    @Override // a.ya0
    public final kz b() {
        return this;
    }

    @Override // a.n00
    public final n00 f() {
        kz kzVar = this.g;
        if (kzVar instanceof n00) {
            return (n00) kzVar;
        }
        return null;
    }

    @Override // a.ya0
    public final Object g() {
        Object obj = this.h;
        this.h = xk1.e;
        return obj;
    }

    @Override // a.kz
    public final c00 h() {
        return this.g.h();
    }

    @Override // a.kz
    public final void j(Object obj) {
        kz kzVar = this.g;
        c00 h = kzVar.h();
        Throwable a2 = te1.a(obj);
        Object ixVar = a2 == null ? obj : new ix(a2, false);
        g00 g00Var = this.f;
        if (g00Var.j()) {
            this.h = ixVar;
            this.e = 0;
            g00Var.h(h, this);
            return;
        }
        me0 a3 = bp1.a();
        if (a3.e >= 4294967296L) {
            this.h = ixVar;
            this.e = 0;
            kq kqVar = a3.g;
            if (kqVar == null) {
                kqVar = new kq();
                a3.g = kqVar;
            }
            kqVar.addLast(this);
            return;
        }
        a3.n(true);
        try {
            c00 h2 = kzVar.h();
            Object P1 = xk1.P1(h2, this.i);
            try {
                kzVar.j(obj);
                while (a3.p()) {
                }
            } finally {
                xk1.k1(h2, P1);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f + ", " + q30.J1(this.g) + ']';
    }
}
