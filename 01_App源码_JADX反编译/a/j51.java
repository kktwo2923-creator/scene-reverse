package a;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class j51 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f272a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public int h;
    public int j;
    public int k;
    public boolean l;
    public String m;
    public Bundle n;
    public final String p;
    public final boolean q;
    public final Notification r;
    public boolean s;
    public final ArrayList t;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean i = true;
    public int o = 0;

    public j51(Context context, String str) {
        Notification notification = new Notification();
        this.r = notification;
        this.f272a = context;
        this.p = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.h = 0;
        this.t = new ArrayList();
        this.q = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v40, types: [java.util.List] */
    public final Notification a() {
        ArrayList arrayList;
        new ArrayList();
        Bundle bundle = new Bundle();
        Context context = this.f272a;
        int i = Build.VERSION.SDK_INT;
        String str = this.p;
        Notification.Builder a2 = q51.a(context, str);
        Notification notification = this.r;
        a2.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(this.j, this.k, this.l);
        k51.b(k51.d(k51.c(a2, null), false), this.h);
        Iterator it = this.b.iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            throw null;
        }
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        l51.a(a2, this.i);
        n51.i(a2, false);
        n51.g(a2, null);
        n51.j(a2, null);
        n51.h(a2, false);
        o51.b(a2, this.m);
        o51.c(a2, 0);
        o51.f(a2, this.o);
        o51.d(a2, null);
        o51.e(a2, notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = this.t;
        ArrayList arrayList4 = arrayList3;
        if (i < 28) {
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList2.size());
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    dl1.t(it2.next());
                    throw null;
                }
            }
            arrayList4 = xk1.G(arrayList, arrayList3);
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                o51.a(a2, (String) it3.next());
            }
        }
        ArrayList arrayList5 = this.d;
        if (arrayList5.size() > 0) {
            Bundle bundle3 = b().getBundle("android.car.EXTENSIONS");
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            if (arrayList5.size() > 0) {
                Integer.toString(0);
                dl1.t(arrayList5.get(0));
                Object obj = s51.f537a;
                new Bundle();
                throw null;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            b().putBundle("android.car.EXTENSIONS", bundle3);
            bundle.putBundle("android.car.EXTENSIONS", bundle4);
        }
        int i2 = Build.VERSION.SDK_INT;
        m51.a(a2, this.n);
        p51.e(a2, null);
        q51.b(a2, 0);
        q51.e(a2, null);
        q51.f(a2, null);
        q51.g(a2, 0L);
        q51.d(a2, 0);
        if (!TextUtils.isEmpty(str)) {
            a2.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i2 >= 28) {
            Iterator it4 = arrayList2.iterator();
            if (it4.hasNext()) {
                dl1.t(it4.next());
                throw null;
            }
        }
        if (i2 >= 29) {
            r51.a(a2, this.q);
            r51.b(a2, null);
        }
        if (this.s) {
            a2.setVibrate(null);
            a2.setSound(null);
            int i3 = notification.defaults & (-4);
            notification.defaults = i3;
            a2.setDefaults(i3);
            if (TextUtils.isEmpty(null)) {
                n51.g(a2, "silent");
            }
            q51.d(a2, 1);
        }
        return k51.a(a2);
    }

    public final Bundle b() {
        if (this.n == null) {
            this.n = new Bundle();
        }
        return this.n;
    }

    public final void d(int i, boolean z) {
        Notification notification = this.r;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }
}
