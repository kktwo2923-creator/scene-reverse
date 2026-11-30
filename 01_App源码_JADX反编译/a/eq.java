package a;

import android.os.SystemClock;
import com.omarea.vtools.AccessibilitySceneMode;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class eq extends TimerTask {
    public int c;
    public final /* synthetic */ Timer d;
    public final /* synthetic */ fq e;

    public eq(Timer timer, fq fqVar) {
        this.d = timer;
        this.e = fqVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        fq fqVar = this.e;
        if (!xk1.g(this.d, fqVar.B)) {
            cancel();
            return;
        }
        if (SystemClock.uptimeMillis() - AccessibilitySceneMode.B < 60000) {
            if (fqVar.y) {
                zl.f(false);
            }
        } else if ((jt0.f != zl.i || jt0.f292a != zl.j) && fqVar.y) {
            zl.f(false);
        }
        int i = this.c + 6;
        this.c = i;
        int i2 = i % 60;
        this.c = i2;
        if (i2 == 0) {
            q30.K0(q30.b(za0.b), null, new dq(fqVar, null), 3);
        }
    }
}
