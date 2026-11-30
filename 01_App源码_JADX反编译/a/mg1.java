package a;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class mg1 {

    /* renamed from: a, reason: collision with root package name */
    public NotificationManager f376a;

    public final void a(String str, String str2) {
        xk1.A(str, "title");
        xk1.A(str2, "message");
        NotificationManager notificationManager = this.f376a;
        if (notificationManager.getNotificationChannel("vtools-task") == null) {
            fq fqVar = Scene.e;
            notificationManager.createNotificationChannel(new NotificationChannel("vtools-task", nv1.u().getString(R.string.notice_channel_task), 2));
        }
        fq fqVar2 = Scene.e;
        j51 j51Var = new j51(nv1.u(), "vtools-task");
        j51Var.r.icon = R.drawable.ic_clock;
        j51Var.r.when = System.currentTimeMillis();
        j51Var.e = j51.c(str);
        j51Var.f = j51.c(str2);
        notificationManager.notify(920, j51Var.a());
    }
}
