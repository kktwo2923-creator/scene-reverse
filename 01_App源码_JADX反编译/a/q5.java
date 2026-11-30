package a;

import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityChargeControl;
import java.util.Arrays;

/* loaded from: classes.dex */
public final /* synthetic */ class q5 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityChargeControl d;

    public /* synthetic */ q5(ActivityChargeControl activityChargeControl, int i) {
        this.c = i;
        this.d = activityChargeControl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        final int i2 = 0;
        final int i3 = 1;
        final ActivityChargeControl activityChargeControl = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                boolean isChecked = ((CompoundButton) view).isChecked();
                SharedPreferences sharedPreferences = activityChargeControl.H;
                if (sharedPreferences == null) {
                    xk1.C1("spf");
                    throw null;
                }
                sharedPreferences.edit().putBoolean("qc_booster", isChecked).apply();
                if (!isChecked) {
                    fq fqVar = Scene.e;
                    nv1.X(R.string.battery_qc_rehoot_desc, 1);
                    return;
                } else {
                    ActivityChargeControl.s();
                    fq fqVar2 = Scene.e;
                    nv1.X(R.string.battery_auto_boot_desc, 1);
                    return;
                }
            case 1:
                ex0[] ex0VarArr2 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                SharedPreferences sharedPreferences2 = activityChargeControl.H;
                if (sharedPreferences2 == null) {
                    xk1.C1("spf");
                    throw null;
                }
                int i4 = sharedPreferences2.getInt("time_get_up", 420);
                new TimePickerDialog(activityChargeControl.getContext(), new TimePickerDialog.OnTimeSetListener() { // from class: a.s5
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i5, int i6) {
                        int i7 = i2;
                        ActivityChargeControl activityChargeControl2 = activityChargeControl;
                        switch (i7) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr3 = ActivityChargeControl.L;
                                xk1.A(activityChargeControl2, "this$0");
                                SharedPreferences sharedPreferences3 = activityChargeControl2.H;
                                if (sharedPreferences3 == null) {
                                    xk1.C1("spf");
                                    throw null;
                                }
                                sharedPreferences3.edit().putInt("time_get_up", (i5 * 60) + i6).apply();
                                TextView textView = (TextView) activityChargeControl2.i.a(ActivityChargeControl.L[5]);
                                String string = activityChargeControl2.getString(R.string.battery_night_mode_time);
                                xk1.z(string, "getString(R.string.battery_night_mode_time)");
                                String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i6)}, 2));
                                xk1.z(format, "format(format, *args)");
                                textView.setText(format);
                                ActivityChargeControl.s();
                                return;
                            default:
                                ex0[] ex0VarArr4 = ActivityChargeControl.L;
                                xk1.A(activityChargeControl2, "this$0");
                                SharedPreferences sharedPreferences4 = activityChargeControl2.H;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("spf");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("time_slepp", (i5 * 60) + i6).apply();
                                TextView textView2 = (TextView) activityChargeControl2.k.a(ActivityChargeControl.L[7]);
                                String string2 = activityChargeControl2.getString(R.string.battery_night_mode_time);
                                xk1.z(string2, "getString(R.string.battery_night_mode_time)");
                                String format2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i6)}, 2));
                                xk1.z(format2, "format(format, *args)");
                                textView2.setText(format2);
                                ActivityChargeControl.s();
                                return;
                        }
                    }
                }, i4 / 60, i4 % 60, true).show();
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                SharedPreferences sharedPreferences3 = activityChargeControl.H;
                if (sharedPreferences3 == null) {
                    xk1.C1("spf");
                    throw null;
                }
                int i5 = sharedPreferences3.getInt("time_slepp", 1350);
                new TimePickerDialog(activityChargeControl.getContext(), new TimePickerDialog.OnTimeSetListener() { // from class: a.s5
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i52, int i6) {
                        int i7 = i3;
                        ActivityChargeControl activityChargeControl2 = activityChargeControl;
                        switch (i7) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr32 = ActivityChargeControl.L;
                                xk1.A(activityChargeControl2, "this$0");
                                SharedPreferences sharedPreferences32 = activityChargeControl2.H;
                                if (sharedPreferences32 == null) {
                                    xk1.C1("spf");
                                    throw null;
                                }
                                sharedPreferences32.edit().putInt("time_get_up", (i52 * 60) + i6).apply();
                                TextView textView = (TextView) activityChargeControl2.i.a(ActivityChargeControl.L[5]);
                                String string = activityChargeControl2.getString(R.string.battery_night_mode_time);
                                xk1.z(string, "getString(R.string.battery_night_mode_time)");
                                String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i52), Integer.valueOf(i6)}, 2));
                                xk1.z(format, "format(format, *args)");
                                textView.setText(format);
                                ActivityChargeControl.s();
                                return;
                            default:
                                ex0[] ex0VarArr4 = ActivityChargeControl.L;
                                xk1.A(activityChargeControl2, "this$0");
                                SharedPreferences sharedPreferences4 = activityChargeControl2.H;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("spf");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("time_slepp", (i52 * 60) + i6).apply();
                                TextView textView2 = (TextView) activityChargeControl2.k.a(ActivityChargeControl.L[7]);
                                String string2 = activityChargeControl2.getString(R.string.battery_night_mode_time);
                                xk1.z(string2, "getString(R.string.battery_night_mode_time)");
                                String format2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i52), Integer.valueOf(i6)}, 2));
                                xk1.z(format2, "format(format, *args)");
                                textView2.setText(format2);
                                ActivityChargeControl.s();
                                return;
                        }
                    }
                }, i5 / 60, i5 % 60, true).show();
                return;
            case 3:
                ex0[] ex0VarArr4 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                CompoundButton compoundButton = (CompoundButton) view;
                boolean isChecked2 = compoundButton.isChecked();
                if (isChecked2) {
                    SharedPreferences sharedPreferences4 = activityChargeControl.H;
                    if (sharedPreferences4 == null) {
                        xk1.C1("spf");
                        throw null;
                    }
                    if (!sharedPreferences4.getBoolean("qc_booster", false)) {
                        Toast.makeText(activityChargeControl.getContext(), activityChargeControl.getString(R.string.battery_require) + " " + activityChargeControl.getString(R.string.battery_qc_charger), 1).show();
                        compoundButton.setChecked(false);
                        return;
                    }
                }
                SharedPreferences sharedPreferences5 = activityChargeControl.H;
                if (sharedPreferences5 == null) {
                    xk1.C1("spf");
                    throw null;
                }
                sharedPreferences5.edit().putBoolean("sleep_time", isChecked2).apply();
                ActivityChargeControl.s();
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                SharedPreferences sharedPreferences6 = activityChargeControl.H;
                if (sharedPreferences6 == null) {
                    xk1.C1("spf");
                    throw null;
                }
                SharedPreferences.Editor edit = sharedPreferences6.edit();
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                CompoundButton compoundButton2 = (CompoundButton) view;
                edit.putBoolean("bp", compoundButton2.isChecked()).apply();
                if (!compoundButton2.isChecked()) {
                    activityChargeControl.G.getClass();
                    rs.i();
                    return;
                } else {
                    ActivityChargeControl.s();
                    fq fqVar3 = Scene.e;
                    nv1.X(R.string.battery_auto_boot_desc, 1);
                    return;
                }
            case 5:
                ex0[] ex0VarArr6 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                SharedPreferences sharedPreferences7 = activityChargeControl.H;
                if (sharedPreferences7 == null) {
                    xk1.C1("spf");
                    throw null;
                }
                SharedPreferences.Editor edit2 = sharedPreferences7.edit();
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                CompoundButton compoundButton3 = (CompoundButton) view;
                edit2.putBoolean("cdp_disable", compoundButton3.isChecked()).apply();
                if (!compoundButton3.isChecked()) {
                    activityChargeControl.G.getClass();
                    rs.i();
                    return;
                } else {
                    ActivityChargeControl.s();
                    fq fqVar4 = Scene.e;
                    nv1.X(R.string.battery_auto_boot_desc, 1);
                    return;
                }
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr7 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                boolean isChecked3 = ((CompoundButton) view).isChecked();
                activityChargeControl.G.getClass();
                lx0 lx0Var = lx0.f363a;
                if (lx0.l("/sys/class/power_supply/usb/pd_allowed", isChecked3 ? "1" : "0")) {
                    lx0.l("/sys/class/power_supply/usb/pd_active", "1");
                    return;
                }
                return;
            case 7:
                ex0[] ex0VarArr8 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                boolean isChecked4 = ((Checkable) view).isChecked();
                activityChargeControl.G.getClass();
                lx0 lx0Var2 = lx0.f363a;
                lx0.l("/sys/class/power_supply/battery/step_charging_enabled", isChecked4 ? "1" : "0");
                return;
            case 8:
                ex0[] ex0VarArr9 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                activityChargeControl.G.getClass();
                rs.h();
                return;
            case 9:
                ex0[] ex0VarArr10 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                activityChargeControl.G.getClass();
                rs.i();
                return;
            case 10:
                ex0[] ex0VarArr11 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                new n1(activityChargeControl, 17).m(new u5(activityChargeControl, 1));
                return;
            case 11:
                ex0[] ex0VarArr12 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                Toast.makeText(activityChargeControl, activityChargeControl.getString(R.string.device_unsupport), 0).show();
                return;
            case 12:
                ex0[] ex0VarArr13 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                new n1(activityChargeControl, 17).m(new u5(activityChargeControl, 0));
                return;
            default:
                ex0[] ex0VarArr14 = ActivityChargeControl.L;
                xk1.A(activityChargeControl, "this$0");
                Toast.makeText(activityChargeControl, activityChargeControl.getString(R.string.device_unsupport), 0).show();
                return;
        }
    }
}
