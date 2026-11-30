package a;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;

/* loaded from: classes.dex */
public final class h51 {
    public static final h51 b = new h51();

    /* renamed from: a, reason: collision with root package name */
    public final uh0 f206a;

    public h51() {
        uh0 uh0Var;
        if (Build.VERSION.SDK_INT >= 28) {
            uh0Var = new uh0(18);
        } else {
            int i = 19;
            uh0Var = "huawei".equals((String) q30.j0().d) ? new uh0(i) : "oppo".equals((String) q30.j0().d) ? new uh0(21) : "vivo".equals((String) q30.j0().d) ? new uh0(i) : "xiaomi".equals((String) q30.j0().d) ? new uh0(20) : null;
        }
        this.f206a = uh0Var;
    }

    public final void a(Activity activity) {
        uh0 uh0Var = this.f206a;
        if (uh0Var != null) {
            switch (uh0Var.f618a) {
                case 18:
                    Window window = activity.getWindow();
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(attributes);
                    window.getDecorView().setSystemUiVisibility(1280);
                    break;
                case 19:
                    Window window2 = activity.getWindow();
                    WindowManager.LayoutParams attributes2 = window2.getAttributes();
                    Class<?> cls = Class.forName("com.huawei.android.view.LayoutParamsEx");
                    cls.getMethod("addHwFlags", Integer.TYPE).invoke(cls.getConstructor(WindowManager.LayoutParams.class).newInstance(attributes2), 65536);
                    window2.getWindowManager().updateViewLayout(window2.getDecorView(), window2.getDecorView().getLayoutParams());
                    break;
                case 20:
                    try {
                        Window.class.getMethod("addExtraFlags", Integer.TYPE).invoke(activity.getWindow(), 1792);
                        break;
                    } catch (Throwable unused) {
                        return;
                    }
            }
        }
    }
}
