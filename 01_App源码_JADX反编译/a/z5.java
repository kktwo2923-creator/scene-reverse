package a;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.charge.ChargeCurveView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityChargeControl;
import com.omarea.vtools.activities.ActivityChargeStat;
import com.omarea.vtools.activities.ActivityPowerStat;

/* loaded from: classes.dex */
public final /* synthetic */ class z5 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityChargeStat d;

    public /* synthetic */ z5(ActivityChargeStat activityChargeStat, int i) {
        this.c = i;
        this.d = activityChargeStat;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        ActivityChargeStat activityChargeStat = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                new ql(22, 0).Q(activityChargeStat);
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView q = activityChargeStat.q();
                q.y = !q.y;
                q.i();
                view.setAlpha(q.y ? 1.0f : 0.3f);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                int i2 = activityChargeStat.y;
                fv fvVar = activityChargeStat.w;
                fvVar.o(i2);
                Toast.makeText(activityChargeStat.getContext(), activityChargeStat.getString(R.string.power_cleared), 0).show();
                if (!activityChargeStat.x) {
                    activityChargeStat.y = fvVar.i();
                }
                activityChargeStat.r();
                break;
            case 3:
                ex0[] ex0VarArr4 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                q30.K0(q30.b(za0.b), null, new a6(2, null), 3);
                new l60(activityChargeStat, activityChargeStat.getThemeMode(), activityChargeStat.y, new p20(6, activityChargeStat), 1).W(activityChargeStat.getSupportFragmentManager(), "BatteryRecords");
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                activityChargeStat.startActivity(new Intent(activityChargeStat.getContext(), (Class<?>) ActivityPowerStat.class));
                break;
            case 5:
                ex0[] ex0VarArr6 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView p = activityChargeStat.p();
                boolean z = !p.u;
                p.u = z;
                p.m = false;
                p.i = -1.0f;
                p.l = false;
                view.setAlpha(z ? 0.3f : 1.0f);
                ex0[] ex0VarArr7 = ActivityChargeStat.C;
                ((TextView) activityChargeStat.i.a(ex0VarArr7[5])).setText(activityChargeStat.getString(z ? R.string.charge_power : R.string.charge_current));
                ((TextView) activityChargeStat.j.a(ex0VarArr7[6])).setText(z ? "■ PWR(W)" : "■ CUR(A)");
                activityChargeStat.p().j(activityChargeStat.y);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr8 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView p2 = activityChargeStat.p();
                p2.v = !p2.v;
                p2.i();
                view.setAlpha(p2.v ? 1.0f : 0.3f);
                break;
            case 7:
                ex0[] ex0VarArr9 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView p3 = activityChargeStat.p();
                p3.w = !p3.w;
                p3.i();
                view.setAlpha(p3.w ? 1.0f : 0.3f);
                break;
            case 8:
                ex0[] ex0VarArr10 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView p4 = activityChargeStat.p();
                p4.x = !p4.x;
                p4.i();
                view.setAlpha(p4.x ? 1.0f : 0.3f);
                break;
            case 9:
                ex0[] ex0VarArr11 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView p5 = activityChargeStat.p();
                p5.y = !p5.y;
                p5.i();
                view.setAlpha(p5.y ? 1.0f : 0.3f);
                break;
            case 10:
                ex0[] ex0VarArr12 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView q2 = activityChargeStat.q();
                q2.v = !q2.v;
                q2.i();
                view.setAlpha(q2.v ? 1.0f : 0.3f);
                break;
            case 11:
                ex0[] ex0VarArr13 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView q3 = activityChargeStat.q();
                q3.w = !q3.w;
                q3.i();
                view.setAlpha(q3.w ? 1.0f : 0.3f);
                break;
            case 12:
                ex0[] ex0VarArr14 = ActivityChargeStat.C;
                xk1.A(activityChargeStat, "this$0");
                ChargeCurveView q4 = activityChargeStat.q();
                q4.x = !q4.x;
                q4.i();
                view.setAlpha(q4.x ? 1.0f : 0.3f);
                break;
            default:
                activityChargeStat.startActivity(new Intent(activityChargeStat.getContext(), (Class<?>) ActivityChargeControl.class));
                break;
        }
    }
}
