package a;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.omarea.Scene;
import com.omarea.ui.fps.FrameTimeView2;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ih0 {

    /* renamed from: a, reason: collision with root package name */
    public final ne0 f245a;
    public final View b;
    public final FrameTimeView2 c;
    public final WindowManager.LayoutParams d;
    public boolean e;
    public final WindowManager f;
    public final hh0 g;

    public ih0(Context context) {
        xk1.A(context, "context");
        this.f245a = ne0.w;
        AccessibilitySceneMode accessibilitySceneMode = Scene.f;
        context = accessibilitySceneMode != null ? accessibilitySceneMode : context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.fw_frame_time, (ViewGroup) null);
        xk1.z(inflate, "from(mContext).inflate(R…yout.fw_frame_time, null)");
        this.b = inflate;
        View findViewById = inflate.findViewById(R.id.ft_view);
        xk1.z(findViewById, "view.findViewById(R.id.ft_view)");
        this.c = (FrameTimeView2) findViewById;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -1;
        layoutParams.gravity = 8388659;
        layoutParams.screenOrientation = -1;
        layoutParams.type = 2003;
        if (context instanceof AccessibilityService) {
            layoutParams.type = 2032;
        } else {
            layoutParams.type = 2038;
        }
        layoutParams.format = -3;
        int i = 0;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.flags = 56;
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        this.d = layoutParams;
        Object systemService = context.getSystemService("window");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f = (WindowManager) systemService;
        this.g = new hh0(i, this);
    }
}
