package a;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zx implements sj1 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f782a;

    public zx(yt1 yt1Var) {
        this.f782a = new AtomicReference(yt1Var);
    }

    @Override // a.sj1
    public final Iterator iterator() {
        sj1 sj1Var = (sj1) this.f782a.getAndSet(null);
        if (sj1Var != null) {
            return sj1Var.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
