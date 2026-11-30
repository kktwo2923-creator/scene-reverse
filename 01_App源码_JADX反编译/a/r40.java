package a;

import android.os.Looper;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class r40 extends xk1 {
    public final Object E;

    public r40() {
        Executors.newFixedThreadPool(4, new q40());
    }

    public final boolean X1() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
