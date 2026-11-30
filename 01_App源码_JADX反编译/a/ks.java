package a;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.widget.TextView;
import com.omarea.ui.BatteryRealtimeStatus;
import com.omarea.ui.BatteryView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ks extends om1 implements as0 {
    public final /* synthetic */ BatteryRealtimeStatus g;
    public final /* synthetic */ zc1 h;
    public final /* synthetic */ float i;
    public final /* synthetic */ int j;
    public final /* synthetic */ double k;
    public final /* synthetic */ double l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks(BatteryRealtimeStatus batteryRealtimeStatus, zc1 zc1Var, float f, int i, double d, double d2, kz kzVar) {
        super(2, kzVar);
        this.g = batteryRealtimeStatus;
        this.h = zc1Var;
        this.i = f;
        this.j = i;
        this.k = d;
        this.l = d2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ks(this.g, this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        TextView charge_state;
        TextView battrystatus_level;
        TextView battery_size;
        TextView battery_temperature;
        TextView battery_status;
        TextView battery_power;
        TextView battery_charge_power;
        String str;
        BatteryView battery_capacity_chart;
        TextView battrystatus_level2;
        TextView battrystatus_level3;
        TextView battrystatus_level4;
        xk1.B1(obj);
        BatteryRealtimeStatus batteryRealtimeStatus = this.g;
        charge_state = batteryRealtimeStatus.getCharge_state();
        Context context = batteryRealtimeStatus.getContext();
        ym1 ym1Var = jt0.c;
        int i = jt0.i;
        zc1 zc1Var = this.h;
        int i2 = R.string.battery_status_unknown;
        if (i != 1) {
            if (i == 2) {
                zc1Var.c = true;
                i2 = R.string.battery_status_charging;
            } else if (i == 3) {
                i2 = R.string.battery_status_discharging;
            } else if (i == 4) {
                i2 = R.string.battery_status_not_charging;
            } else if (i == 5) {
                i2 = R.string.battery_status_full;
            }
        }
        charge_state.setText(context.getString(i2));
        float f = this.i;
        int i3 = this.j;
        if (f > -1.0f) {
            String str2 = f + "%";
            SpannableString spannableString = new SpannableString(str2);
            if (am1.d2(str2, ".")) {
                battrystatus_level3 = batteryRealtimeStatus.getBattrystatus_level();
                spannableString.setSpan(new AbsoluteSizeSpan((int) (battrystatus_level3.getTextSize() * 0.3d), false), am1.j2(str2, ".", 0, false, 6), am1.n2(str2, "%", 6), 33);
                battrystatus_level4 = batteryRealtimeStatus.getBattrystatus_level();
                spannableString.setSpan(new AbsoluteSizeSpan((int) (battrystatus_level4.getTextSize() * 0.5d), false), am1.j2(str2, "%", 0, false, 6), str2.length(), 33);
            }
            battrystatus_level2 = batteryRealtimeStatus.getBattrystatus_level();
            battrystatus_level2.setText(spannableString);
        } else {
            battrystatus_level = batteryRealtimeStatus.getBattrystatus_level();
            battrystatus_level.setText(i3 + "%");
        }
        battery_size = batteryRealtimeStatus.getBattery_size();
        double d = 1000;
        battery_size.setText(jt0.c() + "mAh (≈" + dl1.m(new Object[]{new Double(jt0.d() / d)}, 1, "%.1f", "format(format, *args)") + "Wh)");
        battery_temperature = batteryRealtimeStatus.getBattery_temperature();
        StringBuilder sb = new StringBuilder();
        double d2 = this.k;
        sb.append(d2);
        sb.append("℃");
        battery_temperature.setText(sb.toString());
        battery_status = batteryRealtimeStatus.getBattery_status();
        battery_status.setText(this.l + "v");
        battery_power = batteryRealtimeStatus.getBattery_power();
        battery_power.setText(jt0.e());
        battery_charge_power = batteryRealtimeStatus.getBattery_charge_power();
        if (zc1Var.c) {
            str = dl1.m(new Object[]{Double.valueOf((((jt0.h * jt0.f()) + (jt0.l ? 1.2d : 0.0d)) / 0.92d < 0.0d ? 0 : (int) r5) / d)}, 1, "%.1fW?", "format(format, *args)");
        } else {
            str = "--";
        }
        battery_charge_power.setText(str);
        battery_capacity_chart = batteryRealtimeStatus.getBattery_capacity_chart();
        battery_capacity_chart.getClass();
        int i4 = 100 - ((int) (((100.0f - i3) * 100.0d) / 100.0f));
        battery_capacity_chart.l = i4;
        battery_capacity_chart.t = (float) d2;
        battery_capacity_chart.m = i4;
        battery_capacity_chart.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ks ksVar = (ks) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ksVar.e(ur1Var);
        return ur1Var;
    }
}
