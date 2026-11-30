package a;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.LruCache;
import com.omarea.Scene;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMain;
import com.omarea.vtools.services.KeepAliveService;
import com.omarea.vtools.services.QuickPanelService;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class zl implements tu0 {
    public static Notification e;
    public static long h;
    public static int i;
    public static double j;
    public static final NotificationManager k;
    public static final j51 l;
    public static final zl c = new zl();
    public static boolean d = true;
    public static final ym1 f = new ym1(yl.e);
    public static final LruCache g = new LruCache(50);

    static {
        fq fqVar = Scene.e;
        Object systemService = nv1.u().getSystemService("notification");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        k = (NotificationManager) systemService;
        j51 j51Var = new j51(nv1.u(), "scene-scheduler");
        j51Var.d(16, false);
        j51Var.d(2, true);
        Notification notification = j51Var.r;
        notification.sound = null;
        notification.audioStreamType = -1;
        notification.audioAttributes = i51.a(i51.e(i51.c(i51.b(), 4), 5));
        j51Var.s = true;
        j51Var.d(8, true);
        j51Var.i = false;
        j51Var.o = 1;
        j51Var.m = "status";
        j51Var.h = -1;
        l = j51Var;
    }

    public static PendingIntent a() {
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "basic")) {
            fq fqVar = Scene.e;
            PendingIntent activity = PendingIntent.getActivity(nv1.u(), 0, new Intent(nv1.u(), (Class<?>) ActivityMain.class), 201326592);
            xk1.z(activity, "{\n            PendingInt…E\n            )\n        }");
            return activity;
        }
        fq fqVar2 = Scene.e;
        PendingIntent foregroundService = PendingIntent.getForegroundService(nv1.u(), 0, new Intent(nv1.u(), (Class<?>) QuickPanelService.class), 201326592);
        xk1.z(foregroundService, "{\n            PendingInt…E\n            )\n        }");
        return foregroundService;
    }

    public static Notification b() {
        c();
        fq fqVar = Scene.e;
        j51 j51Var = new j51(nv1.u(), "scene-scheduler");
        j51Var.r.icon = R.drawable.ic_clock;
        j51Var.e = j51.c(nv1.u().getString(R.string.keep_alive));
        j51Var.d(2, true);
        j51Var.s = true;
        j51Var.d(8, true);
        j51Var.i = false;
        j51Var.m = "status";
        j51Var.h = -1;
        j51Var.g = a();
        Notification a2 = j51Var.a();
        xk1.z(a2, "Builder(Scene.context, C…ildClickIntent()).build()");
        return a2;
    }

    public static void c() {
        NotificationManager notificationManager = k;
        if (notificationManager.getNotificationChannel("scene-scheduler") != null) {
            return;
        }
        fq fqVar = Scene.e;
        NotificationChannel notificationChannel = new NotificationChannel("scene-scheduler", nv1.u().getString(R.string.accessibility_service_name), 2);
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.setShowBadge(false);
        notificationChannel.setLockscreenVisibility(1);
        notificationManager.createNotificationChannel(notificationChannel);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CharSequence d(String str) {
        CharSequence charSequence;
        LruCache lruCache = g;
        CharSequence charSequence2 = (CharSequence) lruCache.get(str);
        if (charSequence2 != null) {
            return charSequence2;
        }
        try {
            ym1 ym1Var = f;
            Object a2 = ym1Var.a();
            xk1.z(a2, "<get-pm>(...)");
            ApplicationInfo applicationInfo = ((PackageManager) a2).getPackageInfo(str, 0).applicationInfo;
            if (applicationInfo != null) {
                Object a3 = ym1Var.a();
                xk1.z(a3, "<get-pm>(...)");
                charSequence = applicationInfo.loadLabel((PackageManager) a3);
            }
        } catch (Exception unused) {
        }
        charSequence = str;
        xk1.z(charSequence, "try {\n                pm…packageName\n            }");
        lruCache.put(str, charSequence);
        return charSequence;
    }

    public static void e() {
        boolean z = KeepAliveService.c;
        NotificationManager notificationManager = k;
        if (z) {
            Notification b = b();
            e = b;
            notificationManager.notify(256, b);
        } else if (e != null) {
            notificationManager.cancel(256);
            e = null;
        }
        i = 0;
        j = 0.0d;
    }

    public static void f(boolean z) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (!z && Math.abs(currentTimeMillis - h) <= 5000) {
                return;
            }
            ql qlVar = a41.c;
            String k2 = ga1.k();
            if (k2.length() == 0) {
                k2 = "";
            }
            String y = a41.c.y();
            String str = jt0.j;
            if (y.length() == 0) {
                y = str.length() == 0 ? "android" : str;
            }
            ArrayList arrayList = a41.r;
            x31 x31Var = (x31) ww.y2(arrayList);
            String str2 = null;
            String str3 = x31Var != null ? x31Var.f700a : null;
            if (str3 != null && str3.length() != 0) {
                y = str3;
            }
            x31 x31Var2 = (x31) ww.y2(arrayList);
            String str4 = x31Var2 != null ? x31Var2.b : null;
            if (str4 != null && str4.length() != 0 && !xk1.g(str4, k2)) {
                str2 = str4;
            }
            g(y, str, k2, str2);
            h = currentTimeMillis;
            i = jt0.f;
            j = jt0.f292a;
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public static void g(String str, String str2, String str3, String str4) {
        CharSequence charSequence;
        String str5;
        String o;
        String str6;
        if (d) {
            c();
            NotificationManager notificationManager = k;
            if (notificationManager.areNotificationsEnabled()) {
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("scene-scheduler");
                if (notificationChannel == null || notificationChannel.getImportance() != 0) {
                    if (xk1.g(str, str2)) {
                        charSequence = d(str2);
                    } else {
                        charSequence = ((Object) d(str)) + "/" + ((Object) d(str2));
                    }
                    try {
                        str5 = jt0.f292a + "℃";
                    } catch (Exception unused) {
                        str5 = "";
                    }
                    PendingIntent a2 = a();
                    if (str4 == null || str4.length() == 0) {
                        ql qlVar = a41.c;
                        o = ga1.o(str3);
                    } else {
                        ql qlVar2 = a41.c;
                        o = "▶".concat(ga1.o(str4));
                    }
                    if (SystemClock.uptimeMillis() - AccessibilitySceneMode.B < 55000) {
                        ym1 ym1Var = jt0.c;
                        str6 = jt0.e() + " " + jt0.f + "% " + str5;
                    } else {
                        str6 = jt0.f + "% " + str5;
                    }
                    int i2 = xk1.g(str3, a41.i) ? R.drawable.p1 : xk1.g(str3, a41.l) ? R.drawable.p2 : (!xk1.g(str3, a41.j) && (xk1.g(str3, a41.k) || xk1.g(str3, a41.m))) ? R.drawable.p4 : R.drawable.p3;
                    String f2 = wk1.f(o, "  ", str6);
                    j51 j51Var = l;
                    j51Var.r.icon = i2;
                    j51Var.r.when = System.currentTimeMillis();
                    j51Var.e = j51.c(charSequence);
                    j51Var.f = j51.c(f2);
                    j51Var.g = a2;
                    Notification a3 = j51Var.a();
                    a3.flags |= 34;
                    e = a3;
                    notificationManager.notify(256, a3);
                }
            }
        }
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        return ne0Var == ne0.s || ne0Var == ne0.t;
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return false;
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        fq fqVar = Scene.e;
        nv1.M(new nt(1));
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
    }
}
