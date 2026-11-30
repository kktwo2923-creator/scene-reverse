package a;

import android.os.Handler;
import android.widget.TextView;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class j50 extends TimerTask {
    public static final /* synthetic */ int h = 0;
    public final /* synthetic */ cd1 c;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ Handler e;
    public final /* synthetic */ k50 f;
    public final /* synthetic */ TextView g;

    public j50(cd1 cd1Var, u80 u80Var, Handler handler, k50 k50Var, TextView textView) {
        this.c = cd1Var;
        this.d = u80Var;
        this.e = handler;
        this.f = k50Var;
        this.g = textView;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        cd1 cd1Var = this.c;
        int i = cd1Var.c - 1;
        cd1Var.c = i;
        Handler handler = this.e;
        if (i >= 1) {
            handler.post(new zb(this.g, 8, cd1Var));
            return;
        }
        cancel();
        u80 u80Var = this.d;
        if (u80Var.f609a.isShowing()) {
            handler.post(new z9(8, u80Var));
            this.f.getClass();
            f30.l(2000L, "wm size reset\nwm density reset\nwm overscan reset\n");
            f30.l(2000L, "settings put system pointer_location 0");
        }
    }
}
