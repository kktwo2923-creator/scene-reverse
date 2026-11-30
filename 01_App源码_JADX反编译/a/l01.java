package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class l01 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f337a = AtomicReferenceFieldUpdater.newUpdater(l01.class, Object.class, "_cur");
    private volatile Object _cur = new n01(8, false);

    public final boolean a(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f337a;
            n01 n01Var = (n01) atomicReferenceFieldUpdater.get(this);
            int a2 = n01Var.a(obj);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                n01 c = n01Var.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, n01Var, c) && atomicReferenceFieldUpdater.get(this) == n01Var) {
                }
            } else if (a2 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f337a;
            n01 n01Var = (n01) atomicReferenceFieldUpdater.get(this);
            if (n01Var.b()) {
                return;
            }
            n01 c = n01Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, n01Var, c) && atomicReferenceFieldUpdater.get(this) == n01Var) {
            }
        }
    }

    public final int c() {
        n01 n01Var = (n01) f337a.get(this);
        n01Var.getClass();
        long j = n01.f.get(n01Var);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f337a;
            n01 n01Var = (n01) atomicReferenceFieldUpdater.get(this);
            Object d = n01Var.d();
            if (d != n01.g) {
                return d;
            }
            n01 c = n01Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, n01Var, c) && atomicReferenceFieldUpdater.get(this) == n01Var) {
            }
        }
    }
}
