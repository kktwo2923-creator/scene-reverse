package a;

import android.accessibilityservice.AccessibilityService;
import android.app.ActivityManager;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.CpuChartBarView;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Timer;

/* loaded from: classes.dex */
public final class li0 {
    public static WindowManager A;
    public static View C;
    public static Timer D;

    /* renamed from: a, reason: collision with root package name */
    public final Context f347a;
    public final ym1 b;
    public View c;
    public TextView d;
    public CpuChartBarView e;
    public CpuChartBarView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public ActivityManager j;
    public final ActivityManager.MemoryInfo k;
    public int l;
    public ArrayList m;
    public BatteryManager n;
    public final l41 o;
    public final ym1 p;
    public final ym1 q;
    public final rt r;
    public int s;
    public final ym1 t;
    public final ym1 u;
    public final ym1 v;
    public int w;
    public Integer[] x;
    public Integer[] y;
    public static final uh0 z = new uh0(1, 0);
    public static Boolean B = Boolean.FALSE;

    public li0(Context context) {
        xk1.A(context, "context");
        AccessibilitySceneMode accessibilitySceneMode = Scene.f;
        this.f347a = accessibilitySceneMode != null ? accessibilitySceneMode : context;
        this.b = new ym1(lh0.f);
        this.k = new ActivityManager.MemoryInfo();
        this.l = -1;
        this.m = new ArrayList();
        this.o = new l41();
        this.p = new ym1(lh0.h);
        this.q = new ym1(lh0.i);
        this.r = new rt();
        this.t = new ym1(lh0.g);
        this.u = new ym1(new ii0(this, 0));
        this.v = new ym1(new ii0(this, 1));
    }

    public static void a(boolean z2) {
        View view;
        Timer timer = D;
        if (timer != null) {
            timer.cancel();
            D = null;
        }
        Boolean bool = B;
        xk1.x(bool);
        if (bool.booleanValue() && (view = C) != null) {
            try {
                WindowManager windowManager = A;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(view);
                }
            } catch (Exception unused) {
            }
            C = null;
        }
        B = Boolean.FALSE;
        if (z2) {
            fq fqVar = Scene.e;
            nv1.O("monitor_mini", false);
        }
    }

    public final boolean b() {
        Boolean bool = B;
        xk1.x(bool);
        if (bool.booleanValue()) {
            return true;
        }
        fq fqVar = Scene.e;
        nv1.O("monitor_mini", true);
        System.currentTimeMillis();
        BatteryManager batteryManager = this.n;
        Context context = this.f347a;
        if (batteryManager == null) {
            Object systemService = context.getSystemService("batterymanager");
            xk1.y(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            this.n = (BatteryManager) systemService;
        }
        if (!(context instanceof AccessibilityService) && !Settings.canDrawOverlays(context)) {
            dl1.r(context, R.string.permission_float, context, 1);
            return false;
        }
        Object systemService2 = context.getSystemService("window");
        xk1.y(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        A = (WindowManager) systemService2;
        View inflate = LayoutInflater.from(context).inflate(R.layout.fw_monitor_mini, (ViewGroup) null);
        this.c = inflate;
        xk1.x(inflate);
        inflate.findViewById(R.id.fw_gpu);
        View view = this.c;
        xk1.x(view);
        view.findViewById(R.id.fw_battery);
        View view2 = this.c;
        xk1.x(view2);
        this.d = (TextView) view2.findViewById(R.id.fw_cpu_freq);
        View view3 = this.c;
        xk1.x(view3);
        this.e = (CpuChartBarView) view3.findViewById(R.id.fw_cpu_chart);
        View view4 = this.c;
        xk1.x(view4);
        this.f = (CpuChartBarView) view4.findViewById(R.id.fw_gpu_chart);
        View view5 = this.c;
        xk1.x(view5);
        this.g = (TextView) view5.findViewById(R.id.fw_gpu_freq);
        View view6 = this.c;
        xk1.x(view6);
        this.h = (TextView) view6.findViewById(R.id.fw_battery_temp);
        View view7 = this.c;
        xk1.x(view7);
        this.i = (TextView) view7.findViewById(R.id.fw_mini_col3_value);
        if (((Boolean) this.t.a()).booleanValue()) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setText("RAM");
            }
        } else {
            TextView textView2 = this.i;
            if (textView2 != null) {
                textView2.setText("FPS");
            }
        }
        Object systemService3 = context.getSystemService("activity");
        xk1.y(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
        this.j = (ActivityManager) systemService3;
        View view8 = this.c;
        xk1.x(view8);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2003;
        if (context instanceof AccessibilityService) {
            layoutParams.type = 2032;
        } else {
            layoutParams.type = 2038;
        }
        layoutParams.format = -3;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 49;
        layoutParams.x = 0;
        layoutParams.y = 0;
        if (sq.Z1(new String[]{"dipper", "sirius", "ursa", "equuleus", "platina"}, Build.DEVICE)) {
            layoutParams.flags = 1080;
        } else {
            layoutParams.flags = 1832;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        try {
            WindowManager windowManager = A;
            xk1.x(windowManager);
            windowManager.addView(view8, layoutParams);
            C = view8;
            B = Boolean.TRUE;
            Timer timer = D;
            if (timer != null) {
                timer.cancel();
                D = null;
            }
            Timer timer2 = new Timer("FloatMonitorMini");
            D = timer2;
            timer2.schedule(new ms(8, this), 2000L, 1500L);
            return true;
        } catch (Exception e) {
            fq fqVar2 = Scene.e;
            nv1.Y("FloatMonitorMini Error\n" + e.getMessage(), 0);
            return false;
        }
    }
}
