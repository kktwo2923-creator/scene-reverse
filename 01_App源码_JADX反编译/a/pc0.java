package a;

import android.app.Application;
import android.os.BatteryManager;
import com.omarea.Scene;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class pc0 {
    public static boolean b;
    public static final ym1 c = new ym1(nc0.f);
    public static final ym1 d = new ym1(nc0.g);
    public static final ym1 e = new ym1(nc0.e);

    /* renamed from: a, reason: collision with root package name */
    public final BatteryManager f458a;

    public pc0(Application application) {
        Object systemService = application.getSystemService("batterymanager");
        xk1.y(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
        this.f458a = (BatteryManager) systemService;
    }

    public final void a(boolean z) {
        if (!z) {
            fq fqVar = Scene.e;
            if (nv1.E().contains((String) d.a())) {
                return;
            }
        }
        if (b) {
            return;
        }
        b = true;
        dd1 dd1Var = new dd1();
        dd1Var.c = b();
        ArrayList arrayList = new ArrayList();
        q30.K0(q30.b(za0.b), null, new oc0(this, dd1Var, new cd1(), arrayList, null), 3);
    }

    public final long b() {
        return this.f458a.getLongProperty(2);
    }
}
