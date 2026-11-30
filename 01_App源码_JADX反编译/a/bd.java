package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityMonitorDesigner;

/* loaded from: classes.dex */
public final class bd extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ bd1 e;
    public final /* synthetic */ ActivityMonitorDesigner f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd(bd1 bd1Var, ActivityMonitorDesigner activityMonitorDesigner, int i) {
        super(1);
        this.d = i;
        this.e = bd1Var;
        this.f = activityMonitorDesigner;
    }

    public final void a(int i) {
        int i2 = this.d;
        ActivityMonitorDesigner activityMonitorDesigner = this.f;
        bd1 bd1Var = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                float f = (i / 100.0f) + 1;
                bd1Var.c = f;
                fq fqVar = Scene.e;
                nv1.E().edit().putFloat("monitor_general2_scale", f).commit();
                ex0[] ex0VarArr = ActivityMonitorDesigner.o;
                activityMonitorDesigner.q().setScaleX(bd1Var.c);
                activityMonitorDesigner.q().setScaleY(bd1Var.c);
                break;
            default:
                float f2 = (i / 100.0f) + 1;
                bd1Var.c = f2;
                fq fqVar2 = Scene.e;
                nv1.E().edit().putFloat("monitor_general2_lh", f2).commit();
                ex0[] ex0VarArr2 = ActivityMonitorDesigner.o;
                activityMonitorDesigner.q().setLineSpacingMultiplier(bd1Var.c);
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a(((Number) obj).intValue());
                break;
            default:
                a(((Number) obj).intValue());
                break;
        }
        return ur1Var;
    }
}
