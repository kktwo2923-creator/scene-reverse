package com.omarea.vtools.activities;

import a.a91;
import a.am1;
import a.c6;
import a.cv;
import a.d6;
import a.ev;
import a.ex0;
import a.fd1;
import a.fq;
import a.fv;
import a.gu1;
import a.jt0;
import a.ms;
import a.mz;
import a.nv1;
import a.p5;
import a.q1;
import a.q30;
import a.rs;
import a.va1;
import a.ww;
import a.xk1;
import a.ym1;
import a.z5;
import a.za0;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.charge.ChargeCurveView;
import com.omarea.vtools.R;
import java.util.Timer;

/* loaded from: classes.dex */
public final class ActivityChargeStat extends p5 {
    public static final /* synthetic */ ex0[] C;
    public final mz A;
    public Timer B;
    public final gu1 d = xk1.o(this, R.id.charge_controller);
    public final gu1 e = xk1.o(this, R.id.charge_sum);
    public final gu1 f = xk1.o(this, R.id.electricity_adj_unit);
    public final gu1 g = xk1.o(this, R.id.more_battery_stats);
    public final gu1 h = xk1.o(this, R.id.power_mode);
    public final gu1 i = xk1.o(this, R.id.power_mode_title);
    public final gu1 j = xk1.o(this, R.id.charge_power_legend);
    public final gu1 k = xk1.o(this, R.id.charge_voltage_legend);
    public final gu1 l = xk1.o(this, R.id.charge_capacity_legend);
    public final gu1 m = xk1.o(this, R.id.charge_temp_legend);
    public final gu1 n = xk1.o(this, R.id.charge_power_legend2);
    public final gu1 o = xk1.o(this, R.id.charge_voltage_legend2);
    public final gu1 p = xk1.o(this, R.id.charge_capacity_legend2);
    public final gu1 q = xk1.o(this, R.id.charge_temp_legend2);
    public final gu1 r = xk1.o(this, R.id.view_realtime_values);
    public final gu1 s = xk1.o(this, R.id.view_speed);
    public final gu1 t = xk1.o(this, R.id.view_temperature);
    public final gu1 u = xk1.o(this, R.id.action_delete);
    public final gu1 v = xk1.o(this, R.id.action_history);
    public final fv w = fv.f();
    public boolean x = true;
    public int y;
    public final rs z;

    static {
        va1 va1Var = new va1(ActivityChargeStat.class, "charge_controller", "getCharge_controller()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        C = new ex0[]{va1Var, new va1(ActivityChargeStat.class, "charge_sum", "getCharge_sum()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "electricity_adj_unit", "getElectricity_adj_unit()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "more_battery_stats", "getMore_battery_stats()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "power_mode", "getPower_mode()Landroid/widget/ImageView;"), new va1(ActivityChargeStat.class, "power_mode_title", "getPower_mode_title()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_power_legend", "getCharge_power_legend()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_voltage_legend", "getCharge_voltage_legend()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_capacity_legend", "getCharge_capacity_legend()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_temp_legend", "getCharge_temp_legend()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_power_legend2", "getCharge_power_legend2()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_voltage_legend2", "getCharge_voltage_legend2()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_capacity_legend2", "getCharge_capacity_legend2()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "charge_temp_legend2", "getCharge_temp_legend2()Landroid/widget/TextView;"), new va1(ActivityChargeStat.class, "view_realtime_values", "getView_realtime_values()Lcom/omarea/ui/BatteryRealtimeStatus;"), new va1(ActivityChargeStat.class, "view_speed", "getView_speed()Lcom/omarea/ui/charge/ChargeCurveView;"), new va1(ActivityChargeStat.class, "view_temperature", "getView_temperature()Lcom/omarea/ui/charge/ChargeCurveView;"), new va1(ActivityChargeStat.class, "action_delete", "getAction_delete()Landroid/widget/ImageButton;"), new va1(ActivityChargeStat.class, "action_history", "getAction_history()Landroid/widget/ImageButton;")};
    }

    public ActivityChargeStat() {
        int i;
        switch (cv.g.f422a) {
            case 20:
                i = cv.h;
                break;
            default:
                i = a91.j;
                break;
        }
        this.y = i;
        this.z = new rs();
        this.A = new mz();
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_charge_stat);
        setBackArrow();
        ex0[] ex0VarArr = C;
        ((TextView) this.f.a(ex0VarArr[2])).setOnClickListener(new z5(this, 0));
        ((TextView) this.g.a(ex0VarArr[3])).setOnClickListener(new z5(this, 4));
        q30.K0(q30.b(za0.b), null, new c6(this, null), 3);
        ex0 ex0Var = ex0VarArr[4];
        gu1 gu1Var = this.h;
        ((ImageView) gu1Var.a(ex0Var)).setAlpha(0.3f);
        ((ImageView) gu1Var.a(ex0VarArr[4])).setOnClickListener(new z5(this, 5));
        ex0 ex0Var2 = ex0VarArr[7];
        gu1 gu1Var2 = this.k;
        ((TextView) gu1Var2.a(ex0Var2)).setAlpha(0.3f);
        ex0 ex0Var3 = ex0VarArr[8];
        gu1 gu1Var3 = this.l;
        ((TextView) gu1Var3.a(ex0Var3)).setAlpha(1.0f);
        ex0 ex0Var4 = ex0VarArr[9];
        gu1 gu1Var4 = this.m;
        ((TextView) gu1Var4.a(ex0Var4)).setAlpha(0.3f);
        ChargeCurveView p = p();
        p.v = true;
        p.w = false;
        p.x = true;
        p.y = false;
        ((TextView) this.j.a(ex0VarArr[6])).setOnClickListener(new z5(this, 6));
        ((TextView) gu1Var2.a(ex0VarArr[7])).setOnClickListener(new z5(this, 7));
        ((TextView) gu1Var3.a(ex0VarArr[8])).setOnClickListener(new z5(this, 8));
        ((TextView) gu1Var4.a(ex0VarArr[9])).setOnClickListener(new z5(this, 9));
        ChargeCurveView q = q();
        q.v = false;
        q.w = false;
        q.x = false;
        q.y = true;
        q().z = true;
        ex0 ex0Var5 = ex0VarArr[10];
        gu1 gu1Var5 = this.n;
        ((TextView) gu1Var5.a(ex0Var5)).setAlpha(0.3f);
        ex0 ex0Var6 = ex0VarArr[11];
        gu1 gu1Var6 = this.o;
        ((TextView) gu1Var6.a(ex0Var6)).setAlpha(0.3f);
        ex0 ex0Var7 = ex0VarArr[12];
        gu1 gu1Var7 = this.p;
        ((TextView) gu1Var7.a(ex0Var7)).setAlpha(0.3f);
        ((TextView) gu1Var5.a(ex0VarArr[10])).setOnClickListener(new z5(this, 10));
        ((TextView) gu1Var6.a(ex0VarArr[11])).setOnClickListener(new z5(this, 11));
        ((TextView) gu1Var7.a(ex0VarArr[12])).setOnClickListener(new z5(this, 12));
        ((TextView) this.q.a(ex0VarArr[13])).setOnClickListener(new z5(this, 1));
        ((ImageButton) this.u.a(ex0VarArr[17])).setOnClickListener(new z5(this, 2));
        ((ImageButton) this.v.a(ex0VarArr[18])).setOnClickListener(new z5(this, 3));
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        Timer timer = this.B;
        if (timer != null) {
            timer.cancel();
        }
        this.B = null;
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_charge));
        Timer timer = new Timer("ActivityChargeTimer");
        timer.schedule(new ms(2, this), 40L, 2000L);
        this.B = timer;
    }

    public final ChargeCurveView p() {
        return (ChargeCurveView) this.s.a(C[15]);
    }

    public final ChargeCurveView q() {
        return (ChargeCurveView) this.t.a(C[16]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2, types: [long] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v9, types: [double] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        int i;
        String string;
        boolean z;
        String str;
        long j;
        String str2;
        String i2;
        String str3;
        String[] strArr;
        long j2;
        long j3;
        double d;
        double d2;
        switch (cv.g.f422a) {
            case 20:
                i = cv.h;
                break;
            default:
                i = a91.j;
                break;
        }
        int i3 = this.y;
        int i4 = 1;
        boolean z2 = i == i3;
        mz mzVar = this.A;
        fv fvVar = this.w;
        if (z2) {
            string = getString(R.string.menu_charge);
        } else {
            ev j4 = fvVar.j(i3);
            if (j4 != null) {
                long j5 = j4.beginTime;
                mzVar.getClass();
                string = mz.i(j5);
            } else {
                string = getString(R.string.menu_charge);
                xk1.z(string, "getString(R.string.menu_charge)");
            }
        }
        String str4 = string;
        xk1.z(str4, "if (realtime) {\n        …ng.menu_charge)\n        }");
        if (z2) {
            q30.K0(q30.b(za0.b), null, new d6(this, null), 3);
        }
        ym1 ym1Var = jt0.c;
        double d3 = jt0.f() > 5.0d ? 7.74d : 3.87d;
        ev j6 = fvVar.j(this.y);
        long j7 = 0;
        if (j6.beginTime == 0) {
            z = z2;
            str = str4;
            str3 = "";
        } else {
            int i5 = this.y;
            fvVar.n();
            try {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) fvVar.d;
                try {
                    strArr = new String[1];
                } catch (Exception unused) {
                    z = z2;
                    str = str4;
                }
                try {
                    strArr[0] = "" + i5;
                    Cursor rawQuery = sQLiteDatabase.rawQuery("select current, time from records where session = ?", strArr);
                    if (rawQuery.moveToNext()) {
                        str = str4;
                        long j8 = 0;
                        ?? r14 = 0;
                        long j9 = 0;
                        while (true) {
                            try {
                                long j10 = rawQuery.getLong(0);
                                long j11 = rawQuery.getLong(i4);
                                if (j8 != 0) {
                                    double d4 = (j11 - j8) / 1000.0d;
                                    if (d4 > 3.0d) {
                                        z = z2;
                                        d = (double) r14;
                                        try {
                                            d2 = (j10 + j9) / 2;
                                        } catch (Exception unused2) {
                                            j7 = r14;
                                            if (((int) j7) >= 0) {
                                            }
                                            String str5 = (((int) j7) >= 0 ? "+" : "") + ((r3 / 100) / 10.0f) + "Wh";
                                            int i6 = j6.capacityRatio;
                                            if (i6 < 0) {
                                            }
                                            String str6 = (i6 < 0 ? "" : "+") + i6 + "%";
                                            long j12 = j6.beginTime;
                                            mzVar.getClass();
                                            String i7 = mz.i(j12);
                                            str2 = ww.w2(am1.w2(i7, new String[]{" "}, 0, 6)) + " ";
                                            i2 = mz.i(j6.endTime);
                                            if (am1.d2(i2, str2)) {
                                            }
                                            str3 = i7 + " ~ " + i2 + "\u3000\u3000" + mz.q((j6.endTime - j6.beginTime) / 60000.0d) + "\u3000\u3000" + str6 + "\u3000" + str5;
                                            fq fqVar = Scene.e;
                                            nv1.M(new q1(this, str, z, str3, 2));
                                        }
                                    } else {
                                        z = z2;
                                        d = (double) r14;
                                        d2 = j10;
                                    }
                                    r14 = (d2 * d4) + d;
                                    j3 = (long) r14;
                                } else {
                                    z = z2;
                                    j3 = (3 * j10) + r14;
                                }
                                long j13 = j3;
                                if (rawQuery.moveToNext()) {
                                    j9 = j10;
                                    j8 = j11;
                                    z2 = z;
                                    i4 = 1;
                                    r14 = j13;
                                } else {
                                    j2 = j13;
                                }
                            } catch (Exception unused3) {
                                z = z2;
                            }
                        }
                    } else {
                        z = z2;
                        str = str4;
                        j2 = 0;
                    }
                    j7 = (long) ((j2 * d3) / 3600.0d);
                    try {
                        rawQuery.close();
                    } catch (Exception unused4) {
                    }
                } catch (Exception unused5) {
                    z = z2;
                    str = str4;
                    j = 0;
                    j7 = j;
                    if (((int) j7) >= 0) {
                    }
                    String str52 = (((int) j7) >= 0 ? "+" : "") + ((r3 / 100) / 10.0f) + "Wh";
                    int i62 = j6.capacityRatio;
                    if (i62 < 0) {
                    }
                    String str62 = (i62 < 0 ? "" : "+") + i62 + "%";
                    long j122 = j6.beginTime;
                    mzVar.getClass();
                    String i72 = mz.i(j122);
                    str2 = ww.w2(am1.w2(i72, new String[]{" "}, 0, 6)) + " ";
                    i2 = mz.i(j6.endTime);
                    if (am1.d2(i2, str2)) {
                    }
                    str3 = i72 + " ~ " + i2 + "\u3000\u3000" + mz.q((j6.endTime - j6.beginTime) / 60000.0d) + "\u3000\u3000" + str62 + "\u3000" + str52;
                    fq fqVar2 = Scene.e;
                    nv1.M(new q1(this, str, z, str3, 2));
                }
            } catch (Exception unused6) {
                z = z2;
                str = str4;
                j = 0;
            }
            String str522 = (((int) j7) >= 0 ? "+" : "") + ((r3 / 100) / 10.0f) + "Wh";
            int i622 = j6.capacityRatio;
            String str622 = (i622 < 0 ? "" : "+") + i622 + "%";
            long j1222 = j6.beginTime;
            mzVar.getClass();
            String i722 = mz.i(j1222);
            str2 = ww.w2(am1.w2(i722, new String[]{" "}, 0, 6)) + " ";
            i2 = mz.i(j6.endTime);
            if (am1.d2(i2, str2)) {
                i2 = am1.t2(i2, str2, "");
                i722 = am1.t2(i722, str2, str2.concat(" "));
            }
            str3 = i722 + " ~ " + i2 + "\u3000\u3000" + mz.q((j6.endTime - j6.beginTime) / 60000.0d) + "\u3000\u3000" + str622 + "\u3000" + str522;
        }
        fq fqVar22 = Scene.e;
        nv1.M(new q1(this, str, z, str3, 2));
    }
}
