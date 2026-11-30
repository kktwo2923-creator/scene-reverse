package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.view.View;
import android.view.WindowManager;
import com.omarea.Scene;
import com.omarea.ui.fw.FloatMonitorRender;

/* loaded from: classes.dex */
public final class qh0 {
    public static WindowManager d;
    public static FloatMonitorRender f;

    /* renamed from: a, reason: collision with root package name */
    public final Context f488a;
    public final SharedPreferences b;
    public static final fc0 c = new fc0(29, 0);
    public static Boolean e = Boolean.FALSE;

    public qh0(Context context) {
        xk1.A(context, "context");
        int i = hk0.t;
        Context a2 = uh0.a(context);
        this.f488a = a2;
        SharedPreferences sharedPreferences = a2.getSharedPreferences("monitor", 0);
        xk1.z(sharedPreferences, "mContext.getSharedPrefer…FS, Context.MODE_PRIVATE)");
        this.b = sharedPreferences;
    }

    public static void a(boolean z) {
        FloatMonitorRender floatMonitorRender;
        if (xk1.g(e, Boolean.TRUE) && (floatMonitorRender = f) != null) {
            try {
                WindowManager windowManager = d;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(floatMonitorRender);
                }
            } catch (Exception unused) {
            }
            f = null;
            e = Boolean.FALSE;
        }
        if (z) {
            fq fqVar = Scene.e;
            nv1.O("monitor_general2", false);
        }
    }

    public final void b() {
        Context createConfigurationContext;
        Boolean bool = e;
        Boolean bool2 = Boolean.TRUE;
        if (xk1.g(bool, bool2)) {
            FloatMonitorRender floatMonitorRender = f;
            if (floatMonitorRender != null) {
                fq fqVar = Scene.e;
                floatMonitorRender.setFlags(nv1.E().getInt("monitor_general2_flags", 6391));
                floatMonitorRender.setRefreshInterval(nv1.E().getInt("monitor_general2_refresh", 1000));
                floatMonitorRender.setLineSpacingMultiplier(nv1.E().getFloat("monitor_general2_lh", 1.0f));
                return;
            }
            e = Boolean.FALSE;
        }
        int i = hk0.t;
        Context context = this.f488a;
        if (uh0.d(context)) {
            fq fqVar2 = Scene.e;
            nv1.O("monitor_general2", true);
            Object systemService = context.getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            float f2 = nv1.E().getFloat("monitor_general2_scale", 1.0f);
            if (f2 == 1.0f) {
                createConfigurationContext = context;
            } else {
                Configuration configuration = new Configuration(context.getResources().getConfiguration());
                configuration.densityDpi = (int) (configuration.densityDpi * f2);
                createConfigurationContext = context.createConfigurationContext(configuration);
                xk1.z(createConfigurationContext, "base.createConfigurationContext(config)");
            }
            final int i2 = nv1.E().getInt("monitor_general2_flags", 6391);
            final int i3 = i2 & 15;
            final zc1 zc1Var = new zc1();
            zc1Var.c = true;
            final FloatMonitorRender floatMonitorRender2 = new FloatMonitorRender(createConfigurationContext, i2);
            floatMonitorRender2.setClickable(true);
            final dd1 dd1Var = new dd1();
            floatMonitorRender2.setOnClickListener(new View.OnClickListener() { // from class: a.ph0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4;
                    zc1 zc1Var2 = zc1Var;
                    xk1.A(zc1Var2, "$expanded");
                    FloatMonitorRender floatMonitorRender3 = floatMonitorRender2;
                    xk1.A(floatMonitorRender3, "$this_apply");
                    dd1 dd1Var2 = dd1Var;
                    xk1.A(dd1Var2, "$lastClickTime");
                    xk1.A(this, "this$0");
                    int i5 = i3;
                    if (i5 != 0 && i5 != (i4 = i2)) {
                        boolean z = !zc1Var2.c;
                        zc1Var2.c = z;
                        if (z) {
                            i5 = i4;
                        }
                        floatMonitorRender3.setFlags(i5);
                    }
                    try {
                        if (System.currentTimeMillis() - dd1Var2.c < 300) {
                            qh0.a(true);
                        } else {
                            dd1Var2.c = System.currentTimeMillis();
                        }
                    } catch (Exception unused) {
                    }
                }
            });
            WindowManager.LayoutParams j = uh0.j(context, 8388659);
            hk0 hk0Var = new hk0(floatMonitorRender2, j, windowManager, this.b, "monitor2_x", "monitor2_y", null, null, 448);
            hk0Var.c();
            floatMonitorRender2.addOnAttachStateChangeListener(new fv1(2));
            int i4 = 0;
            try {
                windowManager.addView(floatMonitorRender2, j);
                f = floatMonitorRender2;
                d = windowManager;
                e = bool2;
                hk0Var.a();
                floatMonitorRender2.setOnTouchListener(new oh0(hk0Var, i4));
            } catch (Exception e2) {
                e = Boolean.FALSE;
                f = null;
                fq fqVar3 = Scene.e;
                nv1.Y("FloatMonitor2 Error\n" + e2.getMessage(), 0);
            }
        }
    }
}
