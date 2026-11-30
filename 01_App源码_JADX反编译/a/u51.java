package a;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class u51 {
    public static String c;

    /* renamed from: a, reason: collision with root package name */
    public final NotificationManager f607a;
    public static final Object b = new Object();
    public static HashSet d = new HashSet();

    public u51(Context context) {
        this.f607a = (NotificationManager) context.getSystemService("notification");
    }
}
