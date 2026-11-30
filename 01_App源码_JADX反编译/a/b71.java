package a;

import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityOtherSettings;
import com.omarea.vtools.activities.ActivityPerfBench;

/* loaded from: classes.dex */
public final /* synthetic */ class b71 implements View.OnClickListener {
    public final /* synthetic */ int c;

    public /* synthetic */ b71(int i) {
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ne0 ne0Var = ne0.p;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
            case 1:
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr = ActivityOtherSettings.t;
                fq fqVar = Scene.e;
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                nv1.O("scene_logview", ((Switch) view).isChecked());
                ge0.a(ne0Var, null);
                break;
            case 3:
                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                fq fqVar2 = Scene.e;
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                nv1.O("frame_time_monitor", ((Switch) view).isChecked());
                ge0.a(ne0Var, null);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                fq fqVar3 = Scene.e;
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                nv1.O("get_next_release", ((Switch) view).isChecked());
                break;
            case 5:
                ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                boolean isChecked = ((Switch) view).isChecked();
                fq fqVar4 = Scene.e;
                nv1.E().edit().putBoolean("float_accessibility_overlay", isChecked).apply();
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                fq fqVar5 = Scene.e;
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                nv1.O("layer_always_on", ((Switch) view).isChecked());
                break;
            case 7:
                ex0[] ex0VarArr6 = ActivityOtherSettings.t;
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                boolean isChecked2 = ((Switch) view).isChecked();
                fq fqVar6 = Scene.e;
                nv1.E().edit().putBoolean("kernel_mem", isChecked2).apply();
                break;
            case 8:
                ex0[] ex0VarArr7 = ActivityOtherSettings.t;
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                boolean isChecked3 = ((Switch) view).isChecked();
                fq fqVar7 = Scene.e;
                nv1.O("daemon_alive", isChecked3);
                f30 f30Var = f30.f142a;
                f30.E(Boolean.valueOf(isChecked3));
                break;
            case 9:
                ex0[] ex0VarArr8 = ActivityPerfBench.z;
                f30 f30Var2 = f30.f142a;
                f30.m("dumpsys battery reset");
                break;
            case 10:
                ex0[] ex0VarArr9 = pp0.x0;
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                if (!((CompoundButton) view).isChecked()) {
                    new kq1();
                    f30 f30Var3 = f30.f142a;
                    f30.p(2000L, "extreme-perf", "false");
                    break;
                } else {
                    new kq1();
                    f30 f30Var4 = f30.f142a;
                    f30.p(2000L, "extreme-perf", "true");
                    break;
                }
            case 11:
                ex0[] ex0VarArr10 = zq0.v0;
                break;
            case 12:
                uh0 uh0Var = gi0.z;
                break;
            default:
                WindowManager windowManager = sj0.n;
                fq fqVar8 = Scene.e;
                nv1.Y("未启用性能调节，无法切换模式", 0);
                break;
        }
    }
}
