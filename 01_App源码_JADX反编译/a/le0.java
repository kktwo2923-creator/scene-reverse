package a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public abstract class le0 extends me0 implements u40 {
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(le0.class, Object.class, "_queue");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(le0.class, Object.class, "_delayed");
    public static final AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(le0.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // a.u40
    public cb0 b(long j2, Runnable runnable, c00 c00Var) {
        return x30.f699a.b(j2, runnable, c00Var);
    }

    @Override // a.u40
    public final void f(long j2, gu guVar) {
        long j3 = j2 > 0 ? j2 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j2 : 0L;
        if (j3 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            he0 he0Var = new he0(this, j3 + nanoTime, guVar);
            v(nanoTime, he0Var);
            guVar.r(new db0(0, he0Var));
        }
    }

    @Override // a.g00
    public final void h(c00 c00Var, Runnable runnable) {
        s(runnable);
    }

    @Override // a.me0
    public final long o() {
        Runnable runnable;
        je0 je0Var;
        je0 b;
        if (p()) {
            return 0L;
        }
        ke0 ke0Var = (ke0) j.get(this);
        if (ke0Var != null && cp1.b.get(ke0Var) != 0) {
            long nanoTime = System.nanoTime();
            do {
                synchronized (ke0Var) {
                    je0[] je0VarArr = ke0Var.f82a;
                    je0 je0Var2 = je0VarArr != null ? je0VarArr[0] : null;
                    b = je0Var2 == null ? null : (nanoTime - je0Var2.c < 0 || !t(je0Var2)) ? null : ke0Var.b(0);
                }
            } while (b != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                break;
            }
            if (!(obj instanceof n01)) {
                if (obj != xk1.h) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop1;
                }
                break;
            }
            n01 n01Var = (n01) obj;
            Object d = n01Var.d();
            if (d != n01.g) {
                runnable = (Runnable) d;
                break;
            }
            n01 c = n01Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        runnable = null;
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        kq kqVar = this.g;
        if (((kqVar == null || kqVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = i.get(this);
        if (obj2 != null) {
            if (!(obj2 instanceof n01)) {
                if (obj2 != xk1.h) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
            long j2 = n01.f.get((n01) obj2);
            if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
        }
        ke0 ke0Var2 = (ke0) j.get(this);
        if (ke0Var2 != null) {
            synchronized (ke0Var2) {
                je0[] je0VarArr2 = ke0Var2.f82a;
                je0Var = je0VarArr2 != null ? je0VarArr2[0] : null;
            }
            if (je0Var != null) {
                long nanoTime2 = je0Var.c - System.nanoTime();
                if (nanoTime2 < 0) {
                    return 0L;
                }
                return nanoTime2;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // a.me0
    public void r() {
        je0 b;
        ThreadLocal threadLocal = bp1.f54a;
        bp1.f54a.set(null);
        k.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            up1 up1Var = xk1.h;
            if (obj != null) {
                if (!(obj instanceof n01)) {
                    if (obj != up1Var) {
                        n01 n01Var = new n01(8, true);
                        n01Var.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, n01Var)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((n01) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, up1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (o() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            ke0 ke0Var = (ke0) j.get(this);
            if (ke0Var == null) {
                return;
            }
            synchronized (ke0Var) {
                b = cp1.b.get(ke0Var) > 0 ? ke0Var.b(0) : null;
            }
            if (b == null) {
                return;
            } else {
                q(nanoTime, b);
            }
        }
    }

    public void s(Runnable runnable) {
        if (!t(runnable)) {
            w30.l.s(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final boolean t(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (k.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            }
            if (!(obj instanceof n01)) {
                if (obj == xk1.h) {
                    return false;
                }
                n01 n01Var = new n01(8, true);
                n01Var.a((Runnable) obj);
                n01Var.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, n01Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
            n01 n01Var2 = (n01) obj;
            int a2 = n01Var2.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                n01 c = n01Var2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (a2 == 2) {
                return false;
            }
        }
    }

    public final boolean u() {
        kq kqVar = this.g;
        if (kqVar != null && !kqVar.isEmpty()) {
            return false;
        }
        ke0 ke0Var = (ke0) j.get(this);
        if (ke0Var != null && cp1.b.get(ke0Var) != 0) {
            return false;
        }
        Object obj = i.get(this);
        if (obj != null) {
            if (obj instanceof n01) {
                long j2 = n01.f.get((n01) obj);
                if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                    return false;
                }
            } else if (obj != xk1.h) {
                return false;
            }
        }
        return true;
    }

    public final void v(long j2, je0 je0Var) {
        int b;
        Thread m;
        boolean z = k.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        if (z) {
            b = 1;
        } else {
            ke0 ke0Var = (ke0) atomicReferenceFieldUpdater.get(this);
            if (ke0Var == null) {
                ke0 ke0Var2 = new ke0();
                ke0Var2.c = j2;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, ke0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                xk1.x(obj);
                ke0Var = (ke0) obj;
            }
            b = je0Var.b(j2, ke0Var, this);
        }
        if (b != 0) {
            if (b == 1) {
                q(j2, je0Var);
                return;
            } else {
                if (b != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        ke0 ke0Var3 = (ke0) atomicReferenceFieldUpdater.get(this);
        if (ke0Var3 != null) {
            synchronized (ke0Var3) {
                je0[] je0VarArr = ke0Var3.f82a;
                r4 = je0VarArr != null ? je0VarArr[0] : null;
            }
        }
        if (r4 != je0Var || Thread.currentThread() == (m = m())) {
            return;
        }
        LockSupport.unpark(m);
    }
}
