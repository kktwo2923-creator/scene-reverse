package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class je0 implements Runnable, Comparable, cb0 {
    private volatile Object _heap;
    public long c;
    public int d = -1;

    public je0(long j) {
        this.c = j;
    }

    public final cp1 a() {
        Object obj = this._heap;
        if (obj instanceof cp1) {
            return (cp1) obj;
        }
        return null;
    }

    public final int b(long j, ke0 ke0Var, le0 le0Var) {
        synchronized (this) {
            if (this._heap == xk1.g) {
                return 2;
            }
            synchronized (ke0Var) {
                try {
                    je0[] je0VarArr = ke0Var.f82a;
                    je0 je0Var = je0VarArr != null ? je0VarArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = le0.i;
                    le0Var.getClass();
                    if (le0.k.get(le0Var) != 0) {
                        return 1;
                    }
                    if (je0Var == null) {
                        ke0Var.c = j;
                    } else {
                        long j2 = je0Var.c;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - ke0Var.c > 0) {
                            ke0Var.c = j;
                        }
                    }
                    long j3 = this.c;
                    long j4 = ke0Var.c;
                    if (j3 - j4 < 0) {
                        this.c = j4;
                    }
                    ke0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // a.cb0
    public final void c() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                up1 up1Var = xk1.g;
                if (obj == up1Var) {
                    return;
                }
                ke0 ke0Var = obj instanceof ke0 ? (ke0) obj : null;
                if (ke0Var != null) {
                    synchronized (ke0Var) {
                        if (a() != null) {
                            ke0Var.b(this.d);
                        }
                    }
                }
                this._heap = up1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.c - ((je0) obj).c;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(ke0 ke0Var) {
        if (this._heap == xk1.g) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = ke0Var;
    }

    public String toString() {
        return "Delayed[nanos=" + this.c + ']';
    }
}
