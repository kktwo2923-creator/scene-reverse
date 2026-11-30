package com.omarea.ui;

import a.a11;
import a.c00;
import a.cb1;
import a.ex0;
import a.f;
import a.f30;
import a.fd1;
import a.gu1;
import a.is;
import a.j40;
import a.js;
import a.jt0;
import a.ks;
import a.kz;
import a.m00;
import a.mz;
import a.q30;
import a.rs;
import a.sd0;
import a.sl1;
import a.sq;
import a.ur1;
import a.va1;
import a.xk1;
import a.ym1;
import a.za0;
import a.zc1;
import a.zj;
import a.zx0;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class BatteryRealtimeStatus extends LinearLayout {
    public static final /* synthetic */ ex0[] p;
    public final gu1 c;
    public final gu1 d;
    public final gu1 e;
    public final gu1 f;
    public final gu1 g;
    public final gu1 h;
    public final gu1 i;
    public final gu1 j;
    public final gu1 k;
    public final gu1 l;
    public final gu1 m;
    public final gu1 n;
    public final rs o;

    static {
        va1 va1Var = new va1(BatteryRealtimeStatus.class, "view_realtime_values", "getView_realtime_values()Lcom/omarea/ui/BatteryRealtimeStatus;");
        fd1.f150a.getClass();
        p = new ex0[]{va1Var, new va1(BatteryRealtimeStatus.class, "battery_capacity_wrap", "getBattery_capacity_wrap()Landroid/widget/FrameLayout;"), new va1(BatteryRealtimeStatus.class, "battery_capacity_chart", "getBattery_capacity_chart()Lcom/omarea/ui/BatteryView;"), new va1(BatteryRealtimeStatus.class, "battrystatus_level", "getBattrystatus_level()Landroid/widget/TextView;"), new va1(BatteryRealtimeStatus.class, "charge_state", "getCharge_state()Landroid/widget/TextView;"), new va1(BatteryRealtimeStatus.class, "charge_display_light", "getCharge_display_light()Landroid/widget/ImageView;"), new va1(BatteryRealtimeStatus.class, "battery_power", "getBattery_power()Landroid/widget/TextView;"), new va1(BatteryRealtimeStatus.class, "battery_charge_power", "getBattery_charge_power()Landroid/widget/TextView;"), new va1(BatteryRealtimeStatus.class, "battery_temperature", "getBattery_temperature()Landroid/widget/TextView;"), new va1(BatteryRealtimeStatus.class, "battery_status", "getBattery_status()Landroid/widget/TextView;"), new va1(BatteryRealtimeStatus.class, "battery_cycle", "getBattery_cycle()Landroid/widget/TextView;"), new va1(BatteryRealtimeStatus.class, "battery_size", "getBattery_size()Landroid/widget/TextView;")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryRealtimeStatus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        this.c = xk1.p(this, R.id.view_realtime_values);
        this.d = xk1.p(this, R.id.battery_capacity_wrap);
        this.e = xk1.p(this, R.id.battery_capacity_chart);
        this.f = xk1.p(this, R.id.battrystatus_level);
        this.g = xk1.p(this, R.id.charge_state);
        this.h = xk1.p(this, R.id.charge_display_light);
        this.i = xk1.p(this, R.id.battery_power);
        this.j = xk1.p(this, R.id.battery_charge_power);
        this.k = xk1.p(this, R.id.battery_temperature);
        this.l = xk1.p(this, R.id.battery_status);
        this.m = xk1.p(this, R.id.battery_cycle);
        this.n = xk1.p(this, R.id.battery_size);
        this.o = new rs();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.b);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…trs, R.styleable.NavItem)");
        LayoutInflater.from(context).inflate(R.layout.layout_battery_status, (ViewGroup) this, true);
        obtainStyledAttributes.recycle();
        c00 c00Var = za0.b;
        is isVar = new is(this, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        c00Var = i != 0 ? c00Var2 : c00Var;
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, isVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, isVar);
        f30 f30Var = f30.f142a;
        boolean Z1 = sq.Z1(new String[]{"root", "adb"}, f30.u());
        zc1 zc1Var = new zc1();
        js jsVar = new js(zc1Var, this, Z1);
        if (Z1) {
            String l = f30.l(2000L, "settings get global stay_on_while_plugged_in");
            jsVar.i(Boolean.valueOf((l.length() == 0 || xk1.g(l, "0")) ? false : true));
        }
        getCharge_display_light().setOnClickListener(new zj(jsVar, 7, zc1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BatteryView getBattery_capacity_chart() {
        return (BatteryView) this.e.a(p[2]);
    }

    private final FrameLayout getBattery_capacity_wrap() {
        return (FrameLayout) this.d.a(p[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBattery_charge_power() {
        return (TextView) this.j.a(p[7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBattery_cycle() {
        return (TextView) this.m.a(p[10]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBattery_power() {
        return (TextView) this.i.a(p[6]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBattery_size() {
        return (TextView) this.n.a(p[11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBattery_status() {
        return (TextView) this.l.a(p[9]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBattery_temperature() {
        return (TextView) this.k.a(p[8]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getBattrystatus_level() {
        return (TextView) this.f.a(p[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getCharge_display_light() {
        return (ImageView) this.h.a(p[5]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getCharge_state() {
        return (TextView) this.g.a(p[4]);
    }

    private final BatteryRealtimeStatus getView_realtime_values() {
        return (BatteryRealtimeStatus) this.c.a(p[0]);
    }

    public final int getColorAccent() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.colorAccent, typedValue, true);
        return typedValue.data;
    }

    public final Object k(kz kzVar) {
        ym1 ym1Var = jt0.c;
        int i = jt0.f;
        double d = jt0.f292a;
        float e = this.o.e(i);
        double f = jt0.f();
        zc1 zc1Var = new zc1();
        j40 j40Var = za0.f763a;
        Object L1 = q30.L1(a11.f10a, new ks(this, zc1Var, e, i, d, f, null), kzVar);
        return L1 == m00.c ? L1 : ur1.f627a;
    }
}
