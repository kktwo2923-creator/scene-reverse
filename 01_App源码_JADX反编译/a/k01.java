package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class k01 {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(k01.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(k01.class, Object.class, "_prev");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(k01.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        r6 = ((a.ud1) r6).f613a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k01 h() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            k01 k01Var = (k01) atomicReferenceFieldUpdater.get(this);
            k01 k01Var2 = k01Var;
            while (true) {
                k01 k01Var3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c;
                    Object obj = atomicReferenceFieldUpdater2.get(k01Var2);
                    if (obj == this) {
                        if (k01Var == k01Var2) {
                            return k01Var2;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, k01Var, k01Var2)) {
                            if (atomicReferenceFieldUpdater.get(this) != k01Var) {
                                break;
                            }
                        }
                        return k01Var2;
                    }
                    if (m()) {
                        return null;
                    }
                    if (obj == null) {
                        return k01Var2;
                    }
                    if (obj instanceof l61) {
                        ((l61) obj).a(k01Var2);
                        break;
                    }
                    if (!(obj instanceof ud1)) {
                        xk1.y(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        k01Var3 = k01Var2;
                        k01Var2 = (k01) obj;
                    } else {
                        if (k01Var3 != null) {
                            break;
                        }
                        k01Var2 = (k01) atomicReferenceFieldUpdater.get(k01Var2);
                    }
                }
                k01Var2 = k01Var3;
            }
        }
    }

    public final void j(k01 k01Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            k01 k01Var2 = (k01) atomicReferenceFieldUpdater.get(k01Var);
            if (k() != k01Var) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(k01Var, k01Var2, this)) {
                if (atomicReferenceFieldUpdater.get(k01Var) != k01Var2) {
                    break;
                }
            }
            if (m()) {
                k01Var.h();
                return;
            }
            return;
        }
    }

    public final Object k() {
        while (true) {
            Object obj = c.get(this);
            if (!(obj instanceof l61)) {
                return obj;
            }
            ((l61) obj).a(this);
        }
    }

    public final k01 l() {
        k01 k01Var;
        Object k = k();
        ud1 ud1Var = k instanceof ud1 ? (ud1) k : null;
        if (ud1Var != null && (k01Var = ud1Var.f613a) != null) {
            return k01Var;
        }
        xk1.y(k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (k01) k;
    }

    public boolean m() {
        return k() instanceof ud1;
    }

    public String toString() {
        return new j01(this, q30.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + q30.a0(this);
    }
}
