package a;

import android.content.Context;
import android.os.BatteryManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Timer;

/* loaded from: classes.dex */
public final class gk0 {
    public static WindowManager g;
    public static View i;
    public static Timer j;

    /* renamed from: a, reason: collision with root package name */
    public final Context f189a;
    public View b;
    public TextView c;
    public BatteryManager d;
    public final LinkedHashMap e;
    public static final uh0 f = new uh0(7, 0);
    public static Boolean h = Boolean.FALSE;

    public gk0(Context context) {
        xk1.A(context, "context");
        int i2 = hk0.t;
        this.f189a = uh0.a(context);
        y61[] y61VarArr = {new y61("cpu", "CPU "), new y61("gpu", "GPU "), new y61("ddr", "DDR "), new y61("soc_max", "SOC "), new y61("camera", "CAM ")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(xk1.G0(5));
        sq.i2(linkedHashMap, y61VarArr);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Boolean) q30.r1(new ek0(entry, null))).booleanValue()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        this.e = linkedHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008a -> B:10:0x008e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(gk0 gk0Var, kz kzVar) {
        fk0 fk0Var;
        int i2;
        Iterator it;
        StringBuilder sb;
        gk0Var.getClass();
        if (kzVar instanceof fk0) {
            fk0Var = (fk0) kzVar;
            int i3 = fk0Var.l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fk0Var.l = i3 - Integer.MIN_VALUE;
                Object obj = fk0Var.j;
                m00 m00Var = m00.c;
                i2 = fk0Var.l;
                if (i2 != 0) {
                    xk1.B1(obj);
                    double d = jt0.f292a;
                    StringBuilder sb2 = new StringBuilder();
                    if (d > -1.0d) {
                        sb2.append("BAT ");
                        sb2.append(d);
                        sb2.append("℃\n");
                    }
                    it = gk0Var.e.entrySet().iterator();
                    sb = sb2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Map.Entry entry = fk0Var.i;
                    it = fk0Var.h;
                    sb = fk0Var.g;
                    gk0 gk0Var2 = fk0Var.f;
                    xk1.B1(obj);
                    double doubleValue = ((Number) obj).doubleValue();
                    if (doubleValue > -1.0d) {
                        sb.append((String) entry.getValue());
                        sb.append(doubleValue);
                        sb.append("℃\n");
                    }
                    gk0Var = gk0Var2;
                    if (it.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        f30 f30Var = f30.f142a;
                        String str = (String) entry2.getKey();
                        fk0Var.f = gk0Var;
                        fk0Var.g = sb;
                        fk0Var.h = it;
                        fk0Var.i = entry2;
                        fk0Var.l = 1;
                        Object t = f30.f142a.t(str, null, fk0Var);
                        if (t == m00Var) {
                            return m00Var;
                        }
                        gk0Var2 = gk0Var;
                        entry = entry2;
                        obj = t;
                        double doubleValue2 = ((Number) obj).doubleValue();
                        if (doubleValue2 > -1.0d) {
                        }
                        gk0Var = gk0Var2;
                        if (it.hasNext()) {
                            fq fqVar = Scene.e;
                            nv1.M(new zb(gk0Var, 26, sb));
                            return ur1.f627a;
                        }
                    }
                }
            }
        }
        fk0Var = new fk0(gk0Var, kzVar);
        Object obj2 = fk0Var.j;
        m00 m00Var2 = m00.c;
        i2 = fk0Var.l;
        if (i2 != 0) {
        }
    }

    public static void b() {
        View view;
        Timer timer = j;
        if (timer != null) {
            timer.cancel();
            j = null;
        }
        Boolean bool = h;
        xk1.x(bool);
        if (!bool.booleanValue() || (view = i) == null) {
            return;
        }
        try {
            WindowManager windowManager = g;
            if (windowManager != null) {
                windowManager.removeViewImmediate(view);
            }
        } catch (Exception unused) {
        }
        i = null;
        h = Boolean.FALSE;
    }

    public final void c() {
        int i2;
        Boolean bool = h;
        xk1.x(bool);
        if (bool.booleanValue()) {
            return;
        }
        BatteryManager batteryManager = this.d;
        Context context = this.f189a;
        if (batteryManager == null) {
            Object systemService = context.getSystemService("batterymanager");
            xk1.y(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            this.d = (BatteryManager) systemService;
        }
        int i3 = hk0.t;
        if (!uh0.d(context)) {
            return;
        }
        h = Boolean.TRUE;
        Object systemService2 = context.getSystemService("window");
        xk1.y(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService2;
        g = windowManager;
        View inflate = LayoutInflater.from(context).inflate(R.layout.fw_temperature, (ViewGroup) null);
        this.b = inflate;
        xk1.x(inflate);
        this.c = (TextView) inflate.findViewById(R.id.fw_info);
        Object systemService3 = context.getSystemService("activity");
        xk1.y(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
        View view = this.b;
        xk1.x(view);
        view.setOnClickListener(new ma0(4, this));
        View view2 = this.b;
        xk1.x(view2);
        WindowManager.LayoutParams j2 = uh0.j(context, 8388659);
        final hk0 hk0Var = new hk0(view2, j2, windowManager, context.getSharedPreferences("monitor", 0), "temperature_x", "temperature_y", null, null, 448);
        hk0Var.c();
        try {
            windowManager.addView(view2, j2);
            i = view2;
            hk0Var.a();
            final dd1 dd1Var = new dd1();
            final dd1 dd1Var2 = new dd1();
            final bd1 bd1Var = new bd1();
            final bd1 bd1Var2 = new bd1();
            i2 = 0;
            try {
                view2.setOnTouchListener(new View.OnTouchListener() { // from class: a.ck0
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                        hk0 hk0Var2 = hk0.this;
                        xk1.A(hk0Var2, "$guard");
                        dd1 dd1Var3 = dd1Var2;
                        xk1.A(dd1Var3, "$downTime");
                        bd1 bd1Var3 = bd1Var;
                        xk1.A(bd1Var3, "$downRawX");
                        bd1 bd1Var4 = bd1Var2;
                        xk1.A(bd1Var4, "$downRawY");
                        dd1 dd1Var4 = dd1Var;
                        xk1.A(dd1Var4, "$lastClickTime");
                        xk1.A(this, "this$0");
                        if (motionEvent != null && hk0Var2.b(motionEvent)) {
                            return true;
                        }
                        if (motionEvent != null) {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                dd1Var3.c = System.currentTimeMillis();
                                bd1Var3.c = motionEvent.getRawX();
                                bd1Var4.c = motionEvent.getRawY();
                            } else if (actionMasked == 1 && System.currentTimeMillis() - dd1Var3.c < 180 && Math.abs(motionEvent.getRawX() - bd1Var3.c) < 15.0f && Math.abs(motionEvent.getRawY() - bd1Var4.c) < 15.0f) {
                                if (System.currentTimeMillis() - dd1Var4.c < 300) {
                                    gk0.b();
                                } else {
                                    dd1Var4.c = System.currentTimeMillis();
                                }
                            }
                        }
                        return false;
                    }
                });
                Timer timer = j;
                if (timer != null) {
                    timer.cancel();
                    j = null;
                }
                Timer timer2 = new Timer("FloatTemperature");
                j = timer2;
                timer2.schedule(new ms(10, this), 0L, 1500L);
            } catch (Exception e) {
                e = e;
                fq fqVar = Scene.e;
                nv1.Y("FloatMonitor Error\n" + e.getMessage(), i2);
            }
        } catch (Exception e2) {
            e = e2;
            i2 = 0;
        }
    }
}
