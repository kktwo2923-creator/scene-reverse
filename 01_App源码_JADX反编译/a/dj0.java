package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class dj0 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ sj0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj0(sj0 sj0Var, int i) {
        super(0);
        this.d = i;
        this.e = sj0Var;
    }

    public final Boolean a() {
        int i = this.d;
        boolean z = true;
        sj0 sj0Var = this.e;
        switch (i) {
            case 1:
                ym1 ym1Var = to1.f592a;
                return Boolean.valueOf(to1.d(sj0Var.f547a));
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                fq fqVar = Scene.e;
                if (!nv1.E().getBoolean("dynamic_control", false) || (!nv1.E().getBoolean("daemon_auto", false) && !((Boolean) sj0Var.f.a()).booleanValue())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                Context context = sj0Var.f547a;
                xk1.A(context, "context");
                Object systemService = context.getSystemService("accessibility");
                xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
                while (true) {
                    if (it.hasNext()) {
                        String id = it.next().getId();
                        xk1.z(id, "serviceInfo.id");
                        if (am1.e2(id, "AccessibilitySceneMode", false)) {
                        }
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!((Boolean) this.e.f.a()).booleanValue()) {
                    fq fqVar = Scene.e;
                    if (!nv1.E().getBoolean("daemon_auto", false)) {
                        ym1 ym1Var = jt0.c;
                        break;
                    }
                }
                break;
        }
        return a();
    }
}
