package a;

import android.app.Application;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.omarea.Scene;

/* loaded from: classes.dex */
public final class o0 extends tx0 implements lr0 {
    public static final o0 d = new o0(0);

    @Override // a.lr0
    public final Object b() {
        fq fqVar = Scene.e;
        Application u = nv1.u();
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            ResolveInfo resolveActivity = u.getPackageManager().resolveActivity(intent, 0);
            xk1.x(resolveActivity);
            ActivityInfo activityInfo = resolveActivity.activityInfo;
            if (activityInfo != null && !xk1.g(activityInfo.packageName, "android")) {
                return resolveActivity.activityInfo.packageName;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
