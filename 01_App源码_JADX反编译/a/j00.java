package a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class j00 extends Thread {
    public static final AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(j00.class, "workerCtl");
    public final sx1 c;
    public final ed1 d;
    public int e;
    public long f;
    public long g;
    public int h;
    public boolean i;
    private volatile int indexInArray;
    public final /* synthetic */ k00 j;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public j00(k00 k00Var, int i) {
        this.j = k00Var;
        setDaemon(true);
        this.c = new sx1();
        this.d = new ed1();
        this.e = 4;
        this.nextParkedWorker = k00.m;
        rb1.c.getClass();
        this.h = rb1.d.a();
        f(i);
    }

    public final on1 a(boolean z) {
        on1 e;
        on1 e2;
        long j;
        int i = this.e;
        k00 k00Var = this.j;
        on1 on1Var = null;
        sx1 sx1Var = this.c;
        if (i != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k00.k;
            do {
                j = atomicLongFieldUpdater.get(k00Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    sx1Var.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sx1.b;
                        on1 on1Var2 = (on1) atomicReferenceFieldUpdater.get(sx1Var);
                        if (on1Var2 != null && on1Var2.d.c == 1) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(sx1Var, on1Var2, null)) {
                                if (atomicReferenceFieldUpdater.get(sx1Var) != on1Var2) {
                                    break;
                                }
                            }
                            on1Var = on1Var2;
                            break loop1;
                        }
                    }
                    int i2 = sx1.d.get(sx1Var);
                    int i3 = sx1.c.get(sx1Var);
                    while (true) {
                        if (i2 == i3 || sx1.e.get(sx1Var) == 0) {
                            break;
                        }
                        i3--;
                        on1 c = sx1Var.c(i3, true);
                        if (c != null) {
                            on1Var = c;
                            break;
                        }
                    }
                    if (on1Var != null) {
                        return on1Var;
                    }
                    on1 on1Var3 = (on1) k00Var.h.d();
                    return on1Var3 == null ? i(1) : on1Var3;
                }
            } while (!k00.k.compareAndSet(k00Var, j, j - 4398046511104L));
            this.e = 1;
        }
        if (z) {
            boolean z2 = d(k00Var.c * 2) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            sx1Var.getClass();
            on1 on1Var4 = (on1) sx1.b.getAndSet(sx1Var, null);
            if (on1Var4 == null) {
                on1Var4 = sx1Var.b();
            }
            if (on1Var4 != null) {
                return on1Var4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            on1 e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.h;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.h = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final on1 e() {
        int d = d(2);
        k00 k00Var = this.j;
        if (d == 0) {
            on1 on1Var = (on1) k00Var.g.d();
            return on1Var != null ? on1Var : (on1) k00Var.h.d();
        }
        on1 on1Var2 = (on1) k00Var.h.d();
        return on1Var2 != null ? on1Var2 : (on1) k00Var.g.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.j.f);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i) {
        int i2 = this.e;
        boolean z = i2 == 1;
        if (z) {
            k00.k.addAndGet(this.j, 4398046511104L);
        }
        if (i2 != i) {
            this.e = i;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0082, code lost:
    
        r19 = r6;
        r6 = -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final on1 i(int i) {
        int i2;
        on1 on1Var;
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k00.k;
        k00 k00Var = this.j;
        int i3 = (int) (atomicLongFieldUpdater.get(k00Var) & 2097151);
        on1 on1Var2 = null;
        if (i3 < 2) {
            return null;
        }
        int d = d(i3);
        int i4 = 0;
        long j2 = Long.MAX_VALUE;
        while (i4 < i3) {
            int i5 = d + 1;
            if (i5 > i3) {
                i5 = 1;
            }
            j00 j00Var = (j00) k00Var.i.b(i5);
            if (j00Var == null || j00Var == this) {
                i2 = i5;
            } else {
                sx1 sx1Var = j00Var.c;
                if (i == 3) {
                    on1Var = sx1Var.b();
                } else {
                    sx1Var.getClass();
                    int i6 = sx1.d.get(sx1Var);
                    int i7 = sx1.c.get(sx1Var);
                    boolean z = i == 1;
                    while (i6 != i7 && (!z || sx1.e.get(sx1Var) != 0)) {
                        int i8 = i6 + 1;
                        on1Var = sx1Var.c(i6, z);
                        if (on1Var != null) {
                            break;
                        }
                        i6 = i8;
                    }
                    on1Var = on1Var2;
                }
                ed1 ed1Var = this.d;
                if (on1Var == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sx1.b;
                        on1 on1Var3 = (on1) atomicReferenceFieldUpdater.get(sx1Var);
                        if (on1Var3 == null) {
                            break;
                        }
                        if (((on1Var3.d.c == 1 ? 1 : 2) & i) == 0) {
                            break;
                        }
                        sn1.f.getClass();
                        i2 = i5;
                        long nanoTime = System.nanoTime() - on1Var3.c;
                        long j3 = sn1.b;
                        if (nanoTime < j3) {
                            j = j3 - nanoTime;
                            on1Var2 = null;
                            break;
                        }
                        do {
                            on1Var2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(sx1Var, on1Var3, null)) {
                                ed1Var.c = on1Var3;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(sx1Var) == on1Var3);
                        i5 = i2;
                        on1Var2 = null;
                    }
                } else {
                    ed1Var.c = on1Var;
                    i2 = i5;
                }
                j = -1;
                if (j == -1) {
                    on1 on1Var4 = (on1) ed1Var.c;
                    ed1Var.c = on1Var2;
                    return on1Var4;
                }
                if (j > 0) {
                    j2 = Math.min(j2, j);
                }
            }
            i4++;
            d = i2;
            on1Var2 = null;
        }
        if (j2 == Long.MAX_VALUE) {
            j2 = 0;
        }
        this.g = j2;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        int i;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                k00 k00Var = this.j;
                k00Var.getClass();
                int i2 = 5;
                if (k00.l.get(k00Var) == 0 && this.e != 5) {
                    on1 a2 = a(this.i);
                    int i3 = 3;
                    if (a2 != null) {
                        this.g = 0L;
                        int i4 = a2.d.c;
                        this.f = 0L;
                        if (this.e == 3) {
                            this.e = 2;
                        }
                        k00 k00Var2 = this.j;
                        if (i4 != 0 && h(2) && !k00Var2.e() && !k00Var2.d(k00.k.get(k00Var2))) {
                            k00Var2.e();
                        }
                        k00Var2.getClass();
                        try {
                            a2.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        if (i4 != 0) {
                            k00.k.addAndGet(k00Var2, -2097152L);
                            if (this.e != 5) {
                                this.e = 4;
                            }
                        }
                    } else {
                        this.i = false;
                        if (this.g == 0) {
                            Object obj = this.nextParkedWorker;
                            up1 up1Var = k00.m;
                            if (obj != up1Var) {
                                k.set(this, -1);
                                while (this.nextParkedWorker != k00.m) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = k;
                                    if (atomicIntegerFieldUpdater.get(this) == -1) {
                                        k00 k00Var3 = this.j;
                                        k00Var3.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = k00.l;
                                        if (atomicIntegerFieldUpdater2.get(k00Var3) == 0 && this.e != i2) {
                                            h(i3);
                                            Thread.interrupted();
                                            if (this.f == 0) {
                                                this.f = System.nanoTime() + this.j.e;
                                            }
                                            LockSupport.parkNanos(this.j.e);
                                            if (System.nanoTime() - this.f >= 0) {
                                                this.f = 0L;
                                                k00 k00Var4 = this.j;
                                                synchronized (k00Var4.i) {
                                                    try {
                                                        if (!(atomicIntegerFieldUpdater2.get(k00Var4) != 0)) {
                                                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = k00.k;
                                                            if (((int) (atomicLongFieldUpdater2.get(k00Var4) & 2097151)) > k00Var4.c) {
                                                                if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                    int i5 = this.indexInArray;
                                                                    f(0);
                                                                    k00Var4.c(this, i5, 0);
                                                                    int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(k00Var4) & 2097151);
                                                                    if (andDecrement != i5) {
                                                                        Object b = k00Var4.i.b(andDecrement);
                                                                        xk1.x(b);
                                                                        j00 j00Var = (j00) b;
                                                                        k00Var4.i.c(i5, j00Var);
                                                                        j00Var.f(i5);
                                                                        k00Var4.c(j00Var, andDecrement, i5);
                                                                    }
                                                                    k00Var4.i.c(andDecrement, null);
                                                                    this.e = 5;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                            }
                                            i2 = 5;
                                            i3 = 3;
                                        }
                                    }
                                }
                            } else {
                                k00 k00Var5 = this.j;
                                k00Var5.getClass();
                                if (this.nextParkedWorker == up1Var) {
                                    do {
                                        atomicLongFieldUpdater = k00.j;
                                        j = atomicLongFieldUpdater.get(k00Var5);
                                        i = this.indexInArray;
                                        this.nextParkedWorker = k00Var5.i.b((int) (j & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(k00Var5, j, ((j + 2097152) & (-2097152)) | i));
                                }
                            }
                        } else {
                            if (z) {
                                h(3);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.g);
                                this.g = 0L;
                                break;
                            }
                            z = true;
                        }
                    }
                }
            }
        }
        h(5);
    }
}
