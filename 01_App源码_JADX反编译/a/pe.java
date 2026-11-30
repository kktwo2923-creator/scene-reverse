package a;

import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityChargeControl;
import com.omarea.vtools.activities.ActivityChargeStat;
import com.omarea.vtools.activities.ActivityPowerStat;

/* loaded from: classes.dex */
public final /* synthetic */ class pe implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityPowerStat d;

    public /* synthetic */ pe(ActivityPowerStat activityPowerStat, int i) {
        this.c = i;
        this.d = activityPowerStat;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        ActivityPowerStat activityPowerStat = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                new ql(22, 0).Q(activityPowerStat);
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                activityPowerStat.startActivity(new Intent(activityPowerStat.getContext(), (Class<?>) ActivityChargeStat.class));
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                activityPowerStat.r().setLadder(!activityPowerStat.r().getLadder());
                break;
            case 3:
                ex0[] ex0VarArr4 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                activityPowerStat.r().setShowIcons(!activityPowerStat.r().getShowIcons());
                activityPowerStat.r().b();
                fq fqVar = Scene.e;
                nv1.O("power_show_icons", activityPowerStat.r().getShowIcons());
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                fq fqVar2 = Scene.e;
                boolean z = !nv1.t("pu_sort_with_sum", true);
                nv1.O("pu_sort_with_sum", z);
                view.setAlpha(z ? 1.0f : 0.3f);
                wb1 adapter = activityPowerStat.q().getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.power.AdapterBatteryStats");
                zi ziVar = (zi) adapter;
                if (ziVar.j != z) {
                    ziVar.j = z;
                    ziVar.s();
                    ziVar.f();
                    break;
                }
                break;
            case 5:
                ex0[] ex0VarArr6 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                fq fqVar3 = Scene.e;
                boolean z2 = !nv1.t("pu_watt_mode", true);
                nv1.O("pu_watt_mode", z2);
                view.setAlpha(z2 ? 0.3f : 1.0f);
                activityPowerStat.s();
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr7 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                fq fqVar4 = Scene.e;
                boolean z3 = !nv1.t("pu_group_mode", false);
                nv1.O("pu_group_mode", z3);
                view.setAlpha(z3 ? 1.0f : 0.3f);
                wb1 adapter2 = activityPowerStat.q().getAdapter();
                zi ziVar2 = adapter2 instanceof zi ? (zi) adapter2 : null;
                if (ziVar2 != null && ziVar2.l != z3) {
                    ziVar2.l = z3;
                    ziVar2.s();
                    ziVar2.f();
                    break;
                }
                break;
            case 7:
                ex0[] ex0VarArr8 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                q30.K0(q30.b(za0.b), null, new te(new mz(), activityPowerStat, null), 3);
                break;
            case 8:
                ex0[] ex0VarArr9 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                activityPowerStat.z.o(activityPowerStat.A);
                Toast.makeText(activityPowerStat.getContext(), activityPowerStat.getString(R.string.power_cleared), 0).show();
                activityPowerStat.s();
                activityPowerStat.r().b();
                break;
            case 9:
                ex0[] ex0VarArr10 = ActivityPowerStat.D;
                xk1.A(activityPowerStat, "this$0");
                q30.K0(q30.b(za0.b), null, new qe(2, null), 3);
                new l60(activityPowerStat, activityPowerStat.getThemeMode(), activityPowerStat.A, new p20(10, activityPowerStat), 0).W(activityPowerStat.getSupportFragmentManager(), "BatteryRecords");
                break;
            default:
                activityPowerStat.startActivity(new Intent(activityPowerStat.getContext(), (Class<?>) ActivityChargeControl.class));
                break;
        }
    }
}
