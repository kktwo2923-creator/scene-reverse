package a;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class z30 extends oe0 implements Executor {
    public static final z30 e = new z30();
    public static final g00 f;

    static {
        wr1 wr1Var = wr1.e;
        int i = zm1.f773a;
        if (64 >= i) {
            i = 64;
        }
        f = wr1Var.l(q30.G1("kotlinx.coroutines.io.parallelism", i, 0, 0, 12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        h(sd0.c, runnable);
    }

    @Override // a.g00
    public final void h(c00 c00Var, Runnable runnable) {
        f.h(c00Var, runnable);
    }

    @Override // a.g00
    public final String toString() {
        return "Dispatchers.IO";
    }
}
