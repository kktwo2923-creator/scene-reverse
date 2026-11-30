package a;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final /* synthetic */ class f6 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Activity d;

    public /* synthetic */ f6(Activity activity, int i) {
        this.c = i;
        this.d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = this.c;
        Activity activity = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (activity.isFinishing()) {
                    return;
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28) {
                    Class cls = kf.f312a;
                    activity.recreate();
                    return;
                }
                Class cls2 = kf.f312a;
                boolean z = i2 == 26 || i2 == 27;
                Method method = kf.f;
                if ((!z || method != null) && (kf.e != null || kf.d != null)) {
                    try {
                        Object obj2 = kf.c.get(activity);
                        if (obj2 != null && (obj = kf.b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            jf jfVar = new jf(activity);
                            application.registerActivityLifecycleCallbacks(jfVar);
                            Handler handler = kf.g;
                            handler.post(new i2(jfVar, obj2, 1));
                            try {
                                if (i2 == 26 || i2 == 27) {
                                    Boolean bool = Boolean.FALSE;
                                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new i2(application, jfVar, 2));
                                return;
                            } finally {
                                handler.post(new i2(application, jfVar, 2));
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            default:
                xk1.A(activity, "$activity");
                try {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                    return;
                } catch (ActivityNotFoundException unused2) {
                    fq fqVar = Scene.e;
                    nv1.Y("未找到可打开链接的应用", 0);
                    return;
                }
        }
    }
}
