package a;

import android.widget.LinearLayout;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final class be extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityPowerBench e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be(ActivityPowerBench activityPowerBench, int i) {
        super(1);
        this.d = i;
        this.e = activityPowerBench;
    }

    public final String a(int i) {
        int i2 = this.d;
        ActivityPowerBench activityPowerBench = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr = ActivityPowerBench.U;
                break;
            case 3:
                ex0[] ex0VarArr2 = ActivityPowerBench.U;
                break;
        }
        return String.valueOf(((Number) activityPowerBench.R.get(i)).intValue() / 1000);
    }

    public final void c(int i) {
        int i2 = this.d;
        ActivityPowerBench activityPowerBench = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr = ActivityPowerBench.U;
                if (activityPowerBench.w().getProgress() < i) {
                    activityPowerBench.w().setProgress(i);
                    break;
                }
                break;
            default:
                ex0[] ex0VarArr2 = ActivityPowerBench.U;
                if (activityPowerBench.x().getProgress() > i) {
                    activityPowerBench.x().setProgress(i);
                    break;
                }
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        ActivityPowerBench activityPowerBench = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                mj1 mj1Var = (mj1) obj;
                xk1.A(mj1Var, "it");
                ex0[] ex0VarArr = ActivityPowerBench.U;
                y81 G = activityPowerBench.G();
                String str = mj1Var.c;
                xk1.x(str);
                long parseLong = Long.parseLong(str);
                G.a().delete("session", "id = ?", new String[]{String.valueOf(parseLong)});
                G.a().delete("records", "session = ?", new String[]{String.valueOf(parseLong)});
                break;
            case 1:
                pb1 pb1Var = (pb1) obj;
                xk1.A(pb1Var, "it");
                ex0[] ex0VarArr2 = ActivityPowerBench.U;
                String str2 = ((String[]) activityPowerBench.Q.a())[pb1Var.c()];
                xk1.z(str2, "calcModes[it.getCheckedIndex()]");
                ((LinearLayout) activityPowerBench.l.a(ActivityPowerBench.U[9])).setVisibility((xk1.g(str2, "int") || xk1.g(str2, "float")) ? 0 : 8);
                if (xk1.g(str2, "pi")) {
                    fq fqVar = Scene.e;
                    String string = activityPowerBench.getString(R.string.pb_pi_warn);
                    xk1.z(string, "getString(R.string.pb_pi_warn)");
                    nv1.Y(string, 0);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                c(((Number) obj).intValue());
                break;
            case 5:
                c(((Number) obj).intValue());
                break;
        }
        return a(((Number) obj).intValue());
    }
}
