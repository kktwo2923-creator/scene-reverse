package a;

import android.app.ActivityManager;
import android.content.Context;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.fw.FloatMonitorRender;

/* loaded from: classes.dex */
public final class ni0 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ FloatMonitorRender e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ni0(FloatMonitorRender floatMonitorRender, int i) {
        super(0);
        this.d = i;
        this.e = floatMonitorRender;
    }

    @Override // a.lr0
    public final Object b() {
        int i = this.d;
        FloatMonitorRender floatMonitorRender = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Object systemService = floatMonitorRender.getContext().getApplicationContext().getSystemService("activity");
                xk1.y(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                return (ActivityManager) systemService;
            default:
                Context applicationContext = floatMonitorRender.getContext().getApplicationContext();
                xk1.z(applicationContext, "context.applicationContext");
                return new sm1(applicationContext);
        }
    }
}
