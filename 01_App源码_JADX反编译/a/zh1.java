package a;

import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class zh1 extends TimerTask {
    public final /* synthetic */ ql c;
    public final /* synthetic */ Timer d;

    public zh1(ql qlVar, Timer timer) {
        this.c = qlVar;
        this.d = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        ql qlVar = this.c;
        if (xk1.g((Timer) qlVar.f, this.d)) {
            ((lr0) qlVar.d).b();
        } else {
            cancel();
        }
    }
}
