package a;

import android.widget.ListView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAppConfig2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class x3 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityAppConfig2 d;

    public /* synthetic */ x3(ActivityAppConfig2 activityAppConfig2, int i) {
        this.c = i;
        this.d = activityAppConfig2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityAppConfig2 activityAppConfig2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityAppConfig2.s;
                xk1.A(activityAppConfig2, "this$0");
                fv fvVar = activityAppConfig2.n;
                fvVar.getClass();
                try {
                    fvVar.getWritableDatabase().execSQL("update scene_config3 set alone_light = 0, fg_cgroup_mem = '', screen_orientation = ?, bg_cgroup_mem = '', dynamic_boost_mem = 0, show_monitor = 0", new Object[]{-1});
                } catch (Exception unused) {
                }
                activityAppConfig2.t().edit().clear().apply();
                new sn(21).x();
                activityAppConfig2.recreate();
                return;
            default:
                ta1 ta1Var = activityAppConfig2.i;
                if (ta1Var == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                ta1Var.a();
                ArrayList arrayList = activityAppConfig2.m;
                ListView s = activityAppConfig2.s();
                fq fqVar = Scene.e;
                nv1.M(new yc0(s, activityAppConfig2, arrayList, 9));
                return;
        }
    }
}
