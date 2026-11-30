package a;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.FloatMonitorBatteryView;
import com.omarea.ui.FloatMonitorChartView;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rh0 {
    public static WindowManager C;
    public static View E;
    public static sl1 F;
    public Integer[] A;

    /* renamed from: a, reason: collision with root package name */
    public final Context f510a;
    public final rt b;
    public final boolean c;
    public View d;
    public FloatMonitorChartView e;
    public TextView f;
    public FloatMonitorChartView g;
    public TextView h;
    public FloatMonitorBatteryView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ActivityManager m;
    public final ActivityManager.MemoryInfo n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public ArrayList s;
    public BatteryManager t;
    public final k21 u;
    public final sm1 v;
    public final l41 w;
    public final ym1 x;
    public SpannableString y;
    public Double[] z;
    public static final fc0 B = new fc0(28, 0);
    public static Boolean D = Boolean.FALSE;

    public rh0(Context context) {
        xk1.A(context, "context");
        AccessibilitySceneMode accessibilitySceneMode = Scene.f;
        context = accessibilitySceneMode != null ? accessibilitySceneMode : context;
        this.f510a = context;
        this.b = new rt();
        f30 f30Var = f30.f142a;
        this.c = xk1.g(f30.u(), "root");
        this.n = new ActivityManager.MemoryInfo();
        this.q = -1;
        this.s = new ArrayList();
        this.u = new k21();
        this.v = new sm1(context);
        this.w = new l41();
        this.x = new ym1(lh0.e);
    }

    public static void a(boolean z) {
        View view;
        sl1 sl1Var = F;
        if (sl1Var != null) {
            q30.k(sl1Var);
            F = null;
        }
        if (xk1.g(D, Boolean.TRUE) && (view = E) != null) {
            try {
                WindowManager windowManager = C;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(view);
                }
            } catch (Exception unused) {
            }
            E = null;
            D = Boolean.FALSE;
        }
        if (z) {
            fq fqVar = Scene.e;
            nv1.O("monitor_general", false);
        }
    }

    public static SpannableString c(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(-1), 0, str.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, str.length(), 33);
        return spannableString;
    }

    public final void b() {
        Boolean bool = D;
        xk1.x(bool);
        if (bool.booleanValue()) {
            return;
        }
        BatteryManager batteryManager = this.t;
        Context context = this.f510a;
        if (batteryManager == null) {
            Object systemService = context.getSystemService("batterymanager");
            xk1.y(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            this.t = (BatteryManager) systemService;
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = 1;
        if (!Settings.canDrawOverlays(context)) {
            dl1.r(context, R.string.permission_float, context, 1);
            return;
        }
        fq fqVar = Scene.e;
        nv1.O("monitor_general", true);
        D = Boolean.TRUE;
        Object systemService2 = context.getSystemService("window");
        xk1.y(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        C = (WindowManager) systemService2;
        View inflate = LayoutInflater.from(context).inflate(R.layout.fw_monitor, (ViewGroup) null);
        inflate.findViewById(R.id.fw_gpu);
        inflate.findViewById(R.id.fw_battery);
        this.e = (FloatMonitorChartView) inflate.findViewById(R.id.fw_cpu_load);
        this.g = (FloatMonitorChartView) inflate.findViewById(R.id.fw_gpu_load);
        this.i = (FloatMonitorBatteryView) inflate.findViewById(R.id.fw_battery_chart);
        this.f = (TextView) inflate.findViewById(R.id.fw_cpu_freq);
        this.h = (TextView) inflate.findViewById(R.id.fw_gpu_freq);
        this.j = (TextView) inflate.findViewById(R.id.fw_battery_temp);
        this.k = (TextView) inflate.findViewById(R.id.fw_battery_level);
        TextView textView = (TextView) inflate.findViewById(R.id.fw_other_info);
        File file = new File("/system/fonts/DroidSansMono.ttf");
        if (file.exists()) {
            textView.setTypeface(Typeface.createFromFile(file));
        }
        this.l = textView;
        inflate.setOnClickListener(new pa0(this, i2, new dd1()));
        this.d = inflate;
        Object systemService3 = context.getSystemService("activity");
        xk1.y(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
        this.m = (ActivityManager) systemService3;
        View view = this.d;
        xk1.x(view);
        SharedPreferences sharedPreferences = context.getSharedPreferences("monitor", 0);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2038;
        layoutParams.format = -3;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 8388659;
        layoutParams.x = sharedPreferences.getInt("basic_x", 0);
        layoutParams.y = sharedPreferences.getInt("basic_y", 0);
        layoutParams.flags = 1064;
        if (i >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        try {
            WindowManager windowManager = C;
            xk1.x(windowManager);
            windowManager.addView(view, layoutParams);
            E = view;
            view.setOnTouchListener(new mh0(layoutParams, sharedPreferences));
            sl1 sl1Var = F;
            if (sl1Var != null) {
                q30.k(sl1Var);
                F = null;
            }
            F = q30.K0(q30.b(za0.b), null, new nh0(this, null), 3);
        } catch (Exception e) {
            fq fqVar2 = Scene.e;
            nv1.Y("FloatMonitor Error\n" + e.getMessage(), 0);
        }
    }
}
