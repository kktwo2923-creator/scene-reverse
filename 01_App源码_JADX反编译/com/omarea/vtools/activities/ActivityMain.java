package com.omarea.vtools.activities;

import a.cn1;
import a.do0;
import a.ex0;
import a.ez;
import a.f30;
import a.fc0;
import a.fd1;
import a.fq;
import a.ga1;
import a.gu1;
import a.gz;
import a.in1;
import a.ls1;
import a.nv1;
import a.oo0;
import a.p5;
import a.pp0;
import a.q30;
import a.so1;
import a.to0;
import a.va1;
import a.vb;
import a.wb;
import a.wf1;
import a.xb;
import a.xk1;
import a.yb;
import a.za0;
import a.zq0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMain;
import com.omarea.vtools.activities.ActivityOtherSettings;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityMain extends p5 {
    public static final /* synthetic */ ex0[] i;
    public final gu1 d = xk1.o(this, R.id.action_graph);
    public final gu1 e = xk1.o(this, R.id.action_power);
    public final gu1 f = xk1.o(this, R.id.action_settings);
    public final gu1 g = xk1.o(this, R.id.tab_content);
    public final gu1 h = xk1.o(this, R.id.tab_list);

    static {
        va1 va1Var = new va1(ActivityMain.class, "action_graph", "getAction_graph()Landroid/widget/ImageButton;");
        fd1.f150a.getClass();
        i = new ex0[]{va1Var, new va1(ActivityMain.class, "action_power", "getAction_power()Landroid/widget/ImageButton;"), new va1(ActivityMain.class, "action_settings", "getAction_settings()Landroid/widget/ImageButton;"), new va1(ActivityMain.class, "tab_content", "getTab_content()Landroidx/viewpager/widget/ViewPager;"), new va1(ActivityMain.class, "tab_list", "getTab_list()Lcom/google/android/material/tabs/TabLayout;")};
    }

    @Override // a.p5, a.pm, a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        autoLayout(configuration);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityStartSplash.q.getClass();
        if (ActivityStartSplash.s) {
            f30 f30Var = f30.f142a;
            if (!xk1.g(f30.u(), "adb") || f30.r()) {
                setContentView(R.layout.activity_main);
                setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
                ex0[] ex0VarArr = i;
                TabLayout tabLayout = (TabLayout) this.h.a(ex0VarArr[4]);
                ViewPager viewPager = (ViewPager) this.g.a(ex0VarArr[3]);
                oo0 supportFragmentManager = getSupportFragmentManager();
                xk1.z(supportFragmentManager, "supportFragmentManager");
                cn1 cn1Var = new cn1(tabLayout, viewPager, this, supportFragmentManager, R.layout.list_item_tab2);
                String string = getString(R.string.app_nav);
                xk1.z(string, "getString(R.string.app_nav)");
                Context context = getContext();
                Object obj = gz.f201a;
                Drawable b = ez.b(context, R.drawable.app_menu);
                xk1.x(b);
                fc0 fc0Var = to0.Z;
                so1 themeMode = getThemeMode();
                fc0Var.getClass();
                xk1.A(themeMode, "themeMode");
                cn1Var.a(string, b, new to0());
                String string2 = getString(R.string.app_home);
                xk1.z(string2, "getString(R.string.app_home)");
                Drawable b2 = ez.b(getContext(), R.drawable.app_home);
                xk1.x(b2);
                cn1Var.a(string2, b2, new do0());
                if (xk1.g(f30.u(), "root")) {
                    String string3 = getString(R.string.app_tuner);
                    xk1.z(string3, "getString(R.string.app_tuner)");
                    Drawable b3 = ez.b(getContext(), R.drawable.app_settings);
                    xk1.x(b3);
                    cn1Var.a(string3, b3, new pp0());
                    if (new ls1(this).a()) {
                        String string4 = getString(R.string.app_user);
                        xk1.z(string4, "getString(R.string.app_user)");
                        Drawable b4 = ez.b(getContext(), R.drawable.app_user);
                        xk1.x(b4);
                        cn1Var.a(string4, b4, new zq0());
                    }
                }
                final int i2 = 0;
                final int i3 = 1;
                if (xk1.g(f30.u(), "basic")) {
                    ((ImageButton) this.d.a(ex0VarArr[0])).setVisibility(8);
                    ((ImageButton) this.e.a(ex0VarArr[1])).setVisibility(8);
                }
                ((ViewPager) this.g.a(ex0VarArr[3])).setOffscreenPageLimit(4);
                ((ViewPager) this.g.a(ex0VarArr[3])).setAdapter(cn1Var.g);
                in1 f = ((TabLayout) this.h.a(ex0VarArr[4])).f(1);
                if (f != null) {
                    TabLayout tabLayout2 = f.f;
                    if (tabLayout2 == null) {
                        throw new IllegalArgumentException("Tab not attached to a TabLayout");
                    }
                    tabLayout2.h(f, true);
                }
                try {
                    q30.K0(q30.b(za0.b), null, new wb(this, null), 3);
                } catch (Exception unused) {
                }
                ex0[] ex0VarArr2 = i;
                ((ImageButton) this.d.a(ex0VarArr2[0])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ub
                    public final /* synthetic */ ActivityMain d;

                    {
                        this.d = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i2;
                        final int i5 = 0;
                        final int i6 = 1;
                        ActivityMain activityMain = this.d;
                        switch (i4) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr3 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                f30 f30Var2 = f30.f142a;
                                if (!sq.Z1(new String[]{"adb", "root"}, f30.u())) {
                                    Toast.makeText(activityMain, activityMain.getString(R.string.only_adb_or_root_mode), 0).show();
                                    break;
                                } else if (!Settings.canDrawOverlays(activityMain)) {
                                    Intent intent = new Intent();
                                    intent.addFlags(268435456);
                                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    intent.setData(Uri.fromParts("package", activityMain.getPackageName(), null));
                                    Toast.makeText(activityMain.getApplicationContext(), activityMain.getString(R.string.permission_float), 1).show();
                                    break;
                                } else {
                                    new u90(activityMain, 0).a();
                                    break;
                                }
                            case 1:
                                ex0[] ex0VarArr4 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                final u90 u90Var = new u90(activityMain, 1);
                                View inflate = u90Var.b.getLayoutInflater().inflate(R.layout.dialog_power_operation, (ViewGroup) null);
                                int i7 = w80.f674a;
                                Activity activity = u90Var.b;
                                xk1.z(inflate, "view");
                                final u80 m = nv1.m(activity, inflate, true);
                                inflate.findViewById(R.id.power_shutdown).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i8 = i5;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i8) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                inflate.findViewById(R.id.power_reboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i8 = i6;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i8) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i8 = 2;
                                inflate.findViewById(R.id.power_hot_reboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i8;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i9 = 3;
                                inflate.findViewById(R.id.power_recovery).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i9;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i10 = 4;
                                inflate.findViewById(R.id.power_fastboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i10;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i11 = 5;
                                inflate.findViewById(R.id.power_emergency).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i11;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                ex0[] ex0VarArr5 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                activityMain.startActivity(new Intent(activityMain.getApplicationContext(), (Class<?>) ActivityOtherSettings.class));
                                break;
                        }
                    }
                });
                ((ImageButton) this.e.a(ex0VarArr2[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ub
                    public final /* synthetic */ ActivityMain d;

                    {
                        this.d = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i3;
                        final int i5 = 0;
                        final int i6 = 1;
                        ActivityMain activityMain = this.d;
                        switch (i4) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr3 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                f30 f30Var2 = f30.f142a;
                                if (!sq.Z1(new String[]{"adb", "root"}, f30.u())) {
                                    Toast.makeText(activityMain, activityMain.getString(R.string.only_adb_or_root_mode), 0).show();
                                    break;
                                } else if (!Settings.canDrawOverlays(activityMain)) {
                                    Intent intent = new Intent();
                                    intent.addFlags(268435456);
                                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    intent.setData(Uri.fromParts("package", activityMain.getPackageName(), null));
                                    Toast.makeText(activityMain.getApplicationContext(), activityMain.getString(R.string.permission_float), 1).show();
                                    break;
                                } else {
                                    new u90(activityMain, 0).a();
                                    break;
                                }
                            case 1:
                                ex0[] ex0VarArr4 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                final u90 u90Var = new u90(activityMain, 1);
                                View inflate = u90Var.b.getLayoutInflater().inflate(R.layout.dialog_power_operation, (ViewGroup) null);
                                int i7 = w80.f674a;
                                Activity activity = u90Var.b;
                                xk1.z(inflate, "view");
                                final u80 m = nv1.m(activity, inflate, true);
                                inflate.findViewById(R.id.power_shutdown).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i5;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                inflate.findViewById(R.id.power_reboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i6;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i8 = 2;
                                inflate.findViewById(R.id.power_hot_reboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i8;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i9 = 3;
                                inflate.findViewById(R.id.power_recovery).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i9;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i10 = 4;
                                inflate.findViewById(R.id.power_fastboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i10;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i11 = 5;
                                inflate.findViewById(R.id.power_emergency).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i11;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                ex0[] ex0VarArr5 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                activityMain.startActivity(new Intent(activityMain.getApplicationContext(), (Class<?>) ActivityOtherSettings.class));
                                break;
                        }
                    }
                });
                final int i4 = 2;
                ((ImageButton) this.f.a(ex0VarArr2[2])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ub
                    public final /* synthetic */ ActivityMain d;

                    {
                        this.d = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42 = i4;
                        final int i5 = 0;
                        final int i6 = 1;
                        ActivityMain activityMain = this.d;
                        switch (i42) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr3 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                f30 f30Var2 = f30.f142a;
                                if (!sq.Z1(new String[]{"adb", "root"}, f30.u())) {
                                    Toast.makeText(activityMain, activityMain.getString(R.string.only_adb_or_root_mode), 0).show();
                                    break;
                                } else if (!Settings.canDrawOverlays(activityMain)) {
                                    Intent intent = new Intent();
                                    intent.addFlags(268435456);
                                    intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    intent.setData(Uri.fromParts("package", activityMain.getPackageName(), null));
                                    Toast.makeText(activityMain.getApplicationContext(), activityMain.getString(R.string.permission_float), 1).show();
                                    break;
                                } else {
                                    new u90(activityMain, 0).a();
                                    break;
                                }
                            case 1:
                                ex0[] ex0VarArr4 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                final u90 u90Var = new u90(activityMain, 1);
                                View inflate = u90Var.b.getLayoutInflater().inflate(R.layout.dialog_power_operation, (ViewGroup) null);
                                int i7 = w80.f674a;
                                Activity activity = u90Var.b;
                                xk1.z(inflate, "view");
                                final u80 m = nv1.m(activity, inflate, true);
                                inflate.findViewById(R.id.power_shutdown).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i5;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                inflate.findViewById(R.id.power_reboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i6;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i8 = 2;
                                inflate.findViewById(R.id.power_hot_reboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i8;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i9 = 3;
                                inflate.findViewById(R.id.power_recovery).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i9;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i10 = 4;
                                inflate.findViewById(R.id.power_fastboot).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i10;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                final int i11 = 5;
                                inflate.findViewById(R.id.power_emergency).setOnClickListener(new View.OnClickListener() { // from class: a.ga0
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i82 = i11;
                                        u90 u90Var2 = u90Var;
                                        u80 u80Var = m;
                                        switch (i82) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string5 = u90Var2.b.getString(R.string.cmd_power_shutdown);
                                                xk1.z(string5, "context.getString(R.string.cmd_power_shutdown)");
                                                f30 f30Var3 = f30.f142a;
                                                f30.l(2000L, string5);
                                                break;
                                            case 1:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string6 = u90Var2.b.getString(R.string.cmd_power_reboot);
                                                xk1.z(string6, "context.getString(R.string.cmd_power_reboot)");
                                                f30 f30Var4 = f30.f142a;
                                                f30.l(2000L, string6);
                                                break;
                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string7 = u90Var2.b.getString(R.string.cmd_power_hot_reboot);
                                                xk1.z(string7, "context.getString(R.string.cmd_power_hot_reboot)");
                                                f30 f30Var5 = f30.f142a;
                                                f30.l(2000L, string7);
                                                break;
                                            case 3:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string8 = u90Var2.b.getString(R.string.cmd_power_recovery);
                                                xk1.z(string8, "context.getString(R.string.cmd_power_recovery)");
                                                f30 f30Var6 = f30.f142a;
                                                f30.l(2000L, string8);
                                                break;
                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string9 = u90Var2.b.getString(R.string.cmd_power_fastboot);
                                                xk1.z(string9, "context.getString(R.string.cmd_power_fastboot)");
                                                f30 f30Var7 = f30.f142a;
                                                f30.l(2000L, string9);
                                                break;
                                            default:
                                                xk1.A(u80Var, "$dialog");
                                                xk1.A(u90Var2, "this$0");
                                                u80Var.a();
                                                String string10 = u90Var2.b.getString(R.string.cmd_power_emergency);
                                                xk1.z(string10, "context.getString(R.string.cmd_power_emergency)");
                                                f30 f30Var8 = f30.f142a;
                                                f30.l(2000L, string10);
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                ex0[] ex0VarArr5 = ActivityMain.i;
                                xk1.A(activityMain, "this$0");
                                activityMain.startActivity(new Intent(activityMain.getApplicationContext(), (Class<?>) ActivityOtherSettings.class));
                                break;
                        }
                    }
                });
                p5.autoLayout$default(this, null, 1, null);
                xb xbVar = new xb(this, 1);
                getOnBackPressedDispatcher().a(this, xbVar);
                wf1 wf1Var = new wf1(21, xbVar);
                oo0 supportFragmentManager2 = getSupportFragmentManager();
                vb vbVar = new vb(wf1Var);
                if (supportFragmentManager2.k == null) {
                    supportFragmentManager2.k = new ArrayList();
                }
                supportFragmentManager2.k.add(vbVar);
                wf1Var.b();
                getOnBackPressedDispatcher().a(this, new xb(this, 0));
                return;
            }
        }
        Intent intent = new Intent(getApplicationContext(), (Class<?>) ActivityStartSplash.class);
        intent.addFlags(65536);
        intent.addFlags(1073741824);
        startActivity(intent);
        finishAfterTransition();
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        oo0 supportFragmentManager = getSupportFragmentManager();
        xk1.z(supportFragmentManager, "supportFragmentManager");
        supportFragmentManager.c.f().clear();
        super.onDestroy();
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity, a.j6
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        xk1.A(strArr, "permissions");
        xk1.A(iArr, "grantResults");
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        fq fqVar = Scene.e;
        if (nv1.E().getLong("last_update", 0L) + 43200000 < System.currentTimeMillis()) {
            if (nv1.E().getBoolean("get_next_release", false)) {
                ga1.b(new ga1(6), this, 10);
            } else {
                ga1.b(new ga1(6), this, 9);
            }
            nv1.E().edit().putLong("last_update", System.currentTimeMillis()).apply();
        }
        f30 f30Var = f30.f142a;
        if (f30.r() && xk1.g(f30.u(), "root") && nv1.E().getLong("hardware_report", 0L) + 259200000 < System.currentTimeMillis()) {
            q30.K0(q30.b(za0.b), null, new yb(this, null), 3);
            nv1.E().edit().putLong("hardware_report", System.currentTimeMillis()).apply();
        }
    }
}
