package a;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* loaded from: classes.dex */
public abstract class ki1 extends oe0 {
    public final k00 e;

    public ki1(int i, int i2, long j, String str) {
        this.e = new k00(i, i2, j, str);
    }

    @Override // a.g00
    public final void h(c00 c00Var, Runnable runnable) {
        k00 k00Var = this.e;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k00.j;
        k00Var.b(runnable, sn1.g, false);
    }
}
