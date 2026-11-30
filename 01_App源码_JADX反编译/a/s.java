package a;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class s implements Future {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(s.class.getName());
    public static final xk1 f;
    public static final Object g;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f532a;
    public volatile o b;
    public volatile r c;

    static {
        xk1 qVar;
        try {
            qVar = new p(AtomicReferenceFieldUpdater.newUpdater(r.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(r.class, r.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s.class, r.class, "c"), AtomicReferenceFieldUpdater.newUpdater(s.class, o.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            qVar = new q();
        }
        f = qVar;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void b(s sVar) {
        r rVar;
        o oVar;
        do {
            rVar = sVar.c;
        } while (!f.v(sVar, rVar, r.c));
        while (rVar != null) {
            Thread thread = rVar.f503a;
            if (thread != null) {
                rVar.f503a = null;
                LockSupport.unpark(thread);
            }
            rVar = rVar.b;
        }
        do {
            oVar = sVar.b;
        } while (!f.t(sVar, oVar));
        o oVar2 = null;
        while (oVar != null) {
            o oVar3 = oVar.f428a;
            oVar.f428a = oVar2;
            oVar2 = oVar;
            oVar = oVar3;
        }
        while (oVar2 != null) {
            oVar2 = oVar2.f428a;
            try {
                throw null;
            } catch (RuntimeException e2) {
                e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e2);
            }
        }
    }

    public static Object c(Object obj) {
        if (obj instanceof m) {
            Throwable th = ((m) obj).f366a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof n) {
            ((n) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.f532a;
        if (obj == null) {
            if (f.u(this, obj, d ? new m(new CancellationException("Future.cancel() was called."), z) : z ? m.b : m.c)) {
                b(this);
                return true;
            }
        }
        return false;
    }

    public final void d(r rVar) {
        rVar.f503a = null;
        while (true) {
            r rVar2 = this.c;
            if (rVar2 == r.c) {
                return;
            }
            r rVar3 = null;
            while (rVar2 != null) {
                r rVar4 = rVar2.b;
                if (rVar2.f503a != null) {
                    rVar3 = rVar2;
                } else if (rVar3 != null) {
                    rVar3.b = rVar4;
                    if (rVar3.f503a == null) {
                        break;
                    }
                } else if (!f.v(this, rVar2, rVar4)) {
                    break;
                }
                rVar2 = rVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f532a;
        if ((obj2 != null) && true) {
            return c(obj2);
        }
        r rVar = this.c;
        r rVar2 = r.c;
        if (rVar != rVar2) {
            r rVar3 = new r();
            do {
                xk1 xk1Var = f;
                xk1Var.V0(rVar3, rVar);
                if (xk1Var.v(this, rVar, rVar3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            d(rVar3);
                            throw new InterruptedException();
                        }
                        obj = this.f532a;
                    } while (!((obj != null) & true));
                    return c(obj);
                }
                rVar = this.c;
            } while (rVar != rVar2);
        }
        return c(this.f532a);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x009f -> B:33:0x006e). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f532a;
        if ((obj != null) && true) {
            return c(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            r rVar = this.c;
            r rVar2 = r.c;
            if (rVar != rVar2) {
                r rVar3 = new r();
                do {
                    xk1 xk1Var = f;
                    xk1Var.V0(rVar3, rVar);
                    if (xk1Var.v(this, rVar, rVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                d(rVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f532a;
                            if ((obj2 != null) && true) {
                                return c(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        d(rVar3);
                        j2 = 0;
                        if (nanos <= j2) {
                            String sVar = toString();
                            String obj3 = timeUnit.toString();
                            Locale locale = Locale.ROOT;
                            String lowerCase = obj3.toLowerCase(locale);
                            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
                            if (nanos + 1000 < 0) {
                                String e2 = wk1.e(str, " (plus ");
                                long j3 = -nanos;
                                long convert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
                                long nanos2 = j3 - timeUnit.toNanos(convert);
                                boolean z = convert == 0 || nanos2 > 1000;
                                if (convert > 0) {
                                    String str2 = e2 + convert + " " + lowerCase;
                                    if (z) {
                                        str2 = wk1.e(str2, ",");
                                    }
                                    e2 = wk1.e(str2, " ");
                                }
                                if (z) {
                                    e2 = e2 + nanos2 + " nanoseconds ";
                                }
                                str = wk1.e(e2, "delay)");
                            }
                            if (isDone()) {
                                throw new TimeoutException(wk1.e(str, " but future completed as timeout expired"));
                            }
                            throw new TimeoutException(wk1.f(str, " for ", sVar));
                        }
                        Object obj4 = this.f532a;
                        if ((obj4 != null) && true) {
                            return c(obj4);
                        }
                        if (Thread.interrupted()) {
                            throw new InterruptedException();
                        }
                        nanos = nanoTime - System.nanoTime();
                        j2 = 0;
                        if (nanos <= j2) {
                        }
                    } else {
                        rVar = this.c;
                    }
                } while (rVar != rVar2);
            }
            return c(this.f532a);
        }
        j2 = 0;
        if (nanos <= j2) {
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f532a instanceof m;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.f532a != null) & true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f532a instanceof m) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
