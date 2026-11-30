package a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class uw0 implements lw0, yv, p71 {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(uw0.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(uw0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public uw0(boolean z) {
        this._state = z ? xk1.o : xk1.n;
    }

    public static vv K(k01 k01Var) {
        while (k01Var.m()) {
            k01 h = k01Var.h();
            if (h == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k01.d;
                Object obj = atomicReferenceFieldUpdater.get(k01Var);
                while (true) {
                    k01Var = (k01) obj;
                    if (!k01Var.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(k01Var);
                }
            } else {
                k01Var = h;
            }
        }
        while (true) {
            k01Var = k01Var.l();
            if (!k01Var.m()) {
                if (k01Var instanceof vv) {
                    return (vv) k01Var;
                }
                if (k01Var instanceof d51) {
                    return null;
                }
            }
        }
    }

    public static String Q(Object obj) {
        if (!(obj instanceof sw0)) {
            return obj instanceof yu0 ? ((yu0) obj).a() ? "Active" : "New" : obj instanceof ix ? "Cancelled" : "Completed";
        }
        sw0 sw0Var = (sw0) obj;
        return sw0Var.d() ? "Cancelling" : sw0Var.e() ? "Completing" : "Active";
    }

    public boolean A() {
        return this instanceof fx;
    }

    public final d51 B(yu0 yu0Var) {
        d51 f = yu0Var.f();
        if (f != null) {
            return f;
        }
        if (yu0Var instanceof qd0) {
            return new d51();
        }
        if (yu0Var instanceof pw0) {
            O((pw0) yu0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + yu0Var).toString());
    }

    public final Object C() {
        while (true) {
            Object obj = c.get(this);
            if (!(obj instanceof l61)) {
                return obj;
            }
            ((l61) obj).a(this);
        }
    }

    public boolean D(Throwable th) {
        return false;
    }

    public void E(sm0 sm0Var) {
        throw sm0Var;
    }

    public final void F(lw0 lw0Var) {
        int P;
        e51 e51Var = e51.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        if (lw0Var == null) {
            atomicReferenceFieldUpdater.set(this, e51Var);
            return;
        }
        uw0 uw0Var = (uw0) lw0Var;
        do {
            P = uw0Var.P(uw0Var.C());
            if (P == 0) {
                break;
            }
        } while (P != 1);
        uv uvVar = (uv) q30.y0(uw0Var, true, new vv(this), 2);
        atomicReferenceFieldUpdater.set(this, uvVar);
        if (!(C() instanceof yu0)) {
            uvVar.c();
            atomicReferenceFieldUpdater.set(this, e51Var);
        }
    }

    public final cb0 G(boolean z, boolean z2, pw0 pw0Var) {
        pw0 pw0Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable th;
        if (z) {
            pw0Var2 = pw0Var instanceof nw0 ? (nw0) pw0Var : null;
            if (pw0Var2 == null) {
                pw0Var2 = new vv0(pw0Var);
            }
        } else {
            pw0Var2 = pw0Var;
        }
        pw0Var2.f = this;
        while (true) {
            Object C = C();
            if (C instanceof qd0) {
                qd0 qd0Var = (qd0) C;
                if (qd0Var.c) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, C, pw0Var2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != C) {
                            break;
                        }
                    }
                    return pw0Var2;
                }
                d51 d51Var = new d51();
                yu0 xu0Var = qd0Var.c ? d51Var : new xu0(d51Var);
                do {
                    atomicReferenceFieldUpdater = c;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, qd0Var, xu0Var)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == qd0Var);
            } else {
                if (!(C instanceof yu0)) {
                    if (z2) {
                        ix ixVar = C instanceof ix ? (ix) C : null;
                        pw0Var.i(ixVar != null ? ixVar.f263a : null);
                    }
                    return e51.c;
                }
                d51 f = ((yu0) C).f();
                if (f == null) {
                    xk1.y(C, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    O((pw0) C);
                } else {
                    cb0 cb0Var = e51.c;
                    if (z && (C instanceof sw0)) {
                        synchronized (C) {
                            try {
                                th = ((sw0) C).c();
                                if (th != null) {
                                    if ((pw0Var instanceof vv) && !((sw0) C).e()) {
                                    }
                                }
                                if (l(C, f, pw0Var2)) {
                                    if (th == null) {
                                        return pw0Var2;
                                    }
                                    cb0Var = pw0Var2;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z2) {
                            pw0Var.i(th);
                        }
                        return cb0Var;
                    }
                    if (l(C, f, pw0Var2)) {
                        return pw0Var2;
                    }
                }
            }
        }
    }

    public boolean H() {
        return this instanceof ys;
    }

    public final Object I(Object obj) {
        Object R;
        do {
            R = R(C(), obj);
            if (R == xk1.i) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ix ixVar = obj instanceof ix ? (ix) obj : null;
                throw new IllegalStateException(str, ixVar != null ? ixVar.f263a : null);
            }
        } while (R == xk1.k);
        return R;
    }

    public String J() {
        return getClass().getSimpleName();
    }

    public final void L(d51 d51Var, Throwable th) {
        Object k = d51Var.k();
        xk1.y(k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        sm0 sm0Var = null;
        for (k01 k01Var = (k01) k; !xk1.g(k01Var, d51Var); k01Var = k01Var.l()) {
            if (k01Var instanceof nw0) {
                pw0 pw0Var = (pw0) k01Var;
                try {
                    pw0Var.o(th);
                } catch (Throwable th2) {
                    if (sm0Var != null) {
                        xk1.b(sm0Var, th2);
                    } else {
                        sm0Var = new sm0("Exception in completion handler " + pw0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (sm0Var != null) {
            E(sm0Var);
        }
        q(th);
    }

    public void M(Object obj) {
    }

    public void N() {
    }

    public final void O(pw0 pw0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d51 d51Var = new d51();
        pw0Var.getClass();
        k01.d.lazySet(d51Var, pw0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k01.c;
        atomicReferenceFieldUpdater2.lazySet(d51Var, pw0Var);
        loop0: while (true) {
            if (pw0Var.k() == pw0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(pw0Var, pw0Var, d51Var)) {
                    if (atomicReferenceFieldUpdater2.get(pw0Var) != pw0Var) {
                        break;
                    }
                }
                d51Var.j(pw0Var);
                break loop0;
            }
            break;
        }
        k01 l = pw0Var.l();
        do {
            atomicReferenceFieldUpdater = c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, pw0Var, l)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == pw0Var);
    }

    public final int P(Object obj) {
        boolean z = obj instanceof qd0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        if (z) {
            if (((qd0) obj).c) {
                return 0;
            }
            qd0 qd0Var = xk1.o;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, qd0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            N();
            return 1;
        }
        if (!(obj instanceof xu0)) {
            return 0;
        }
        d51 d51Var = ((xu0) obj).c;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, d51Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        N();
        return 1;
    }

    public final Object R(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof yu0)) {
            return xk1.i;
        }
        if (((obj instanceof qd0) || (obj instanceof pw0)) && !(obj instanceof vv) && !(obj2 instanceof ix)) {
            yu0 yu0Var = (yu0) obj;
            Object zu0Var = obj2 instanceof yu0 ? new zu0((yu0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = c;
                if (atomicReferenceFieldUpdater.compareAndSet(this, yu0Var, zu0Var)) {
                    M(obj2);
                    t(yu0Var, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == yu0Var);
            return xk1.k;
        }
        yu0 yu0Var2 = (yu0) obj;
        d51 B = B(yu0Var2);
        if (B == null) {
            return xk1.k;
        }
        vv vvVar = null;
        sw0 sw0Var = yu0Var2 instanceof sw0 ? (sw0) yu0Var2 : null;
        if (sw0Var == null) {
            sw0Var = new sw0(B, null);
        }
        synchronized (sw0Var) {
            if (sw0Var.e()) {
                return xk1.i;
            }
            sw0.d.set(sw0Var, 1);
            if (sw0Var != yu0Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, yu0Var2, sw0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != yu0Var2) {
                        return xk1.k;
                    }
                }
            }
            boolean d2 = sw0Var.d();
            ix ixVar = obj2 instanceof ix ? (ix) obj2 : null;
            if (ixVar != null) {
                sw0Var.b(ixVar.f263a);
            }
            Throwable c2 = sw0Var.c();
            if (!Boolean.valueOf(!d2).booleanValue()) {
                c2 = null;
            }
            if (c2 != null) {
                L(B, c2);
            }
            vv vvVar2 = yu0Var2 instanceof vv ? (vv) yu0Var2 : null;
            if (vvVar2 == null) {
                d51 f = yu0Var2.f();
                if (f != null) {
                    vvVar = K(f);
                }
            } else {
                vvVar = vvVar2;
            }
            if (vvVar != null) {
                while (q30.y0(vvVar.g, false, new rw0(this, sw0Var, vvVar, obj2), 1) == e51.c) {
                    vvVar = K(vvVar);
                    if (vvVar == null) {
                    }
                }
                return xk1.j;
            }
            return v(sw0Var, obj2);
        }
    }

    @Override // a.lw0
    public boolean a() {
        Object C = C();
        return (C instanceof yu0) && ((yu0) C).a();
    }

    @Override // a.c00
    public final c00 c(c00 c00Var) {
        xk1.A(c00Var, "context");
        return xk1.T0(this, c00Var);
    }

    @Override // a.c00
    public final c00 d(b00 b00Var) {
        return xk1.J0(this, b00Var);
    }

    public Object e() {
        return x();
    }

    @Override // a.c00
    public final a00 g(b00 b00Var) {
        return xk1.c0(this, b00Var);
    }

    @Override // a.a00
    public final b00 getKey() {
        return mz.f;
    }

    public Object i(kz kzVar) {
        return o(kzVar);
    }

    @Override // a.c00
    public final Object k(Object obj, as0 as0Var) {
        return as0Var.g(obj, this);
    }

    public final boolean l(Object obj, d51 d51Var, pw0 pw0Var) {
        char c2;
        tw0 tw0Var = new tw0(pw0Var, this, obj);
        do {
            k01 h = d51Var.h();
            if (h == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k01.d;
                Object obj2 = atomicReferenceFieldUpdater.get(d51Var);
                while (true) {
                    h = (k01) obj2;
                    if (!h.m()) {
                        break;
                    }
                    obj2 = atomicReferenceFieldUpdater.get(h);
                }
            }
            k01.d.lazySet(pw0Var, h);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k01.c;
            atomicReferenceFieldUpdater2.lazySet(pw0Var, d51Var);
            tw0Var.c = d51Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(h, d51Var, tw0Var)) {
                    c2 = tw0Var.a(h) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(h) != d51Var) {
                    c2 = 0;
                    break;
                }
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    public void m(Object obj) {
    }

    public void n(Object obj) {
        m(obj);
    }

    public final Object o(kz kzVar) {
        Object C;
        do {
            C = C();
            if (!(C instanceof yu0)) {
                if (C instanceof ix) {
                    throw ((ix) C).f263a;
                }
                return xk1.O1(C);
            }
        } while (P(C) < 0);
        qw0 qw0Var = new qw0(xk1.A0(kzVar), this);
        qw0Var.p();
        qw0Var.r(new db0(0, G(false, true, new eb0(2, qw0Var))));
        return qw0Var.o();
    }

    public final boolean p(Object obj) {
        up1 up1Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = xk1.i;
        if (A()) {
            do {
                Object C = C();
                if (!(C instanceof yu0) || ((C instanceof sw0) && ((sw0) C).e())) {
                    obj2 = xk1.i;
                    break;
                }
                obj2 = R(C, new ix(u(obj), false));
            } while (obj2 == xk1.k);
            if (obj2 == xk1.j) {
                return true;
            }
        }
        if (obj2 == xk1.i) {
            Throwable th = null;
            loop1: while (true) {
                Object C2 = C();
                if (!(C2 instanceof sw0)) {
                    if (!(C2 instanceof yu0)) {
                        up1Var = xk1.l;
                        break;
                    }
                    if (th == null) {
                        th = u(obj);
                    }
                    yu0 yu0Var = (yu0) C2;
                    if (yu0Var.a()) {
                        d51 B = B(yu0Var);
                        if (B == null) {
                            continue;
                        } else {
                            sw0 sw0Var = new sw0(B, th);
                            do {
                                atomicReferenceFieldUpdater = c;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, yu0Var, sw0Var)) {
                                    L(B, th);
                                    up1Var = xk1.i;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == yu0Var);
                        }
                    } else {
                        Object R = R(C2, new ix(th, false));
                        if (R == xk1.i) {
                            throw new IllegalStateException(("Cannot happen in " + C2).toString());
                        }
                        if (R != xk1.k) {
                            obj2 = R;
                            break;
                        }
                    }
                } else {
                    synchronized (C2) {
                        try {
                            if (sw0.f.get((sw0) C2) == xk1.m) {
                                up1Var = xk1.l;
                            } else {
                                boolean d2 = ((sw0) C2).d();
                                if (th == null) {
                                    th = u(obj);
                                }
                                ((sw0) C2).b(th);
                                Throwable c2 = d2 ^ true ? ((sw0) C2).c() : null;
                                if (c2 != null) {
                                    L(((sw0) C2).c, c2);
                                }
                                up1Var = xk1.i;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            obj2 = up1Var;
        }
        if (obj2 != xk1.i && obj2 != xk1.j) {
            if (obj2 == xk1.l) {
                return false;
            }
            m(obj2);
        }
        return true;
    }

    public final boolean q(Throwable th) {
        if (H()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        uv uvVar = (uv) d.get(this);
        return (uvVar == null || uvVar == e51.c) ? z : uvVar.e(th) || z;
    }

    public String r() {
        return "Job was cancelled";
    }

    public boolean s(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return p(th) && z();
    }

    public final void t(yu0 yu0Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        uv uvVar = (uv) atomicReferenceFieldUpdater.get(this);
        if (uvVar != null) {
            uvVar.c();
            atomicReferenceFieldUpdater.set(this, e51.c);
        }
        sm0 sm0Var = null;
        ix ixVar = obj instanceof ix ? (ix) obj : null;
        Throwable th = ixVar != null ? ixVar.f263a : null;
        if (yu0Var instanceof pw0) {
            try {
                ((pw0) yu0Var).o(th);
                return;
            } catch (Throwable th2) {
                E(new sm0("Exception in completion handler " + yu0Var + " for " + this, th2));
                return;
            }
        }
        d51 f = yu0Var.f();
        if (f != null) {
            Object k = f.k();
            xk1.y(k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (k01 k01Var = (k01) k; !xk1.g(k01Var, f); k01Var = k01Var.l()) {
                if (k01Var instanceof pw0) {
                    pw0 pw0Var = (pw0) k01Var;
                    try {
                        pw0Var.o(th);
                    } catch (Throwable th3) {
                        if (sm0Var != null) {
                            xk1.b(sm0Var, th3);
                        } else {
                            sm0Var = new sm0("Exception in completion handler " + pw0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (sm0Var != null) {
                E(sm0Var);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(J() + '{' + Q(C()) + '}');
        sb.append('@');
        sb.append(q30.a0(this));
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable u(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        uw0 uw0Var = (uw0) ((p71) obj);
        Object C = uw0Var.C();
        if (C instanceof sw0) {
            cancellationException = ((sw0) C).c();
        } else if (C instanceof ix) {
            cancellationException = ((ix) C).f263a;
        } else {
            if (C instanceof yu0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + C).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        if (cancellationException2 == null) {
            cancellationException2 = new mw0("Parent job is ".concat(Q(C)), cancellationException, uw0Var);
        }
        return cancellationException2;
    }

    public final Object v(sw0 sw0Var, Object obj) {
        Throwable y;
        ix ixVar = obj instanceof ix ? (ix) obj : null;
        Throwable th = ixVar != null ? ixVar.f263a : null;
        synchronized (sw0Var) {
            sw0Var.d();
            ArrayList<Throwable> g = sw0Var.g(th);
            y = y(sw0Var, g);
            if (y != null && g.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(g.size()));
                for (Throwable th2 : g) {
                    if (th2 != y && th2 != y && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        xk1.b(y, th2);
                    }
                }
            }
        }
        if (y != null && y != th) {
            obj = new ix(y, false);
        }
        if (y != null && (q(y) || D(y))) {
            xk1.y(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ix.b.compareAndSet((ix) obj, 0, 1);
        }
        M(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        Object zu0Var = obj instanceof yu0 ? new zu0((yu0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, sw0Var, zu0Var) && atomicReferenceFieldUpdater.get(this) == sw0Var) {
        }
        t(sw0Var, obj);
        return obj;
    }

    public final CancellationException w() {
        CancellationException cancellationException;
        Object C = C();
        if (!(C instanceof sw0)) {
            if (C instanceof yu0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(C instanceof ix)) {
                return new mw0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((ix) C).f263a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new mw0(r(), th, this) : cancellationException;
        }
        Throwable c2 = ((sw0) C).c();
        if (c2 == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (concat == null) {
            concat = r();
        }
        return new mw0(concat, c2, this);
    }

    public final Object x() {
        Object C = C();
        if (!(!(C instanceof yu0))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (C instanceof ix) {
            throw ((ix) C).f263a;
        }
        return xk1.O1(C);
    }

    public final Throwable y(sw0 sw0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (sw0Var.d()) {
                return new mw0(r(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof np1) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof np1)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean z() {
        return true;
    }
}
