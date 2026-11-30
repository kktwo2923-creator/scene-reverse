package a;

import android.os.BatteryManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class gt0 extends tx0 implements lr0 {
    public static final gt0 e = new gt0(0);
    public static final gt0 f = new gt0(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gt0(int i) {
        super(0);
        this.d = i;
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fq fqVar = Scene.e;
                Object systemService = nv1.u().getSystemService("batterymanager");
                xk1.y(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
                return (BatteryManager) systemService;
            default:
                fq fqVar2 = Scene.e;
                return Integer.valueOf((int) mz.r(nv1.u()));
        }
    }
}
