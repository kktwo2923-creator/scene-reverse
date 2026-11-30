package a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class vq extends l61 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f657a = AtomicReferenceFieldUpdater.newUpdater(vq.class, Object.class, "_consensus");
    private volatile Object _consensus = xk1.f718a;

    @Override // a.l61
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f657a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        up1 up1Var = xk1.f718a;
        if (obj2 == up1Var) {
            up1 c = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == up1Var) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, up1Var, c)) {
                        obj2 = c;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != up1Var) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract up1 c(Object obj);
}
