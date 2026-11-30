package a;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class w30 extends le0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final w30 l;
    public static final long m;

    static {
        Long l2;
        w30 w30Var = new w30();
        l = w30Var;
        w30Var.n(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        m = timeUnit.toNanos(l2.longValue());
    }

    @Override // a.le0, a.u40
    public final cb0 b(long j, Runnable runnable, c00 c00Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return e51.c;
        }
        long nanoTime = System.nanoTime();
        ie0 ie0Var = new ie0(runnable, j2 + nanoTime);
        v(nanoTime, ie0Var);
        return ie0Var;
    }

    @Override // a.me0
    public final Thread m() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // a.me0
    public final void q(long j, je0 je0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // a.le0, a.me0
    public final void r() {
        debugStatus = 4;
        super.r();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean u;
        bp1.f54a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i != 2 && i != 3) {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long o = o();
                        if (o == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = m + nanoTime;
                            }
                            long j2 = j - nanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                w();
                                if (u()) {
                                    return;
                                }
                                m();
                                return;
                            }
                            if (o > j2) {
                                o = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (o > 0) {
                            int i2 = debugStatus;
                            if (i2 == 2 || i2 == 3) {
                                break;
                            } else {
                                LockSupport.parkNanos(this, o);
                            }
                        }
                    }
                    if (u) {
                        return;
                    } else {
                        return;
                    }
                }
                _thread = null;
                w();
                if (u()) {
                    return;
                }
                m();
            }
        } finally {
            _thread = null;
            w();
            if (!u()) {
                m();
            }
        }
    }

    @Override // a.le0
    public final void s(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.s(runnable);
    }

    public final synchronized void w() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            le0.i.set(this, null);
            le0.j.set(this, null);
            notifyAll();
        }
    }
}
