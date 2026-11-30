package a;

import android.graphics.Color;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAddinOnline;

/* loaded from: classes.dex */
public final /* synthetic */ class o3 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityAddinOnline d;
    public final /* synthetic */ int e;

    public /* synthetic */ o3(ActivityAddinOnline activityAddinOnline, int i, int i2) {
        this.c = i2;
        this.d = activityAddinOnline;
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        boolean z = false;
        int i2 = this.e;
        ActivityAddinOnline activityAddinOnline = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(activityAddinOnline, "this$0");
                activityAddinOnline.getWindow().setStatusBarColor(i2);
                rx1 h = qt1.h(activityAddinOnline.getWindow().getDecorView());
                if (h != null) {
                    if (Color.red(i2) > 180 && Color.green(i2) > 180 && Color.blue(i2) > 180) {
                        z = true;
                    }
                    h.b(z);
                    break;
                }
                break;
            default:
                xk1.A(activityAddinOnline, "this$0");
                activityAddinOnline.getWindow().setNavigationBarColor(i2);
                rx1 h2 = qt1.h(activityAddinOnline.getWindow().getDecorView());
                if (h2 != null) {
                    if (Color.red(i2) > 180 && Color.green(i2) > 180 && Color.blue(i2) > 180) {
                        z = true;
                    }
                    h2.a(z);
                    break;
                }
                break;
        }
    }
}
