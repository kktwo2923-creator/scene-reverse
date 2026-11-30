package a;

import android.os.Process;

/* loaded from: classes.dex */
public final class yd1 extends Thread {
    public final int c;

    public yd1(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.c = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.c);
        super.run();
    }
}
