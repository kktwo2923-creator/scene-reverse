package com.omarea.vtools.activities;

import a.a11;
import a.a91;
import a.am1;
import a.c91;
import a.cv;
import a.ex0;
import a.fd1;
import a.fq;
import a.fv;
import a.gu1;
import a.j40;
import a.jt0;
import a.mz;
import a.nv1;
import a.p5;
import a.pe;
import a.q01;
import a.q30;
import a.re;
import a.rs;
import a.ue;
import a.va1;
import a.wk1;
import a.xk1;
import a.ym1;
import a.za0;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.model.PowerStatAVG;
import com.omarea.ui.power.PowerStatView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerStat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ActivityPowerStat extends p5 {
    public static final /* synthetic */ ex0[] D;
    public int A;
    public final rs B;
    public final mz C;
    public final gu1 d = xk1.o(this, R.id.avg_power);
    public final gu1 e = xk1.o(this, R.id.battery_capacity);
    public final gu1 f = xk1.o(this, R.id.battery_size);
    public final gu1 g = xk1.o(this, R.id.battery_stats);
    public final gu1 h = xk1.o(this, R.id.battery_status);
    public final gu1 i = xk1.o(this, R.id.battery_temperature);
    public final gu1 j = xk1.o(this, R.id.battery_voltage);
    public final gu1 k = xk1.o(this, R.id.charge_controller);
    public final gu1 l = xk1.o(this, R.id.electricity_adj_unit);
    public final gu1 m = xk1.o(this, R.id.more_charge);
    public final gu1 n = xk1.o(this, R.id.nav_scene_service_not_active);
    public final gu1 o = xk1.o(this, R.id.predict_time);
    public final gu1 p = xk1.o(this, R.id.screen_on_duration);
    public final gu1 q = xk1.o(this, R.id.standby_drain);
    public final gu1 r = xk1.o(this, R.id.sort_by_time);
    public final gu1 s = xk1.o(this, R.id.group_by_type);
    public final gu1 t = xk1.o(this, R.id.view_realtime_values);
    public final gu1 u = xk1.o(this, R.id.view_time);
    public final gu1 v = xk1.o(this, R.id.view_time_title);
    public final gu1 w = xk1.o(this, R.id.watt_mode);
    public final gu1 x = xk1.o(this, R.id.action_delete);
    public final gu1 y = xk1.o(this, R.id.action_history);
    public final fv z = fv.g();

    static {
        va1 va1Var = new va1(ActivityPowerStat.class, "avg_power", "getAvg_power()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        D = new ex0[]{va1Var, new va1(ActivityPowerStat.class, "battery_capacity", "getBattery_capacity()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "battery_size", "getBattery_size()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "battery_stats", "getBattery_stats()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityPowerStat.class, "battery_status", "getBattery_status()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "battery_temperature", "getBattery_temperature()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "battery_voltage", "getBattery_voltage()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "charge_controller", "getCharge_controller()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "electricity_adj_unit", "getElectricity_adj_unit()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "more_charge", "getMore_charge()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "nav_scene_service_not_active", "getNav_scene_service_not_active()Landroid/view/View;"), new va1(ActivityPowerStat.class, "predict_time", "getPredict_time()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "screen_on_duration", "getScreen_on_duration()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "standby_drain", "getStandby_drain()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "sort_by_time", "getSort_by_time()Landroid/widget/ImageView;"), new va1(ActivityPowerStat.class, "group_by_type", "getGroup_by_type()Landroid/widget/ImageView;"), new va1(ActivityPowerStat.class, "view_realtime_values", "getView_realtime_values()Landroid/widget/LinearLayout;"), new va1(ActivityPowerStat.class, "view_time", "getView_time()Lcom/omarea/ui/power/PowerStatView;"), new va1(ActivityPowerStat.class, "view_time_title", "getView_time_title()Landroid/widget/TextView;"), new va1(ActivityPowerStat.class, "watt_mode", "getWatt_mode()Landroid/widget/ImageView;"), new va1(ActivityPowerStat.class, "action_delete", "getAction_delete()Landroid/widget/ImageButton;"), new va1(ActivityPowerStat.class, "action_history", "getAction_history()Landroid/widget/ImageButton;")};
    }

    public ActivityPowerStat() {
        int i;
        switch (a91.i.f422a) {
            case 20:
                i = cv.h;
                break;
            default:
                i = a91.j;
                break;
        }
        this.A = i;
        this.B = new rs();
        this.C = new mz();
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_power_stat);
        setBackArrow();
        ex0[] ex0VarArr = D;
        int i = 8;
        ((TextView) this.l.a(ex0VarArr[8])).setOnClickListener(new pe(this, 0));
        int i2 = 9;
        ((TextView) this.m.a(ex0VarArr[9])).setOnClickListener(new pe(this, 1));
        j40 j40Var = za0.f763a;
        q30.K0(q30.b(a11.f10a), null, new re(this, null), 3);
        RecyclerView q = q();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.n1(1);
        linearLayoutManager.y = false;
        q.setLayoutManager(linearLayoutManager);
        ((TextView) this.v.a(ex0VarArr[18])).setOnClickListener(new pe(this, 2));
        r().setOnClickListener(new pe(this, 3));
        PowerStatView r = r();
        fq fqVar = Scene.e;
        r.setShowIcons(nv1.t("power_show_icons", true));
        ex0 ex0Var = ex0VarArr[14];
        gu1 gu1Var = this.r;
        ((ImageView) gu1Var.a(ex0Var)).setAlpha(nv1.t("pu_sort_with_sum", true) ? 1.0f : 0.3f);
        ex0 ex0Var2 = ex0VarArr[15];
        gu1 gu1Var2 = this.s;
        ((ImageView) gu1Var2.a(ex0Var2)).setAlpha(nv1.t("pu_group_mode", false) ? 1.0f : 0.3f);
        ((ImageView) gu1Var.a(ex0VarArr[14])).setOnClickListener(new pe(this, 4));
        ex0 ex0Var3 = ex0VarArr[19];
        gu1 gu1Var3 = this.w;
        ((ImageView) gu1Var3.a(ex0Var3)).setAlpha(nv1.t("pu_watt_mode", true) ? 0.3f : 1.0f);
        ((ImageView) gu1Var3.a(ex0VarArr[19])).setOnClickListener(new pe(this, 5));
        ((ImageView) gu1Var2.a(ex0VarArr[15])).setOnClickListener(new pe(this, 6));
        this.n.a(ex0VarArr[10]).setOnClickListener(new pe(this, 7));
        ((ImageButton) this.x.a(ex0VarArr[20])).setOnClickListener(new pe(this, i));
        ((ImageButton) this.y.a(ex0VarArr[21])).setOnClickListener(new pe(this, i2));
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_power_utilization));
        s();
    }

    public final TextView p() {
        return (TextView) this.e.a(D[1]);
    }

    public final RecyclerView q() {
        return (RecyclerView) this.g.a(D[3]);
    }

    public final PowerStatView r() {
        return (PowerStatView) this.u.a(D[17]);
    }

    public final void s() {
        final ArrayList arrayList;
        boolean z;
        int i;
        String string;
        ym1 ym1Var = jt0.c;
        final int i2 = jt0.f;
        final double d = jt0.f292a;
        final float e = this.B.e(i2);
        final double f = jt0.f();
        int i3 = this.A;
        fv fvVar = this.z;
        fvVar.n();
        try {
            Cursor rawQuery = ((SQLiteDatabase) fvVar.d).rawQuery("select * from (select avg(current) AS current, avg(current * voltage) AS power, avg(temperature) as avg, min(temperature) as min, max(temperature) as max, package, mode, count(current) from records where session = ? and status in (?, ?) and screen_on = 1  group by package, mode) r order by current", new String[]{"" + i3, "3", "4"});
            ArrayList arrayList2 = new ArrayList();
            while (rawQuery.moveToNext()) {
                PowerStatAVG powerStatAVG = new PowerStatAVG();
                powerStatAVG.current = rawQuery.getInt(0);
                powerStatAVG.power = rawQuery.getDouble(1);
                powerStatAVG.avgTemperature = rawQuery.getInt(2);
                powerStatAVG.minTemperature = rawQuery.getInt(3);
                powerStatAVG.maxTemperature = rawQuery.getInt(4);
                powerStatAVG.packageName = rawQuery.getString(5);
                powerStatAVG.mode = rawQuery.getString(6);
                powerStatAVG.count = rawQuery.getInt(7);
                arrayList2.add(powerStatAVG);
            }
            rawQuery.close();
            arrayList = arrayList2;
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        q30.K0(q30.b(za0.b), null, new ue(arrayList, new q01(this, true, 4), this, null), 3);
        int i4 = this.A;
        fvVar.n();
        Cursor rawQuery2 = ((SQLiteDatabase) fvVar.d).rawQuery("select count(current) AS count from records where session = ? and screen_on = 1 and status in (?, ?)", new String[]{wk1.d("", i4), "3", "4"});
        try {
            int i5 = rawQuery2.moveToNext() ? rawQuery2.getInt(0) : 0;
            rawQuery2.close();
            this.C.getClass();
            final String q = mz.q((i5 * ((int) 3)) / 60.0d);
            Cursor rawQuery3 = fvVar.getWritableDatabase().rawQuery("select avg(current * voltage) AS power from records where session = ? and status in (?, ?) and screen_on = 1", new String[]{wk1.d("", this.A), "3", "4"});
            try {
                int i6 = rawQuery3.moveToNext() ? rawQuery3.getInt(0) : 0;
                rawQuery3.close();
                final double abs = Math.abs(i6);
                int i7 = this.A;
                fvVar.n();
                rawQuery2 = ((SQLiteDatabase) fvVar.d).rawQuery("select time, capacity from records where session = ? order by time asc", new String[]{wk1.d("", i7)});
                long j = -1;
                long j2 = 0;
                int i8 = 0;
                int i9 = -1;
                while (rawQuery2.moveToNext()) {
                    try {
                        long j3 = rawQuery2.getLong(0);
                        int i10 = rawQuery2.getInt(1);
                        if (j >= 0) {
                            long j4 = j3 - j;
                            if (j4 > 10000) {
                                j2 += j4;
                                if (i9 > i10) {
                                    i8 += i9 - i10;
                                }
                            }
                        }
                        i9 = i10;
                        j = j3;
                    } finally {
                    }
                }
                rawQuery2.close();
                final long[] jArr = {j2, i8};
                r().setSessionId(this.A);
                Context context = getContext();
                xk1.A(context, "context");
                Object systemService = context.getSystemService("accessibility");
                xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    String id = it.next().getId();
                    xk1.z(id, "serviceInfo.id");
                    if (am1.e2(id, "AccessibilitySceneMode", false)) {
                        z = true;
                        break;
                    }
                }
                switch (a91.i.f422a) {
                    case 20:
                        i = cv.h;
                        break;
                    default:
                        i = a91.j;
                        break;
                }
                int i11 = this.A;
                boolean z2 = i == i11;
                if (z2) {
                    string = getString(R.string.menu_power_utilization);
                } else {
                    c91 k = fvVar.k(i11);
                    if (k != null) {
                        string = mz.i(k.beginTime);
                    } else {
                        string = getString(R.string.menu_power_utilization);
                        xk1.z(string, "getString(R.string.menu_power_utilization)");
                    }
                }
                final String str = string;
                xk1.z(str, "if (realtime) {\n        …er_utilization)\n        }");
                fq fqVar = Scene.e;
                final boolean z3 = z;
                final boolean z4 = z2;
                nv1.M(new Runnable() { // from class: a.oe
                    /* JADX WARN: Code restructure failed: missing block: B:6:0x0049, code lost:
                    
                        if (a.xk1.g(a.f30.u(), "basic") == false) goto L10;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:10:0x0062  */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x00a2  */
                    /* JADX WARN: Removed duplicated region for block: B:16:0x00b4  */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x00c7  */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x00f6  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x0121  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0186  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x021d  */
                    /* JADX WARN: Removed duplicated region for block: B:42:0x029a  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x02c9  */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x024b  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x01ef  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0160  */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x010a  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int i12;
                        zi ziVar;
                        long[] jArr2;
                        boolean t;
                        boolean t2;
                        boolean t3;
                        String str2;
                        double d2;
                        float f2;
                        boolean t4;
                        ex0[] ex0VarArr = ActivityPowerStat.D;
                        ActivityPowerStat activityPowerStat = ActivityPowerStat.this;
                        xk1.A(activityPowerStat, "this$0");
                        String str3 = str;
                        xk1.A(str3, "$title");
                        String str4 = q;
                        xk1.A(str4, "$totalDuration");
                        activityPowerStat.setTitle(str3);
                        ex0[] ex0VarArr2 = ActivityPowerStat.D;
                        View a2 = activityPowerStat.n.a(ex0VarArr2[10]);
                        if (!z3) {
                            fq fqVar2 = Scene.e;
                            if (nv1.E().getBoolean("daemon_auto", false)) {
                                f30 f30Var = f30.f142a;
                            }
                            i12 = 0;
                            a2.setVisibility(i12);
                            ex0 ex0Var = ex0VarArr2[16];
                            gu1 gu1Var = activityPowerStat.t;
                            ((LinearLayout) gu1Var.a(ex0Var)).setVisibility(z4 ? 0 : 8);
                            activityPowerStat.p().setVisibility(((LinearLayout) gu1Var.a(ex0VarArr2[16])).getVisibility());
                            RecyclerView q2 = activityPowerStat.q();
                            Context context2 = activityPowerStat.getContext();
                            ArrayList arrayList3 = arrayList;
                            xk1.z(arrayList3, "data");
                            jArr2 = jArr;
                            ziVar = new zi(context2, arrayList3, jArr2[0], (int) jArr2[1]);
                            fq fqVar3 = Scene.e;
                            t = nv1.t("pu_sort_with_sum", true);
                            if (ziVar.j != t) {
                                ziVar.j = t;
                                ziVar.s();
                                ziVar.f();
                            }
                            t2 = nv1.t("pu_watt_mode", true);
                            if (ziVar.k != t2) {
                                ziVar.k = t2;
                                ziVar.s();
                                ziVar.f();
                            }
                            t3 = nv1.t("pu_group_mode", false);
                            if (ziVar.l != t3) {
                                ziVar.l = t3;
                                ziVar.s();
                                ziVar.f();
                            }
                            q2.setAdapter(ziVar);
                            ((TextView) activityPowerStat.p.a(ex0VarArr2[12])).setText(str4);
                            TextView textView = (TextView) activityPowerStat.q.a(ex0VarArr2[13]);
                            if (jArr2[0] <= 0) {
                                str2 = jArr2[1] + "%+";
                            } else {
                                str2 = "--%";
                            }
                            textView.setText(str2);
                            d2 = abs;
                            gu1 gu1Var2 = activityPowerStat.o;
                            gu1 gu1Var3 = activityPowerStat.d;
                            if (d2 <= 0.0d) {
                                dl1.v(new Object[]{Double.valueOf(d2 / 1000)}, 1, "%.2fW", "format(format, *args)", (TextView) gu1Var3.a(ex0VarArr2[0]));
                                TextView textView2 = (TextView) gu1Var2.a(ex0VarArr2[11]);
                                ym1 ym1Var2 = jt0.c;
                                double d3 = (jt0.d() / d2) * 60 * 0.9d;
                                activityPowerStat.C.getClass();
                                textView2.setText(mz.q(d3));
                            } else {
                                ((TextView) gu1Var3.a(ex0VarArr2[0])).setText("--W");
                                ((TextView) gu1Var2.a(ex0VarArr2[11])).setText("--");
                            }
                            f2 = e;
                            if (f2 <= -1.0f) {
                                String str5 = f2 + "%";
                                SpannableString spannableString = new SpannableString(str5);
                                if (am1.d2(str5, ".")) {
                                    spannableString.setSpan(new AbsoluteSizeSpan((int) (activityPowerStat.p().getTextSize() * 0.45d), false), am1.j2(str5, ".", 0, false, 6), am1.n2(str5, "%", 6), 33);
                                    spannableString.setSpan(new AbsoluteSizeSpan((int) (activityPowerStat.p().getTextSize() * 0.65d), false), am1.j2(str5, "%", 0, false, 6), str5.length(), 33);
                                }
                                activityPowerStat.p().setText(spannableString);
                            } else {
                                activityPowerStat.p().setText(i2 + "%");
                            }
                            TextView textView3 = (TextView) activityPowerStat.h.a(ex0VarArr2[4]);
                            ym1 ym1Var3 = jt0.c;
                            int i13 = jt0.i;
                            textView3.setText(i13 == 1 ? i13 != 2 ? i13 != 3 ? i13 != 4 ? i13 != 5 ? activityPowerStat.getString(R.string.battery_status_unknown) : activityPowerStat.getString(R.string.battery_status_full) : activityPowerStat.getString(R.string.battery_status_not_charging) : activityPowerStat.getString(R.string.battery_status_discharging) : activityPowerStat.getString(R.string.battery_status_charging) : activityPowerStat.getString(R.string.battery_status_unknown));
                            ((TextView) activityPowerStat.j.a(ex0VarArr2[6])).setText(f + "v");
                            ((TextView) activityPowerStat.i.a(ex0VarArr2[5])).setText(d + "℃");
                            t4 = nv1.t("pu_watt_mode", true);
                            gu1 gu1Var4 = activityPowerStat.f;
                            if (t4) {
                                ((TextView) gu1Var4.a(ex0VarArr2[2])).setText(dl1.d(jt0.c(), "mAh   "));
                                return;
                            }
                            TextView textView4 = (TextView) gu1Var4.a(ex0VarArr2[2]);
                            String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(jt0.d() / 1000)}, 1));
                            xk1.z(format, "format(format, *args)");
                            textView4.setText(format.concat("Wh"));
                            return;
                        }
                        i12 = 8;
                        a2.setVisibility(i12);
                        ex0 ex0Var2 = ex0VarArr2[16];
                        gu1 gu1Var5 = activityPowerStat.t;
                        ((LinearLayout) gu1Var5.a(ex0Var2)).setVisibility(z4 ? 0 : 8);
                        activityPowerStat.p().setVisibility(((LinearLayout) gu1Var5.a(ex0VarArr2[16])).getVisibility());
                        RecyclerView q22 = activityPowerStat.q();
                        Context context22 = activityPowerStat.getContext();
                        ArrayList arrayList32 = arrayList;
                        xk1.z(arrayList32, "data");
                        jArr2 = jArr;
                        ziVar = new zi(context22, arrayList32, jArr2[0], (int) jArr2[1]);
                        fq fqVar32 = Scene.e;
                        t = nv1.t("pu_sort_with_sum", true);
                        if (ziVar.j != t) {
                        }
                        t2 = nv1.t("pu_watt_mode", true);
                        if (ziVar.k != t2) {
                        }
                        t3 = nv1.t("pu_group_mode", false);
                        if (ziVar.l != t3) {
                        }
                        q22.setAdapter(ziVar);
                        ((TextView) activityPowerStat.p.a(ex0VarArr2[12])).setText(str4);
                        TextView textView5 = (TextView) activityPowerStat.q.a(ex0VarArr2[13]);
                        if (jArr2[0] <= 0) {
                        }
                        textView5.setText(str2);
                        d2 = abs;
                        gu1 gu1Var22 = activityPowerStat.o;
                        gu1 gu1Var32 = activityPowerStat.d;
                        if (d2 <= 0.0d) {
                        }
                        f2 = e;
                        if (f2 <= -1.0f) {
                        }
                        TextView textView32 = (TextView) activityPowerStat.h.a(ex0VarArr2[4]);
                        ym1 ym1Var32 = jt0.c;
                        int i132 = jt0.i;
                        textView32.setText(i132 == 1 ? i132 != 2 ? i132 != 3 ? i132 != 4 ? i132 != 5 ? activityPowerStat.getString(R.string.battery_status_unknown) : activityPowerStat.getString(R.string.battery_status_full) : activityPowerStat.getString(R.string.battery_status_not_charging) : activityPowerStat.getString(R.string.battery_status_discharging) : activityPowerStat.getString(R.string.battery_status_charging) : activityPowerStat.getString(R.string.battery_status_unknown));
                        ((TextView) activityPowerStat.j.a(ex0VarArr2[6])).setText(f + "v");
                        ((TextView) activityPowerStat.i.a(ex0VarArr2[5])).setText(d + "℃");
                        t4 = nv1.t("pu_watt_mode", true);
                        gu1 gu1Var42 = activityPowerStat.f;
                        if (t4) {
                        }
                    }
                });
            } finally {
            }
        } finally {
            if (rawQuery2 == null) {
                throw th;
            }
            try {
                rawQuery2.close();
                throw th;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }
}
