package com.omarea.vtools.activities;

import a.am1;
import a.aw;
import a.c00;
import a.dl1;
import a.ed1;
import a.ex0;
import a.f;
import a.f30;
import a.f4;
import a.fd1;
import a.gu1;
import a.im0;
import a.j40;
import a.lx0;
import a.mz;
import a.p5;
import a.q30;
import a.q5;
import a.rs;
import a.sd0;
import a.sl1;
import a.t5;
import a.v5;
import a.va1;
import a.x5;
import a.xk1;
import a.za0;
import a.zx0;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityChargeControl;
import java.util.Timer;

/* loaded from: classes.dex */
public final class ActivityChargeControl extends p5 {
    public static final /* synthetic */ ex0[] L;
    public Timer F;
    public SharedPreferences H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final gu1 d = xk1.o(this, R.id.battery_bp_level_desc);
    public final gu1 e = xk1.o(this, R.id.battery_charge_speed_ext);
    public final gu1 f = xk1.o(this, R.id.battery_forgery);
    public final gu1 g = xk1.o(this, R.id.battery_forgery_full_now);
    public final gu1 h = xk1.o(this, R.id.battery_forgery_ratio);
    public final gu1 i = xk1.o(this, R.id.battery_get_up);
    public final gu1 j = xk1.o(this, R.id.battery_night_mode);
    public final gu1 k = xk1.o(this, R.id.battery_sleep);
    public final gu1 l = xk1.o(this, R.id.battery_uevent);
    public final gu1 m = xk1.o(this, R.id.battery_usb);
    public final gu1 n = xk1.o(this, R.id.battery_usb_uevent);
    public final gu1 o = xk1.o(this, R.id.bp_cardview);
    public final gu1 p = xk1.o(this, R.id.bp_disable_charge);
    public final gu1 q = xk1.o(this, R.id.bp_enable_charge);
    public final gu1 r = xk1.o(this, R.id.settings_bp);
    public final gu1 s = xk1.o(this, R.id.settings_bp_level);
    public final gu1 t = xk1.o(this, R.id.settings_cdp_disable);
    public final gu1 u = xk1.o(this, R.id.settings_pd);
    public final gu1 v = xk1.o(this, R.id.settings_pd_state);
    public final gu1 w = xk1.o(this, R.id.settings_pd_support);
    public final gu1 x = xk1.o(this, R.id.settings_qc);
    public final gu1 y = xk1.o(this, R.id.settings_qc_limit);
    public final gu1 z = xk1.o(this, R.id.settings_qc_limit_current);
    public final gu1 A = xk1.o(this, R.id.settings_qc_limit_desc);
    public final gu1 B = xk1.o(this, R.id.settings_qc_panel);
    public final gu1 C = xk1.o(this, R.id.settings_step_charge);
    public final gu1 D = xk1.o(this, R.id.settings_step_charge_enabled);
    public final gu1 E = xk1.o(this, R.id.view_realtime_values);
    public final rs G = new rs();

    static {
        va1 va1Var = new va1(ActivityChargeControl.class, "battery_bp_level_desc", "getBattery_bp_level_desc()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        L = new ex0[]{va1Var, new va1(ActivityChargeControl.class, "battery_charge_speed_ext", "getBattery_charge_speed_ext()Landroid/widget/LinearLayout;"), new va1(ActivityChargeControl.class, "battery_forgery", "getBattery_forgery()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityChargeControl.class, "battery_forgery_full_now", "getBattery_forgery_full_now()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "battery_forgery_ratio", "getBattery_forgery_ratio()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "battery_get_up", "getBattery_get_up()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "battery_night_mode", "getBattery_night_mode()Landroid/widget/Switch;"), new va1(ActivityChargeControl.class, "battery_sleep", "getBattery_sleep()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "battery_uevent", "getBattery_uevent()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "battery_usb", "getBattery_usb()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityChargeControl.class, "battery_usb_uevent", "getBattery_usb_uevent()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "bp_cardview", "getBp_cardview()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityChargeControl.class, "bp_disable_charge", "getBp_disable_charge()Landroid/widget/Button;"), new va1(ActivityChargeControl.class, "bp_enable_charge", "getBp_enable_charge()Landroid/widget/Button;"), new va1(ActivityChargeControl.class, "settings_bp", "getSettings_bp()Landroid/widget/Switch;"), new va1(ActivityChargeControl.class, "settings_bp_level", "getSettings_bp_level()Landroid/widget/SeekBar;"), new va1(ActivityChargeControl.class, "settings_cdp_disable", "getSettings_cdp_disable()Landroid/widget/Switch;"), new va1(ActivityChargeControl.class, "settings_pd", "getSettings_pd()Landroid/widget/Switch;"), new va1(ActivityChargeControl.class, "settings_pd_state", "getSettings_pd_state()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "settings_pd_support", "getSettings_pd_support()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityChargeControl.class, "settings_qc", "getSettings_qc()Landroid/widget/Switch;"), new va1(ActivityChargeControl.class, "settings_qc_limit", "getSettings_qc_limit()Landroid/widget/SeekBar;"), new va1(ActivityChargeControl.class, "settings_qc_limit_current", "getSettings_qc_limit_current()Landroid/widget/TextView;"), new va1(ActivityChargeControl.class, "settings_qc_limit_desc", "getSettings_qc_limit_desc()Landroid/widget/EditText;"), new va1(ActivityChargeControl.class, "settings_qc_panel", "getSettings_qc_panel()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityChargeControl.class, "settings_step_charge", "getSettings_step_charge()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityChargeControl.class, "settings_step_charge_enabled", "getSettings_step_charge_enabled()Landroid/widget/Switch;"), new va1(ActivityChargeControl.class, "view_realtime_values", "getView_realtime_values()Lcom/omarea/ui/BatteryRealtimeStatus;")};
    }

    public static void s() {
        int P;
        c00 c00Var = za0.b;
        v5 v5Var = new v5(2, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, v5Var) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, v5Var);
        do {
            P = zx0Var.P(zx0Var.C());
            if (P == 0) {
                return;
            }
        } while (P != 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0342  */
    /* JADX WARN: Type inference failed for: r12v0, types: [a.r5] */
    /* JADX WARN: Type inference failed for: r9v5, types: [a.r5] */
    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        SharedPreferences sharedPreferences;
        super.onCreate(bundle);
        setContentView(R.layout.activity_charge_control);
        setBackArrow();
        final int i = 0;
        SharedPreferences sharedPreferences2 = getSharedPreferences("charge", 0);
        xk1.z(sharedPreferences2, "getSharedPreferences(Spf…PF, Context.MODE_PRIVATE)");
        this.H = sharedPreferences2;
        rs rsVar = this.G;
        this.I = rsVar.g();
        final int i2 = 1;
        this.J = mz.p("/sys/class/power_supply/usb/pd_allowed") || mz.p("/sys/class/power_supply/usb/pd_active");
        boolean z = !this.I && rsVar.f();
        this.K = z;
        ex0[] ex0VarArr = L;
        int i3 = 8;
        if (z) {
            ((TextView) this.z.a(ex0VarArr[22])).setVisibility(8);
        }
        p().setOnClickListener(new q5(this, i));
        int i4 = 4;
        p().setOnCheckedChangeListener(new aw(i4, this));
        ex0 ex0Var = ex0VarArr[14];
        gu1 gu1Var = this.r;
        ((Switch) gu1Var.a(ex0Var)).setOnClickListener(new q5(this, i4));
        ((Switch) this.t.a(ex0VarArr[16])).setOnClickListener(new q5(this, 5));
        SeekBar seekBar = (SeekBar) this.s.a(ex0VarArr[15]);
        ?? r12 = new Runnable(this) { // from class: a.r5
            public final /* synthetic */ ActivityChargeControl d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i;
                ActivityChargeControl activityChargeControl = this.d;
                switch (i5) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityChargeControl.L;
                        xk1.A(activityChargeControl, "this$0");
                        ActivityChargeControl.s();
                        return;
                    default:
                        ex0[] ex0VarArr3 = ActivityChargeControl.L;
                        xk1.A(activityChargeControl, "this$0");
                        SharedPreferences sharedPreferences3 = activityChargeControl.H;
                        if (sharedPreferences3 == null) {
                            xk1.C1("spf");
                            throw null;
                        }
                        int i6 = sharedPreferences3.getInt("charge_limit_ma", 3000);
                        SharedPreferences sharedPreferences4 = activityChargeControl.H;
                        if (sharedPreferences4 == null) {
                            xk1.C1("spf");
                            throw null;
                        }
                        if (sharedPreferences4.getBoolean("qc_booster", false)) {
                            activityChargeControl.G.getClass();
                            rs.j(i6, false);
                        }
                        ActivityChargeControl.s();
                        return;
                }
            }
        };
        SharedPreferences sharedPreferences3 = this.H;
        if (sharedPreferences3 == null) {
            xk1.C1("spf");
            throw null;
        }
        seekBar.setOnSeekBarChangeListener(new t5(r12, sharedPreferences3, (TextView) this.d.a(ex0VarArr[0]), 1));
        SeekBar q = q();
        ?? r9 = new Runnable(this) { // from class: a.r5
            public final /* synthetic */ ActivityChargeControl d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i2;
                ActivityChargeControl activityChargeControl = this.d;
                switch (i5) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityChargeControl.L;
                        xk1.A(activityChargeControl, "this$0");
                        ActivityChargeControl.s();
                        return;
                    default:
                        ex0[] ex0VarArr3 = ActivityChargeControl.L;
                        xk1.A(activityChargeControl, "this$0");
                        SharedPreferences sharedPreferences32 = activityChargeControl.H;
                        if (sharedPreferences32 == null) {
                            xk1.C1("spf");
                            throw null;
                        }
                        int i6 = sharedPreferences32.getInt("charge_limit_ma", 3000);
                        SharedPreferences sharedPreferences4 = activityChargeControl.H;
                        if (sharedPreferences4 == null) {
                            xk1.C1("spf");
                            throw null;
                        }
                        if (sharedPreferences4.getBoolean("qc_booster", false)) {
                            activityChargeControl.G.getClass();
                            rs.j(i6, false);
                        }
                        ActivityChargeControl.s();
                        return;
                }
            }
        };
        SharedPreferences sharedPreferences4 = this.H;
        if (sharedPreferences4 == null) {
            xk1.C1("spf");
            throw null;
        }
        ex0 ex0Var2 = ex0VarArr[23];
        gu1 gu1Var2 = this.A;
        q.setOnSeekBarChangeListener(new t5(r9, sharedPreferences4, (EditText) gu1Var2.a(ex0Var2), 0));
        new im0().a((EditText) gu1Var2.a(ex0VarArr[23]), new f4(this, i));
        double r = mz.r(this);
        q().setMax(r > 4000.0d ? 220 : r > 3900.0d ? 100 : r >= 3000.0d ? 60 : 45);
        if (!this.I && !this.K) {
            ((BlurViewLinearLayout) this.B.a(ex0VarArr[24])).setVisibility(8);
            SharedPreferences sharedPreferences5 = this.H;
            if (sharedPreferences5 == null) {
                xk1.C1("spf");
                throw null;
            }
            sharedPreferences5.edit().putBoolean("qc_booster", false).putBoolean("sleep_time", false).apply();
        }
        boolean a2 = rs.a();
        gu1 gu1Var3 = this.o;
        if (a2) {
            ((BlurViewLinearLayout) gu1Var3.a(ex0VarArr[11])).setVisibility(0);
        } else {
            ((Switch) gu1Var.a(ex0VarArr[14])).setEnabled(false);
            SharedPreferences sharedPreferences6 = this.H;
            if (sharedPreferences6 == null) {
                xk1.C1("spf");
                throw null;
            }
            sharedPreferences6.edit().putBoolean("bp", false).apply();
            ((BlurViewLinearLayout) gu1Var3.a(ex0VarArr[11])).setVisibility(8);
        }
        boolean z2 = this.J;
        gu1 gu1Var4 = this.w;
        int i5 = 6;
        if (z2) {
            ((BlurViewLinearLayout) gu1Var4.a(ex0VarArr[19])).setVisibility(0);
            ex0 ex0Var3 = ex0VarArr[17];
            gu1 gu1Var5 = this.u;
            ((Switch) gu1Var5.a(ex0Var3)).setOnClickListener(new q5(this, i5));
            ((Switch) gu1Var5.a(ex0VarArr[17])).setChecked(xk1.g(lx0.d("/sys/class/power_supply/usb/pd_allowed"), "1"));
            ((TextView) this.v.a(ex0VarArr[18])).setText(getString(xk1.g(lx0.d("/sys/class/power_supply/usb/pd_active"), "1") ? R.string.battery_pd_active_1 : R.string.battery_pd_active_0));
        } else {
            ((BlurViewLinearLayout) gu1Var4.a(ex0VarArr[19])).setVisibility(8);
        }
        boolean w = dl1.w("/sys/class/power_supply/battery/step_charging_enabled");
        gu1 gu1Var6 = this.C;
        int i6 = 7;
        if (!w) {
            f30 f30Var = f30.f142a;
            String M = f30.M("path-basic-info", "/sys/class/power_supply/battery/step_charging_enabled", 10000L);
            if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                ((BlurViewLinearLayout) gu1Var6.a(ex0VarArr[25])).setVisibility(8);
                ((Button) this.p.a(ex0VarArr[12])).setOnClickListener(new q5(this, i3));
                ((Button) this.q.a(ex0VarArr[13])).setOnClickListener(new q5(this, 9));
                TextView textView = (TextView) this.i.a(ex0VarArr[5]);
                sharedPreferences = this.H;
                if (sharedPreferences != null) {
                    xk1.C1("spf");
                    throw null;
                }
                textView.setText(r(sharedPreferences.getInt("time_get_up", 420)));
                ((TextView) this.i.a(ex0VarArr[5])).setOnClickListener(new q5(this, 1));
                TextView textView2 = (TextView) this.k.a(ex0VarArr[7]);
                SharedPreferences sharedPreferences7 = this.H;
                if (sharedPreferences7 == null) {
                    xk1.C1("spf");
                    throw null;
                }
                textView2.setText(r(sharedPreferences7.getInt("time_slepp", 1350)));
                ((TextView) this.k.a(ex0VarArr[7])).setOnClickListener(new q5(this, 2));
                Switch r1 = (Switch) this.j.a(ex0VarArr[6]);
                SharedPreferences sharedPreferences8 = this.H;
                if (sharedPreferences8 == null) {
                    xk1.C1("spf");
                    throw null;
                }
                r1.setChecked(sharedPreferences8.getBoolean("sleep_time", false));
                ((Switch) this.j.a(ex0VarArr[6])).setOnClickListener(new q5(this, 3));
                return;
            }
        }
        ((BlurViewLinearLayout) gu1Var6.a(ex0VarArr[25])).setVisibility(0);
        ((Switch) this.D.a(ex0VarArr[26])).setOnClickListener(new q5(this, i6));
        Switch r3 = (Switch) this.D.a(ex0VarArr[26]);
        lx0 lx0Var = lx0.f363a;
        r3.setChecked(xk1.g(lx0.d("/sys/class/power_supply/battery/step_charging_enabled"), "1"));
        ((Button) this.p.a(ex0VarArr[12])).setOnClickListener(new q5(this, i3));
        ((Button) this.q.a(ex0VarArr[13])).setOnClickListener(new q5(this, 9));
        TextView textView3 = (TextView) this.i.a(ex0VarArr[5]);
        sharedPreferences = this.H;
        if (sharedPreferences != null) {
        }
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
        Timer timer = this.F;
        if (timer != null) {
            xk1.x(timer);
            timer.cancel();
            this.F = null;
        }
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_charge_control));
        Switch p = p();
        SharedPreferences sharedPreferences = this.H;
        if (sharedPreferences == null) {
            xk1.C1("spf");
            throw null;
        }
        p.setChecked(sharedPreferences.getBoolean("qc_booster", false));
        ex0[] ex0VarArr = L;
        Switch r0 = (Switch) this.r.a(ex0VarArr[14]);
        SharedPreferences sharedPreferences2 = this.H;
        if (sharedPreferences2 == null) {
            xk1.C1("spf");
            throw null;
        }
        r0.setChecked(sharedPreferences2.getBoolean("bp", false));
        Switch r02 = (Switch) this.t.a(ex0VarArr[16]);
        SharedPreferences sharedPreferences3 = this.H;
        if (sharedPreferences3 == null) {
            xk1.C1("spf");
            throw null;
        }
        r02.setChecked(sharedPreferences3.getBoolean("cdp_disable", false));
        SharedPreferences sharedPreferences4 = this.H;
        if (sharedPreferences4 == null) {
            xk1.C1("spf");
            throw null;
        }
        int i = sharedPreferences4.getInt("bp_level", 90);
        ((SeekBar) this.s.a(ex0VarArr[15])).setProgress(i - 30);
        ex0 ex0Var = ex0VarArr[0];
        gu1 gu1Var = this.d;
        TextView textView = (TextView) gu1Var.a(ex0Var);
        String string = ((TextView) gu1Var.a(ex0VarArr[0])).getContext().getString(R.string.battery_bp_status);
        xk1.z(string, "battery_bp_level_desc.co…string.battery_bp_status)");
        dl1.v(new Object[]{Integer.valueOf(i), Integer.valueOf(i - 20)}, 2, string, "format(format, *args)", textView);
        SeekBar q = q();
        SharedPreferences sharedPreferences5 = this.H;
        if (sharedPreferences5 == null) {
            xk1.C1("spf");
            throw null;
        }
        q.setProgress(sharedPreferences5.getInt("charge_limit_ma", 3000) / 100);
        EditText editText = (EditText) this.A.a(ex0VarArr[23]);
        SharedPreferences sharedPreferences6 = this.H;
        if (sharedPreferences6 == null) {
            xk1.C1("spf");
            throw null;
        }
        editText.setText(sharedPreferences6.getInt("charge_limit_ma", 3000) + "mA");
        mz.r(this);
        ed1 ed1Var = new ed1();
        ed1Var.c = "";
        ed1 ed1Var2 = new ed1();
        ed1 ed1Var3 = new ed1();
        Timer timer = new Timer("ActivityChargeController");
        timer.schedule(new x5(this, ed1Var, ed1Var2, ed1Var3, 0), 0L, 3000L);
        this.F = timer;
        t();
    }

    public final Switch p() {
        return (Switch) this.x.a(L[20]);
    }

    public final SeekBar q() {
        return (SeekBar) this.y.a(L[21]);
    }

    public final String r(int i) {
        String string = getString(R.string.battery_night_mode_time);
        xk1.z(string, "getString(R.string.battery_night_mode_time)");
        return dl1.m(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2, string, "format(format, *args)");
    }

    public final void t() {
        this.G.getClass();
        int c = rs.c();
        int d = rs.d();
        gu1 gu1Var = this.h;
        ex0[] ex0VarArr = L;
        if (c > 0) {
            ((TextView) gu1Var.a(ex0VarArr[4])).setText(c + "%");
            ((TextView) gu1Var.a(ex0VarArr[4])).setOnClickListener(new q5(this, 10));
        } else {
            ((TextView) gu1Var.a(ex0VarArr[4])).setOnClickListener(new q5(this, 11));
        }
        gu1 gu1Var2 = this.g;
        if (d > 0) {
            ((TextView) gu1Var2.a(ex0VarArr[3])).setText(d + "mAh");
            ((TextView) gu1Var2.a(ex0VarArr[3])).setOnClickListener(new q5(this, 12));
        } else {
            ((TextView) gu1Var2.a(ex0VarArr[3])).setOnClickListener(new q5(this, 13));
        }
        gu1 gu1Var3 = this.f;
        if (c >= 1 || d >= 1) {
            ((BlurViewLinearLayout) gu1Var3.a(ex0VarArr[2])).setVisibility(0);
        } else {
            ((BlurViewLinearLayout) gu1Var3.a(ex0VarArr[2])).setVisibility(8);
        }
    }
}
