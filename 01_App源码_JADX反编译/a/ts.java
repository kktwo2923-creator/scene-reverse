package a;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.SpannableString;
import android.widget.RemoteViews;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ts extends ShellHandlerBase {

    /* renamed from: a, reason: collision with root package name */
    public final Context f594a;
    public final RunnableNode b;
    public final int c;
    public final NotificationManager d;
    public final String e;
    public final ArrayList f;
    public String g;
    public int h;
    public int i;
    public boolean j;
    public Runnable k;
    public boolean l;
    public final String m;
    public final PendingIntent n;
    public final jn o;

    public ts(Context context, RunnableNode runnableNode, int i) {
        xk1.A(runnableNode, "runnableNode");
        this.f594a = context;
        this.b = runnableNode;
        this.c = i;
        Object systemService = context.getSystemService("notification");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.d = (NotificationManager) systemService;
        this.e = runnableNode.getTitle();
        this.f = new ArrayList();
        this.g = "";
        String str = context.getPackageName() + ".TaskStop.N" + i;
        this.m = str;
        Intent intent = new Intent(str);
        intent.putExtra("id", i);
        this.n = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        this.o = new jn(1, this);
    }

    public final void a() {
        int i = 8;
        if (this.f.size() > 8) {
            synchronized (this.f) {
                ArrayList arrayList = this.f;
                arrayList.remove(ww.w2(arrayList));
                this.j = true;
            }
        }
        RemoteViews remoteViews = new RemoteViews(this.f594a.getPackageName(), R.layout.kr_task_notification);
        remoteViews.setTextViewText(R.id.kr_task_title, this.e + "(" + this.c + ")");
        remoteViews.setTextViewText(R.id.kr_task_log, am1.D2(ww.B2(this.f, "", this.j ? "……\n" : "", null, null, 60)).toString());
        int i2 = this.i;
        remoteViews.setProgressBar(R.id.kr_task_progress, i2, this.h, i2 < 0);
        remoteViews.setViewVisibility(R.id.kr_task_progress, this.i == this.h ? 8 : 0);
        if ((this.k != null || this.b.getInterruptable()) && !this.l) {
            i = 0;
        }
        remoteViews.setViewVisibility(R.id.kr_task_stop, i);
        if (this.b.getInterruptable() && this.k != null && !this.l) {
            remoteViews.setOnClickPendingIntent(R.id.kr_task_stop, this.n);
        }
        Notification.Builder when = new Notification.Builder(this.f594a).setContentTitle(this.e + "(" + this.c + ")").setContentText(this.g + " >> " + ww.E2(this.f)).setSmallIcon(R.drawable.kr_run).setAutoCancel(true).setWhen(System.currentTimeMillis());
        xk1.z(when, "Builder(context)\n       …stem.currentTimeMillis())");
        int i3 = this.i;
        int i4 = this.h;
        if (i3 != i4) {
            when.setProgress(i3, i4, i3 < 0);
        }
        when.setCustomBigContentView(remoteViews);
        if (!us.d) {
            NotificationChannel notificationChannel = new NotificationChannel("kr_script_task_notification", this.f594a.getString(R.string.kr_script_task_notification), 3);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setSound(null, null);
            this.d.createNotificationChannel(notificationChannel);
        }
        us.d = true;
        when.setChannelId("kr_script_task_notification");
        Notification build = when.build();
        xk1.z(build, "notificationBuilder.build()");
        if (!this.l) {
            build.flags = 34;
        }
        this.d.notify(this.c, build);
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onError(Object obj) {
        String string = this.f594a.getString(R.string.kr_script_task_has_error);
        xk1.z(string, "context.getString(R.stri…kr_script_task_has_error)");
        this.g = string;
        synchronized (this.f) {
            try {
                this.f.add(new ge1(this.f594a).a((obj != null ? obj.toString() : null), false));
                a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onExit(Object obj) {
        this.l = true;
        String string = this.f594a.getString(R.string.kr_script_task_finished);
        xk1.z(string, "context.getString(R.stri….kr_script_task_finished)");
        this.g = string;
        synchronized (this.f) {
            try {
                if (xk1.g(obj, 0)) {
                    this.f.add("\n" + this.f594a.getString(R.string.kr_shell_completed));
                } else {
                    this.f.add("\n" + this.f594a.getString(R.string.kr_shell_finish_error) + " " + (obj != null ? obj.toString() : null));
                }
                a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onProgress(int i, int i2) {
        this.h = i;
        this.i = i2;
        a();
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onReader(Object obj) {
        synchronized (this.f) {
            try {
                this.f.add((obj != null ? obj.toString() : null));
                a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onStart(Object obj) {
        String string = this.f594a.getString(R.string.kr_script_task_running);
        xk1.z(string, "context.getString(R.string.kr_script_task_running)");
        this.g = string;
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onStart(Runnable runnable) {
        this.k = runnable;
        this.f594a.registerReceiver(this.o, new IntentFilter(this.m));
        a();
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onWrite(Object obj) {
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void updateLog(SpannableString spannableString) {
    }
}
