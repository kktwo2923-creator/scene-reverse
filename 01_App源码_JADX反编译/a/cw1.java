package a;

import android.webkit.WebView;

/* loaded from: classes.dex */
public final class cw1 implements Runnable {
    public final /* synthetic */ Process c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Thread e;
    public final /* synthetic */ Thread f;
    public final /* synthetic */ Runnable g;
    public final /* synthetic */ dw1 h;

    public cw1(dw1 dw1Var, Process process, String str, Thread thread, Thread thread2, nx nxVar) {
        this.h = dw1Var;
        this.c = process;
        this.d = str;
        this.e = thread;
        this.f = thread2;
        this.g = nxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.g;
        dw1 dw1Var = this.h;
        Thread thread = this.f;
        Thread thread2 = this.e;
        try {
            try {
                int waitFor = this.c.waitFor();
                try {
                    jw0 jw0Var = new jw0();
                    jw0Var.p("type", -2);
                    jw0Var.o("" + waitFor, "message");
                    ((WebView) dw1Var.c.d).post(new i2(this, 10, jw0Var));
                } catch (Exception unused) {
                }
                if (thread2.isAlive()) {
                    thread2.interrupt();
                }
                if (thread.isAlive()) {
                    thread.interrupt();
                }
                if (runnable == null) {
                    return;
                }
            } finally {
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
            try {
                jw0 jw0Var2 = new jw0();
                jw0Var2.p("type", -2);
                jw0Var2.o("-1", "message");
                ((WebView) dw1Var.c.d).post(new i2(this, 10, jw0Var2));
            } catch (Exception unused2) {
            }
            if (thread2.isAlive()) {
                thread2.interrupt();
            }
            if (thread.isAlive()) {
                thread.interrupt();
            }
            if (runnable == null) {
                return;
            }
        }
        runnable.run();
    }
}
