package a;

import android.accessibilityservice.AccessibilityService;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.omarea.Scene;
import com.omarea.ui.fps.FrameTimeView3;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class gh0 {
    public static boolean i;

    /* renamed from: a, reason: collision with root package name */
    public final ne0 f186a = ne0.x;
    public final View b;
    public final FrameTimeView3 c;
    public final WindowManager.LayoutParams d;
    public final WindowManager e;
    public final Handler f;
    public final z9 g;
    public final fh0 h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.omarea.vtools.AccessibilitySceneMode] */
    public gh0(Application application) {
        ?? r0 = Scene.f;
        application = r0 != 0 ? r0 : application;
        View inflate = LayoutInflater.from(application).inflate(R.layout.fw_fas_stat, (ViewGroup) null);
        xk1.z(inflate, "from(mContext).inflate(R.layout.fw_fas_stat, null)");
        this.b = inflate;
        View findViewById = inflate.findViewById(R.id.ft_view);
        xk1.z(findViewById, "view.findViewById(R.id.ft_view)");
        this.c = (FrameTimeView3) findViewById;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -1;
        layoutParams.gravity = 8388659;
        layoutParams.screenOrientation = -1;
        layoutParams.type = 2003;
        if (application instanceof AccessibilityService) {
            layoutParams.type = 2032;
        } else {
            layoutParams.type = 2038;
        }
        layoutParams.format = -3;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.flags = 56;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        this.d = layoutParams;
        Object systemService = application.getSystemService("window");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.e = (WindowManager) systemService;
        this.f = new Handler(Looper.getMainLooper());
        this.g = new z9(12, this);
        this.h = new fh0(this);
    }
}
