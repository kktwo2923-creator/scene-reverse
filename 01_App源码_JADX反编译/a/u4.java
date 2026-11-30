package a;

import com.omarea.Scene;
import com.omarea.common.ui.OverScrollListView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class u4 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityAppXposedConfig d;

    public /* synthetic */ u4(ActivityAppXposedConfig activityAppXposedConfig, int i) {
        this.c = i;
        this.d = activityAppXposedConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityAppXposedConfig activityAppXposedConfig = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityAppXposedConfig.o;
                xk1.A(activityAppXposedConfig, "this$0");
                ActivityAppXposedConfig.r(activityAppXposedConfig);
                return;
            default:
                ex0[] ex0VarArr2 = ActivityAppXposedConfig.o;
                xk1.A(activityAppXposedConfig, "this$0");
                ta1 ta1Var = activityAppXposedConfig.g;
                if (ta1Var == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                ta1Var.a();
                ArrayList arrayList = activityAppXposedConfig.j;
                OverScrollListView q = activityAppXposedConfig.q();
                fq fqVar = Scene.e;
                nv1.M(new yc0(q, activityAppXposedConfig, arrayList, 11));
                return;
        }
    }
}
