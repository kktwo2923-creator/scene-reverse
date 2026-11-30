package a;

import android.content.Context;
import android.content.pm.ApplicationInfo;

/* loaded from: classes.dex */
public final class ls1 {
    public static final ym1 b = new ym1(ig1.g);

    /* renamed from: a, reason: collision with root package name */
    public final Context f357a;

    public ls1(Context context) {
        xk1.A(context, "context");
        this.f357a = context;
    }

    public final boolean a() {
        Context context = this.f357a;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            xk1.z(applicationInfo, "context.packageManager.g…T_META_DATA\n            )");
            xk1.x(applicationInfo.metaData);
            return !r0.getBoolean("free_version");
        } catch (Exception unused) {
            return false;
        }
    }
}
