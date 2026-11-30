package a;

import android.content.SharedPreferences;
import android.widget.LinearLayout;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAppDetails;

/* loaded from: classes.dex */
public final class m4 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityAppDetails e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m4(ActivityAppDetails activityAppDetails, int i) {
        super(1);
        this.d = i;
        this.e = activityAppDetails;
    }

    public final void a(int i) {
        int i2 = this.d;
        ActivityAppDetails activityAppDetails = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                activityAppDetails.T.i(activityAppDetails.N, Integer.valueOf(i), null);
                activityAppDetails.z();
                break;
            default:
                activityAppDetails.T.i(activityAppDetails.N, null, Integer.valueOf(i));
                activityAppDetails.z();
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a(((Number) obj).intValue());
                break;
            case 1:
                a(((Number) obj).intValue());
                break;
            default:
                pb1 pb1Var = (pb1) obj;
                xk1.A(pb1Var, "it");
                boolean z = pb1Var.c() == 1;
                ActivityAppDetails activityAppDetails = this.e;
                activityAppDetails.W = z;
                activityAppDetails.s().setEnabled(activityAppDetails.W);
                String str = activityAppDetails.N;
                boolean z2 = activityAppDetails.W;
                bk bkVar = activityAppDetails.U;
                bkVar.getClass();
                xk1.A(str, "app");
                ((SharedPreferences) bkVar.d).edit().putBoolean(str, z2).apply();
                if (activityAppDetails.W) {
                    activityAppDetails.v().setVisibility(8);
                    activityAppDetails.t().setVisibility(activityAppDetails.s().isChecked() ? 0 : 8);
                } else {
                    activityAppDetails.v().setVisibility(activityAppDetails.u().getVisibility());
                    activityAppDetails.t().setVisibility(8);
                }
                if (((Boolean) activityAppDetails.V.h.a()).booleanValue()) {
                    ex0[] ex0VarArr = ActivityAppDetails.Y;
                    ((LinearLayout) activityAppDetails.q.a(ex0VarArr[15])).setVisibility(((LinearLayout) activityAppDetails.o.a(ex0VarArr[13])).getVisibility());
                    break;
                }
                break;
        }
        return ur1Var;
    }
}
