package a;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class k00 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(k00.class, "parkedWorkersStack");
    public static final AtomicLongFieldUpdater k = AtomicLongFieldUpdater.newUpdater(k00.class, "controlState");
    public static final AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(k00.class, "_isTerminated");
    public static final up1 m = new up1("NOT_IN_STACK");
    private volatile int _isTerminated;
    public final int c;
    private volatile long controlState;
    public final int d;
    public final long e;
    public final String f;
    public final et0 g;
    public final et0 h;
    public final ae1 i;
    private volatile long parkedWorkersStack;

    public k00(int i, int i2, long j2, String str) {
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = str;
        if (i < 1) {
            throw new IllegalArgumentException(dl1.f("Core pool size ", i, " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should be greater than or equals to core pool size " + i).toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(dl1.f("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.g = new et0();
        this.h = new et0();
        this.i = new ae1((i + 1) * 2);
        this.controlState = i << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.i) {
            try {
                if (l.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = k;
                long j2 = atomicLongFieldUpdater.get(this);
                int i = (int) (j2 & 2097151);
                int i2 = i - ((int) ((j2 & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.c) {
                    return 0;
                }
                if (i >= this.d) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.i.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                j00 j00Var = new j00(this, i3);
                this.i.c(i3, j00Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i4 = i2 + 1;
                j00Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, fc0 fc0Var, boolean z) {
        on1 pn1Var;
        int i;
        sn1.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof on1) {
            pn1Var = (on1) runnable;
            pn1Var.c = nanoTime;
            pn1Var.d = fc0Var;
        } else {
            pn1Var = new pn1(runnable, nanoTime, fc0Var);
        }
        boolean z2 = false;
        boolean z3 = pn1Var.d.c == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k;
        long addAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        j00 j00Var = currentThread instanceof j00 ? (j00) currentThread : null;
        if (j00Var == null || !xk1.g(j00Var.j, this)) {
            j00Var = null;
        }
        if (j00Var != null && (i = j00Var.e) != 5 && (pn1Var.d.c != 0 || i != 2)) {
            j00Var.i = true;
            sx1 sx1Var = j00Var.c;
            if (z) {
                pn1Var = sx1Var.a(pn1Var);
            } else {
                sx1Var.getClass();
                on1 on1Var = (on1) sx1.b.getAndSet(sx1Var, pn1Var);
                pn1Var = on1Var == null ? null : sx1Var.a(on1Var);
            }
        }
        if (pn1Var != null) {
            if (!(pn1Var.d.c == 1 ? this.h.a(pn1Var) : this.g.a(pn1Var))) {
                throw new RejectedExecutionException(dl1.k(new StringBuilder(), this.f, " was terminated"));
            }
        }
        if (z && j00Var != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || e() || d(addAndGet)) {
                return;
            }
            e();
            return;
        }
        if (z2 || e() || d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e();
    }

    public final void c(j00 j00Var, int i, int i2) {
        while (true) {
            long j2 = j.get(this);
            int i3 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = j00Var.c();
                    while (true) {
                        if (c == m) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        j00 j00Var2 = (j00) c;
                        int b = j00Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = j00Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0 && j.compareAndSet(this, j2, i3 | j3)) {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i;
        on1 on1Var;
        if (l.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            j00 j00Var = currentThread instanceof j00 ? (j00) currentThread : null;
            if (j00Var == null || !xk1.g(j00Var.j, this)) {
                j00Var = null;
            }
            synchronized (this.i) {
                i = (int) (k.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.i.b(i2);
                    xk1.x(b);
                    j00 j00Var2 = (j00) b;
                    if (j00Var2 != j00Var) {
                        while (j00Var2.isAlive()) {
                            LockSupport.unpark(j00Var2);
                            j00Var2.join(10000L);
                        }
                        sx1 sx1Var = j00Var2.c;
                        et0 et0Var = this.h;
                        sx1Var.getClass();
                        on1 on1Var2 = (on1) sx1.b.getAndSet(sx1Var, null);
                        if (on1Var2 != null) {
                            et0Var.a(on1Var2);
                        }
                        while (true) {
                            on1 b2 = sx1Var.b();
                            if (b2 == null) {
                                break;
                            } else {
                                et0Var.a(b2);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.h.b();
            this.g.b();
            while (true) {
                if (j00Var != null) {
                    on1Var = j00Var.a(true);
                }
                on1Var = (on1) this.g.d();
                if (on1Var == null && (on1Var = (on1) this.h.d()) == null) {
                    break;
                }
                try {
                    on1Var.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (j00Var != null) {
                j00Var.h(5);
            }
            j.set(this, 0L);
            k.set(this, 0L);
        }
    }

    public final boolean d(long j2) {
        int i = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.c;
        if (i < i2) {
            int a2 = a();
            if (a2 == 1 && i2 > 1) {
                a();
            }
            if (a2 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        up1 up1Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = j;
            long j2 = atomicLongFieldUpdater.get(this);
            j00 j00Var = (j00) this.i.b((int) (2097151 & j2));
            if (j00Var == null) {
                j00Var = null;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object c = j00Var.c();
                while (true) {
                    up1Var = m;
                    if (c == up1Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    j00 j00Var2 = (j00) c;
                    i = j00Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = j00Var2.c();
                }
                if (i >= 0 && atomicLongFieldUpdater.compareAndSet(this, j2, j3 | i)) {
                    j00Var.g(up1Var);
                }
            }
            if (j00Var == null) {
                return false;
            }
            if (j00.k.compareAndSet(j00Var, -1, 0)) {
                LockSupport.unpark(j00Var);
                return true;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, sn1.g, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ae1 ae1Var = this.i;
        int a2 = ae1Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a2; i6++) {
            j00 j00Var = (j00) ae1Var.b(i6);
            if (j00Var != null) {
                sx1 sx1Var = j00Var.c;
                sx1Var.getClass();
                int i7 = sx1.b.get(sx1Var) != null ? (sx1.c.get(sx1Var) - sx1.d.get(sx1Var)) + 1 : sx1.c.get(sx1Var) - sx1.d.get(sx1Var);
                int C = dl1.C(j00Var.e);
                if (C == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (C == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (C == 2) {
                    i3++;
                } else if (C == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (C == 4) {
                    i5++;
                }
            }
        }
        long j2 = k.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f);
        sb4.append('@');
        sb4.append(q30.a0(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.c;
        sb4.append(i8);
        sb4.append(", max = ");
        sb4.append(this.d);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.g.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.h.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
