package com.omarea.vtools.activities;

import a.ac;
import a.am1;
import a.cc;
import a.dl1;
import a.ex0;
import a.f30;
import a.fc;
import a.fd1;
import a.fq;
import a.ga1;
import a.gc;
import a.gu1;
import a.hc;
import a.ho0;
import a.ic;
import a.jw0;
import a.kh1;
import a.lx0;
import a.mz;
import a.nv1;
import a.o21;
import a.o8;
import a.p5;
import a.q30;
import a.t81;
import a.va1;
import a.vw0;
import a.w80;
import a.wf1;
import a.xk1;
import a.ym1;
import a.za0;
import a.zb;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ActivityMiuiCloudProfile extends p5 {
    public static final /* synthetic */ ex0[] v;
    public boolean m;
    public boolean n;
    public vw0 o;
    public final gu1 d = xk1.o(this, R.id.actions);
    public final gu1 e = xk1.o(this, R.id.cloud_btn_more);
    public final gu1 f = xk1.o(this, R.id.cloud_config);
    public final gu1 g = xk1.o(this, R.id.db_default_cloud_boost);
    public final gu1 h = xk1.o(this, R.id.db_smartp_boost);
    public final gu1 i = xk1.o(this, R.id.db_smartp_common);
    public final gu1 j = xk1.o(this, R.id.db_teg_boost);
    public final gu1 k = xk1.o(this, R.id.db_teg_common);
    public final String l = "/sdcard/Android/scene-config.json";
    public String p = "";
    public final String q = "/data/data/com.xiaomi.joyose/databases";
    public final String r = "booster_config";
    public final String s = "common_config";
    public String t = "booster_config";
    public final ym1 u = new ym1(new wf1(22, this));

    static {
        va1 va1Var = new va1(ActivityMiuiCloudProfile.class, "actions", "getActions()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        v = new ex0[]{va1Var, new va1(ActivityMiuiCloudProfile.class, "cloud_btn_more", "getCloud_btn_more()Landroid/widget/ImageView;"), new va1(ActivityMiuiCloudProfile.class, "cloud_config", "getCloud_config()Landroid/widget/EditText;"), new va1(ActivityMiuiCloudProfile.class, "db_default_cloud_boost", "getDb_default_cloud_boost()Landroid/widget/TextView;"), new va1(ActivityMiuiCloudProfile.class, "db_smartp_boost", "getDb_smartp_boost()Landroid/widget/TextView;"), new va1(ActivityMiuiCloudProfile.class, "db_smartp_common", "getDb_smartp_common()Landroid/widget/TextView;"), new va1(ActivityMiuiCloudProfile.class, "db_teg_boost", "getDb_teg_boost()Landroid/widget/TextView;"), new va1(ActivityMiuiCloudProfile.class, "db_teg_common", "getDb_teg_common()Landroid/widget/TextView;")};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String str;
        super.onActivityResult(i, i2, intent);
        q30.K0(q30.b(za0.b), null, new fc(2, null), 3);
        if (i == 99) {
            t();
            return;
        }
        if (i2 != -1 || intent == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            int i3 = 1;
            if (extras.containsKey("file")) {
                Bundle extras2 = intent.getExtras();
                xk1.x(extras2);
                String string = extras2.getString("file");
                xk1.x(string);
                vw0 vw0Var = this.o;
                if (vw0Var == null || (str = vw0Var.b) == null) {
                    str = "";
                }
                if ((am1.d2(string, "SmartP") && am1.d2(str, "teg_config")) || (am1.d2(string, "teg_config") && am1.d2(str, "SmartP"))) {
                    int i4 = w80.f674a;
                    String string2 = getString(R.string.miui_target_error);
                    xk1.z(string2, "getString(R.string.miui_target_error)");
                    nv1.H(this, string2, null);
                    return;
                }
                String str2 = this.s;
                boolean d2 = am1.d2(string, str2);
                String str3 = this.r;
                if ((d2 && am1.d2(this.t, str3)) || (am1.d2(string, str3) && am1.d2(this.t, str2))) {
                    int i5 = w80.f674a;
                    String string3 = getString(R.string.miui_target_error2);
                    xk1.z(string3, "getString(R.string.miui_target_error2)");
                    nv1.H(this, dl1.m(new Object[]{str3, str2}, 2, string3, "format(format, *args)"), null);
                    return;
                }
                if (!mz.p(string)) {
                    int i6 = w80.f674a;
                    String string4 = getString(R.string.miui_import_not_found);
                    xk1.z(string4, "getString(R.string.miui_import_not_found)");
                    nv1.H(this, dl1.m(new Object[]{string}, 1, string4, "format(format, *args)"), null);
                    return;
                }
                try {
                    jw0 jw0Var = new jw0(lx0.d(string));
                    int i7 = w80.f674a;
                    String string5 = getString(R.string.miui_import);
                    xk1.z(string5, "getString(R.string.miui_import)");
                    String string6 = getString(R.string.miui_import_confirm);
                    xk1.z(string6, "getString(R.string.miui_import_confirm)");
                    String format = String.format(string6, Arrays.copyOf(new Object[]{string}, 1));
                    xk1.z(format, "format(format, *args)");
                    nv1.j(this, string5, format, new zb(this, i3, jw0Var), null);
                    return;
                } catch (Exception unused) {
                    int i8 = w80.f674a;
                    String string7 = getString(R.string.miui_format_error2);
                    xk1.z(string7, "getString(R.string.miui_format_error2)");
                    nv1.H(this, dl1.m(new Object[]{string}, 1, string7, "format(format, *args)"), null);
                    return;
                }
            }
        }
        Toast.makeText(this, getString(R.string.img_file_not_found), 0).show();
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_miui_cloud);
        setBackArrow();
        ex0[] ex0VarArr = v;
        final int i = 1;
        final int i2 = 0;
        ((ImageView) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.bc
            public final /* synthetic */ ActivityMiuiCloudProfile d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ActivityMiuiCloudProfile activityMiuiCloudProfile = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        ym1 ym1Var = activityMiuiCloudProfile.u;
                        ((t81) ym1Var.a()).b();
                        xk1.C((t81) ym1Var.a());
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "default_cloud.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                }
            }
        });
        final int i3 = 4;
        ((TextView) this.h.a(ex0VarArr[4])).setOnClickListener(new View.OnClickListener(this) { // from class: a.bc
            public final /* synthetic */ ActivityMiuiCloudProfile d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i;
                ActivityMiuiCloudProfile activityMiuiCloudProfile = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        ym1 ym1Var = activityMiuiCloudProfile.u;
                        ((t81) ym1Var.a()).b();
                        xk1.C((t81) ym1Var.a());
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "default_cloud.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                }
            }
        });
        final int i4 = 2;
        ((TextView) this.j.a(ex0VarArr[6])).setOnClickListener(new View.OnClickListener(this) { // from class: a.bc
            public final /* synthetic */ ActivityMiuiCloudProfile d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i4;
                ActivityMiuiCloudProfile activityMiuiCloudProfile = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        ym1 ym1Var = activityMiuiCloudProfile.u;
                        ((t81) ym1Var.a()).b();
                        xk1.C((t81) ym1Var.a());
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "default_cloud.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                }
            }
        });
        final int i5 = 5;
        final int i6 = 3;
        ((TextView) this.i.a(ex0VarArr[5])).setOnClickListener(new View.OnClickListener(this) { // from class: a.bc
            public final /* synthetic */ ActivityMiuiCloudProfile d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i6;
                ActivityMiuiCloudProfile activityMiuiCloudProfile = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        ym1 ym1Var = activityMiuiCloudProfile.u;
                        ((t81) ym1Var.a()).b();
                        xk1.C((t81) ym1Var.a());
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "default_cloud.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                }
            }
        });
        ((TextView) this.k.a(ex0VarArr[7])).setOnClickListener(new View.OnClickListener(this) { // from class: a.bc
            public final /* synthetic */ ActivityMiuiCloudProfile d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                ActivityMiuiCloudProfile activityMiuiCloudProfile = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        ym1 ym1Var = activityMiuiCloudProfile.u;
                        ((t81) ym1Var.a()).b();
                        xk1.C((t81) ym1Var.a());
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "default_cloud.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                }
            }
        });
        ((TextView) this.g.a(ex0VarArr[3])).setOnClickListener(new View.OnClickListener(this) { // from class: a.bc
            public final /* synthetic */ ActivityMiuiCloudProfile d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i5;
                ActivityMiuiCloudProfile activityMiuiCloudProfile = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        ym1 ym1Var = activityMiuiCloudProfile.u;
                        ((t81) ym1Var.a()).b();
                        xk1.C((t81) ym1Var.a());
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "SmartP.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "teg_config.db", activityMiuiCloudProfile.s, R.menu.menu_miui_cloud_common);
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityMiuiCloudProfile.v;
                        xk1.A(activityMiuiCloudProfile, "this$0");
                        xk1.z(view, "it");
                        activityMiuiCloudProfile.v(view, "default_cloud.db", activityMiuiCloudProfile.r, R.menu.menu_miui_cloud_booster);
                        break;
                }
            }
        });
        try {
            getContext().getPackageManager().getPackageInfo("bin.mt.plus", 0);
            this.n = true;
        } catch (Exception unused) {
        }
        getOnBackPressedDispatcher().a(this, new ho0(this, 9));
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());
        builder.detectFileUriExposure();
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        q30.K0(q30.b(za0.b), null, new gc(this, null), 3);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        xk1.A(menuItem, "item");
        if (this.o != null || menuItem.getItemId() == R.id.action_reset) {
            int itemId = menuItem.getItemId();
            if (itemId == R.id.action_open) {
                p();
            } else {
                String str2 = this.l;
                int i = 0;
                if (itemId == R.id.action_edit) {
                    String r = r();
                    if (!q30.F0(this)) {
                        q30.c1(this);
                    } else if (mz.Y(str2, r)) {
                        this.m = true;
                        if (!q30.J0(this, str2, false)) {
                            this.m = false;
                        }
                    }
                    w();
                } else if (itemId == R.id.action_save) {
                    u();
                } else {
                    if (itemId == R.id.action_auto) {
                        String r2 = r();
                        try {
                            jw0 jw0Var = new jw0(r2);
                            vw0 vw0Var = this.o;
                            jw0 a2 = vw0Var != null ? vw0.a(vw0Var, jw0Var) : null;
                            if (a2 != null) {
                                String r3 = a2.r(2);
                                if (xk1.g(r2, r3)) {
                                    fq fqVar = Scene.e;
                                    String string = getString(R.string.miui_no_rule_matched);
                                    xk1.z(string, "getString(R.string.miui_no_rule_matched)");
                                    nv1.Y(string, 0);
                                } else {
                                    xk1.z(r3, "next");
                                    x(r3);
                                    u();
                                }
                            } else {
                                fq fqVar2 = Scene.e;
                                String string2 = getString(R.string.miui_rule_matched);
                                xk1.z(string2, "getString(R.string.miui_rule_matched)");
                                nv1.Y(string2, 0);
                            }
                        } catch (Exception unused) {
                            fq fqVar3 = Scene.e;
                            String string3 = getString(R.string.miui_format_error3);
                            xk1.z(string3, "getString(R.string.miui_format_error3)");
                            nv1.Y(string3, 0);
                        }
                    } else if (itemId == R.id.action_import) {
                        Intent intent = new Intent(this, (Class<?>) ActivityFileSelector.class);
                        intent.putExtra("extension", ".json");
                        startActivityForResult(intent, 1);
                    } else if (itemId == R.id.action_export) {
                        q30.K0(q30.b(za0.b), null, new cc(2, null), 3);
                        try {
                            jw0 jw0Var2 = new jw0(r());
                            vw0 vw0Var2 = this.o;
                            if (vw0Var2 == null || (str = vw0Var2.b) == null) {
                                str = "";
                            }
                            String j = dl1.j("/sdcard/[", str, "][", this.t, "].json");
                            int i2 = w80.f674a;
                            Context context = getContext();
                            String string4 = getString(R.string.miui_export);
                            xk1.z(string4, "getString(R.string.miui_export)");
                            String string5 = getString(R.string.miui_reset_confirm);
                            xk1.z(string5, "getString(R.string.miui_reset_confirm)");
                            nv1.j(context, string4, dl1.m(new Object[]{j}, 1, string5, "format(format, *args)"), new zb(j, i, jw0Var2), null);
                        } catch (Exception unused2) {
                            fq fqVar4 = Scene.e;
                            String string6 = getString(R.string.miui_format_error);
                            xk1.z(string6, "getString(R.string.miui_format_error)");
                            nv1.Y(string6, 0);
                        }
                    } else if (itemId == R.id.action_reset) {
                        q30.K0(q30.b(za0.b), null, new hc(2, null), 3);
                        int i3 = w80.f674a;
                        String string7 = getString(R.string.miui_reset);
                        xk1.z(string7, "getString(R.string.miui_reset)");
                        String string8 = getString(R.string.miui_export_desc);
                        xk1.z(string8, "getString(R.string.miui_export_desc)");
                        nv1.j(this, string7, string8, new ac(this, i), null);
                    } else if (itemId == R.id.action_mt) {
                        mz.Y(str2, r());
                        ga1 ga1Var = kh1.m;
                        ga1.v("bin.mt.plus");
                        try {
                            f30 f30Var = f30.f142a;
                            f30.l(2000L, "am stack list | grep bin.mt.plus | cut -f1 -d ':' | cut -f2 -d '=' | xargs am stack remove");
                            ComponentName componentName = new ComponentName("bin.mt.plus", "bin.mt.plus.OpenFileActivity");
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            intent2.setComponent(componentName);
                            intent2.addFlags(16384);
                            intent2.addFlags(8388608);
                            intent2.setDataAndType(Uri.fromFile(new File(str2)), "application/json");
                            startActivityForResult(intent2, 99);
                        } catch (Exception unused3) {
                        }
                    }
                }
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle("特定场景优化");
        if (this.m) {
            this.m = false;
            t();
        }
    }

    @Override // androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        xk1.A(bundle, "instanceState");
        super.onSaveInstanceState(bundle);
        bundle.clear();
    }

    public final void p() {
        ((LinearLayout) this.d.a(v[0])).setVisibility(0);
        q().setVisibility(8);
        this.o = null;
        Integer[] numArr = {Integer.valueOf(R.id.action_save), Integer.valueOf(R.id.action_auto), Integer.valueOf(R.id.action_import), Integer.valueOf(R.id.action_export), Integer.valueOf(R.id.action_mt)};
        for (int i = 0; i < 5; i++) {
            MenuItem findItem = s().findItem(numArr[i].intValue());
            if (findItem != null) {
                findItem.setVisible(false);
            }
        }
        MenuItem findItem2 = s().findItem(R.id.action_reset);
        if (findItem2 == null) {
            return;
        }
        findItem2.setVisible(true);
    }

    public final EditText q() {
        return (EditText) this.f.a(v[2]);
    }

    public final String r() {
        if (q().getVisibility() == 0) {
            this.p = q().getText().toString();
        }
        return this.p;
    }

    public final o21 s() {
        o21 o21Var = ((t81) this.u.a()).b;
        xk1.z(o21Var, "optionsMenu.menu");
        return o21Var;
    }

    public final void t() {
        String str = this.l;
        xk1.A(str, "path");
        lx0 lx0Var = lx0.f363a;
        String obj = am1.D2(lx0.d(str)).toString();
        if (xk1.g(obj, am1.D2(this.p).toString())) {
            p();
            fq fqVar = Scene.e;
            String string = getString(R.string.muui_no_change);
            xk1.z(string, "getString(R.string.muui_no_change)");
            nv1.Y(string, 0);
            return;
        }
        try {
            String jw0Var = new jw0(obj).toString();
            xk1.z(jw0Var, "JSONObject(r).toString()");
            x(jw0Var);
            u();
        } catch (Exception unused) {
            x(obj);
            w();
            fq fqVar2 = Scene.e;
            String string2 = getString(R.string.miui_format_error);
            xk1.z(string2, "getString(R.string.miui_format_error)");
            nv1.Y(string2, 1);
        }
    }

    public final void u() {
        if (this.o != null) {
            String r = r();
            int i = w80.f674a;
            q30.K0(q30.b(za0.b), null, new ic(r, this, nv1.K(this, null), null), 3);
        }
    }

    public final void v(View view, String str, String str2, int i) {
        t81 t81Var = new t81(getContext(), view, 8388613);
        t81Var.a(i);
        MenuItem findItem = t81Var.b.findItem(R.id.action_mt);
        if (findItem != null) {
            findItem.setVisible(this.n);
        }
        t81Var.d = new o8(this, str, str2, 1);
        t81Var.b();
        xk1.C(t81Var);
    }

    public final void w() {
        Integer[] numArr = {Integer.valueOf(R.id.action_save), Integer.valueOf(R.id.action_import), Integer.valueOf(R.id.action_export)};
        for (int i = 0; i < 3; i++) {
            MenuItem findItem = s().findItem(numArr[i].intValue());
            if (findItem != null) {
                findItem.setVisible(true);
            }
        }
        MenuItem findItem2 = s().findItem(R.id.action_auto);
        if (findItem2 != null) {
            findItem2.setVisible(xk1.g(this.t, this.r));
        }
        MenuItem findItem3 = s().findItem(R.id.action_reset);
        if (findItem3 != null) {
            findItem3.setVisible(false);
        }
        MenuItem findItem4 = s().findItem(R.id.action_mt);
        if (findItem4 != null) {
            findItem4.setVisible(this.n);
        }
        if (!xk1.g(q().getText().toString(), this.p)) {
            q().setText(this.p);
        }
        q().setVisibility(0);
        ((LinearLayout) this.d.a(v[0])).setVisibility(8);
    }

    public final void x(String str) {
        this.p = str;
        if (q().getVisibility() != 0 || xk1.g(q().getText().toString(), str)) {
            return;
        }
        q().setText(str);
    }
}
