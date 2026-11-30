package com.omarea.vtools.activities;

import a.a41;
import a.am1;
import a.aw;
import a.bk;
import a.ex0;
import a.f1;
import a.f90;
import a.fd1;
import a.fq;
import a.fv;
import a.ga1;
import a.gu1;
import a.h30;
import a.ho0;
import a.kh1;
import a.kq1;
import a.l4;
import a.lx0;
import a.m4;
import a.mi1;
import a.mj1;
import a.n1;
import a.nd1;
import a.nv1;
import a.p4;
import a.p5;
import a.pd1;
import a.ql;
import a.sg0;
import a.sq;
import a.va1;
import a.vg1;
import a.wf1;
import a.ww;
import a.xk1;
import a.ym1;
import a.ze0;
import a.zj;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.omarea.Scene;
import com.omarea.common.ui.SeekBar;
import com.omarea.common.ui.Tags;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.SceneConfigInfo;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppDetails;
import com.omarea.vtools.activities.ActivityCommandList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ActivityAppDetails extends p5 {
    public static final /* synthetic */ ex0[] Y;
    public final gu1 A;
    public final gu1 B;
    public final gu1 C;
    public final gu1 D;
    public final gu1 E;
    public final gu1 F;
    public final gu1 G;
    public final gu1 H;
    public final gu1 I;
    public final gu1 J;
    public final gu1 K;
    public final gu1 L;
    public final gu1 M;
    public String N;
    public kq1 O;
    public SceneConfigInfo P;
    public boolean Q;
    public int R;
    public SharedPreferences S;
    public final pd1 T;
    public final bk U;
    public final ze0 V;
    public boolean W;
    public final ym1 X;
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
    public final gu1 o;
    public final gu1 p;
    public final gu1 q;
    public final gu1 r;
    public final gu1 s;
    public final gu1 t;
    public final gu1 u;
    public final gu1 v;
    public final gu1 w;
    public final gu1 x;
    public final gu1 y;
    public final gu1 z;

    static {
        va1 va1Var = new va1(ActivityAppDetails.class, "drawer_layout", "getDrawer_layout()Landroidx/drawerlayout/widget/DrawerLayout;");
        fd1.f150a.getClass();
        Y = new ex0[]{va1Var, new va1(ActivityAppDetails.class, "app_details_icon", "getApp_details_icon()Landroid/widget/ImageView;"), new va1(ActivityAppDetails.class, "app_details_name", "getApp_details_name()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "app_details_packagename", "getApp_details_packagename()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "scene_mode_allow", "getScene_mode_allow()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "scene_mode_config", "getScene_mode_config()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_details_perf", "getApp_details_perf()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityAppDetails.class, "app_details_dynamic", "getApp_details_dynamic()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "app_game", "getApp_game()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_category", "getApp_category()Lcom/omarea/common/ui/Tags;"), new va1(ActivityAppDetails.class, "app_fas", "getApp_fas()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_fas_enable", "getApp_fas_enable()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "app_fas_external", "getApp_fas_external()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_fas_adjust", "getApp_fas_adjust()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_fas_adjust_fps", "getApp_fas_adjust_fps()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityAppDetails.class, "app_fas_offset", "getApp_fas_offset()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_fas_adjust_offset", "getApp_fas_adjust_offset()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityAppDetails.class, "app_fas_levels", "getApp_fas_levels()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_fas_fps_levels_btn", "getApp_fas_fps_levels_btn()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "app_refresh_rate_max", "getApp_refresh_rate_max()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_refresh_rate_max_btn", "getApp_refresh_rate_max_btn()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "app_refresh_rate_min", "getApp_refresh_rate_min()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_refresh_rate_min_btn", "getApp_refresh_rate_min_btn()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "app_details_auto", "getApp_details_auto()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityAppDetails.class, "app_details_aloowlight", "getApp_details_aloowlight()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "app_details_gps", "getApp_details_gps()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "scene_orientation", "getScene_orientation()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "app_details_assist", "getApp_details_assist()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityAppDetails.class, "app_details_immerse", "getApp_details_immerse()Landroid/widget/LinearLayout;"), new va1(ActivityAppDetails.class, "app_details_hidenav", "getApp_details_hidenav()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "app_details_hidestatus", "getApp_details_hidestatus()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "app_details_hidenotice", "getApp_details_hidenotice()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "app_monitor", "getApp_monitor()Landroid/widget/Switch;"), new va1(ActivityAppDetails.class, "custom_actions_list", "getCustom_actions_list()Landroid/widget/ImageButton;"), new va1(ActivityAppDetails.class, "custom_actions_add_enter", "getCustom_actions_add_enter()Landroid/widget/ImageButton;"), new va1(ActivityAppDetails.class, "task_custom_actions_enter", "getTask_custom_actions_enter()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "custom_actions_add_exit", "getCustom_actions_add_exit()Landroid/widget/ImageButton;"), new va1(ActivityAppDetails.class, "task_custom_actions_exit", "getTask_custom_actions_exit()Landroid/widget/TextView;"), new va1(ActivityAppDetails.class, "text", "getText()Landroid/widget/TextView;")};
    }

    public ActivityAppDetails() {
        xk1.o(this, R.id.drawer_layout);
        this.d = xk1.o(this, R.id.app_details_icon);
        this.e = xk1.o(this, R.id.app_details_name);
        this.f = xk1.o(this, R.id.app_details_packagename);
        this.g = xk1.o(this, R.id.scene_mode_allow);
        this.h = xk1.o(this, R.id.scene_mode_config);
        this.i = xk1.o(this, R.id.app_details_perf);
        this.j = xk1.o(this, R.id.app_details_dynamic);
        xk1.o(this, R.id.app_game);
        this.k = xk1.o(this, R.id.app_category);
        this.l = xk1.o(this, R.id.app_fas);
        this.m = xk1.o(this, R.id.app_fas_enable);
        this.n = xk1.o(this, R.id.app_fas_external);
        this.o = xk1.o(this, R.id.app_fas_adjust);
        this.p = xk1.o(this, R.id.app_fas_adjust_fps);
        this.q = xk1.o(this, R.id.app_fas_offset);
        this.r = xk1.o(this, R.id.app_fas_adjust_offset);
        this.s = xk1.o(this, R.id.app_fas_levels);
        this.t = xk1.o(this, R.id.app_fas_fps_levels_btn);
        this.u = xk1.o(this, R.id.app_refresh_rate_max);
        this.v = xk1.o(this, R.id.app_refresh_rate_max_btn);
        this.w = xk1.o(this, R.id.app_refresh_rate_min);
        this.x = xk1.o(this, R.id.app_refresh_rate_min_btn);
        this.y = xk1.o(this, R.id.app_details_auto);
        this.z = xk1.o(this, R.id.app_details_aloowlight);
        this.A = xk1.o(this, R.id.app_details_gps);
        this.B = xk1.o(this, R.id.scene_orientation);
        this.C = xk1.o(this, R.id.app_details_assist);
        this.D = xk1.o(this, R.id.app_details_immerse);
        this.E = xk1.o(this, R.id.app_details_hidenav);
        this.F = xk1.o(this, R.id.app_details_hidestatus);
        this.G = xk1.o(this, R.id.app_details_hidenotice);
        this.H = xk1.o(this, R.id.app_monitor);
        this.I = xk1.o(this, R.id.custom_actions_list);
        this.J = xk1.o(this, R.id.custom_actions_add_enter);
        this.K = xk1.o(this, R.id.task_custom_actions_enter);
        this.L = xk1.o(this, R.id.custom_actions_add_exit);
        this.M = xk1.o(this, R.id.task_custom_actions_exit);
        xk1.o(this, R.id.text);
        this.N = "";
        this.T = new pd1();
        fq fqVar = Scene.e;
        this.U = new bk(nv1.u());
        this.V = new ze0();
        this.X = new ym1(new wf1(17, this));
    }

    public final void A() {
        kh1 kh1Var;
        SceneConfigInfo d = new fv(this, 2).d(w().packageName);
        if (w().screenOrientation == d.screenOrientation && w().aloneLight == d.aloneLight && w().disNotice == d.disNotice && w().disButton == d.disButton && w().gpsOn == d.gpsOn && w().freeze == d.freeze && w().showMonitor == d.showMonitor) {
            setResult(this.R, getIntent());
        } else {
            setResult(-1, getIntent());
        }
        if (!new fv(this, 2).p(w())) {
            Toast.makeText(getApplicationContext(), getString(R.string.config_save_fail), 1).show();
        } else if (w().freeze != d.freeze && w().freeze && (kh1Var = kh1.p) != null) {
            String str = w().packageName;
            xk1.z(str, "sceneConfigInfo.packageName");
            kh1Var.m(str);
        }
        Object tag = s().getTag();
        ze0 ze0Var = this.V;
        if (tag != null) {
            ze0Var.getClass();
            if (ze0.h()) {
                Object tag2 = s().getTag();
                xk1.y(tag2, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) tag2).booleanValue() != s().isChecked()) {
                    String str2 = w().packageName;
                    xk1.z(str2, "sceneConfigInfo.packageName");
                    ze0Var.i(str2, s().isChecked());
                }
            }
        }
        ex0[] ex0VarArr = Y;
        SeekBar seekBar = (SeekBar) this.p.a(ex0VarArr[14]);
        if (seekBar.getTag() != null && !xk1.g(seekBar.getTag(), Integer.valueOf(seekBar.getProgress()))) {
            String str3 = this.N;
            Integer valueOf = seekBar.getProgress() <= -50 ? null : Integer.valueOf(seekBar.getProgress());
            ze0Var.getClass();
            xk1.A(str3, "app");
            ql qlVar = ze0Var.d;
            if (valueOf == null) {
                qlVar.N(str3, "auto");
            } else {
                qlVar.N(str3, valueOf.toString());
            }
        }
        SeekBar seekBar2 = (SeekBar) this.r.a(ex0VarArr[16]);
        if (seekBar2.getTag() != null && !xk1.g(seekBar2.getTag(), Integer.valueOf(seekBar2.getProgress()))) {
            String str4 = this.N;
            Integer valueOf2 = seekBar2.getProgress() > -50 ? Integer.valueOf(seekBar2.getProgress()) : null;
            ze0Var.getClass();
            xk1.A(str4, "app");
            ql qlVar2 = ze0Var.e;
            if (valueOf2 == null) {
                qlVar2.N(str4, "auto");
                ql qlVar3 = ze0Var.f;
                ((HashMap) qlVar3.e).remove(str4);
                qlVar3.M();
            } else {
                qlVar2.N(str4, String.valueOf((valueOf2.intValue() / 100.0d) + 1));
            }
        }
        this.T.h();
    }

    public final void B() {
        A();
        super.finish();
    }

    public final void C(boolean z) {
        vg1 vg1Var = z ? new vg1(this, 1) : new vg1(this, 0);
        String str = w().packageName;
        xk1.z(str, "sceneConfigInfo.packageName");
        ArrayList b = vg1Var.b(str);
        ArrayList arrayList = new ArrayList(sq.Y1(b, 10));
        Iterator it = b.iterator();
        while (it.hasNext()) {
            arrayList.add(((h30) it.next()).c);
        }
        String obj = am1.D2(ww.B2(arrayList, "\n\n", null, null, null, 62)).toString();
        ex0[] ex0VarArr = Y;
        if (z) {
            ((TextView) this.M.a(ex0VarArr[37])).setText(am1.E2("退出时执行\n" + obj).toString());
            return;
        }
        ((TextView) this.K.a(ex0VarArr[35])).setText(am1.E2("进入时执行\n" + obj).toString());
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x024d  */
    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Double d;
        Iterator it;
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_details);
        View findViewById = findViewById(R.id.toolbar);
        xk1.y(findViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) findViewById;
        setSupportActionBar(toolbar);
        f1 supportActionBar = getSupportActionBar();
        xk1.x(supportActionBar);
        supportActionBar.n();
        f1 supportActionBar2 = getSupportActionBar();
        xk1.x(supportActionBar2);
        final int i = 1;
        supportActionBar2.m(true);
        final int i2 = 0;
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                int i4 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i5 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList = pb1Var.f457a;
                            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                Iterator it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences = activityAppDetails.S;
                            if (sharedPreferences != null) {
                                sharedPreferences.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences2 = activityAppDetails.S;
                        if (sharedPreferences2 != null) {
                            sharedPreferences2.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i6 = w80.f674a;
                            String string = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b = pd1Var.b(activityAppDetails.N);
                        snVar.G(b != null ? Integer.valueOf(b.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b2 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b2 != null ? Integer.valueOf(b2.f410a) : null, new m4(activityAppDetails, i4));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        final int i3 = 3;
        getOnBackPressedDispatcher().a(this, new ho0(this, i3));
        if (getIntent() == null) {
            setResult(this.R, getIntent());
            super.finish();
            return;
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("app")) {
            setResult(this.R, getIntent());
            super.finish();
            return;
        }
        String string = extras.getString("app");
        xk1.x(string);
        this.N = string;
        boolean g = xk1.g(string, "android");
        ex0[] ex0VarArr = Y;
        final int i4 = 6;
        if (g || xk1.g(this.N, "com.android.systemui") || xk1.g(this.N, "com.android.webview") || xk1.g(this.N, "mokee.platform") || xk1.g(this.N, "com.miui.rom")) {
            ((BlurViewLinearLayout) this.i.a(ex0VarArr[6])).setVisibility(8);
            ((BlurViewLinearLayout) this.y.a(ex0VarArr[23])).setVisibility(8);
            ((BlurViewLinearLayout) this.C.a(ex0VarArr[27])).setVisibility(8);
            y().setVisibility(8);
            x().setVisibility(8);
        } else if (Build.VERSION.SDK_INT >= 29) {
            ((LinearLayout) this.D.a(ex0VarArr[28])).setVisibility(8);
        }
        SharedPreferences sharedPreferences = getSharedPreferences("scene_black_list_spf", 0);
        xk1.z(sharedPreferences, "getSharedPreferences(Spf…ST, Context.MODE_PRIVATE)");
        this.S = sharedPreferences;
        final int i5 = 9;
        x().setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i5;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList = pb1Var.f457a;
                            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                Iterator it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i6 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b = pd1Var.b(activityAppDetails.N);
                        snVar.G(b != null ? Integer.valueOf(b.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b2 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b2 != null ? Integer.valueOf(b2.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        ContentResolver contentResolver = getContentResolver();
        xk1.z(contentResolver, "contentResolver");
        this.O = new kq1(contentResolver);
        fq fqVar = Scene.e;
        this.Q = nv1.E().getBoolean("dynamic_control", false);
        final int i6 = 10;
        ((TextView) this.j.a(ex0VarArr[7])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i6;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList = pb1Var.f457a;
                            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                Iterator it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b = pd1Var.b(activityAppDetails.N);
                        snVar.G(b != null ? Integer.valueOf(b.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b2 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b2 != null ? Integer.valueOf(b2.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        this.W = xk1.g(this.U.c(this.N), Boolean.TRUE);
        s().setEnabled(this.W);
        Tags tags = (Tags) this.k.a(ex0VarArr[9]);
        String[] stringArray = getContext().getResources().getStringArray(R.array.detail_categories);
        xk1.z(stringArray, "context.resources.getStr….array.detail_categories)");
        final int i7 = 2;
        tags.a(stringArray, this.W ? 1 : 0).b = new m4(this, i7);
        s().setOnCheckedChangeListener(new aw(i3, this));
        final int i8 = 13;
        LinearLayout linearLayout = (LinearLayout) this.o.a(ex0VarArr[13]);
        ze0 ze0Var = this.V;
        linearLayout.setVisibility(!ze0Var.e() ? 0 : 8);
        final int i9 = 14;
        SeekBar seekBar = (SeekBar) this.p.a(ex0VarArr[14]);
        Integer b = ze0Var.b(this.N);
        int intValue = b != null ? b.intValue() : -50;
        seekBar.setFormatter(p4.e);
        seekBar.setTag(Integer.valueOf(intValue));
        seekBar.setProgress(intValue);
        final int i10 = 15;
        ((LinearLayout) this.q.a(ex0VarArr[15])).setVisibility(!ze0Var.e() ? 0 : 8);
        SeekBar seekBar2 = (SeekBar) this.r.a(ex0VarArr[16]);
        seekBar2.setFormatter(p4.f);
        String str = this.N;
        xk1.A(str, "app");
        String B = ze0Var.e.B(str, ze0Var.f.B(str, ""));
        xk1.z(B, "getMiddleFreqOffset$lambda$3");
        if (mi1.f377a.c(B)) {
            d = Double.valueOf(Double.parseDouble(B));
            Integer valueOf = d != null ? Integer.valueOf((int) (100 * (d.doubleValue() - 1))) : null;
            int intValue2 = valueOf == null ? valueOf.intValue() : -50;
            seekBar2.setTag(Integer.valueOf(intValue2));
            seekBar2.setProgress(intValue2);
            ((LinearLayout) this.s.a(ex0VarArr[17])).setVisibility(ze0Var.e() ? 0 : 8);
            TextView textView = (TextView) this.t.a(ex0VarArr[18]);
            ArrayList c = ze0Var.c(this.N);
            ArrayList arrayList = new ArrayList();
            it = c.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((Number) next).intValue() <= this.T.d()) {
                    arrayList.add(next);
                }
            }
            textView.setText(arrayList.size() <= 2 ? ww.B2(arrayList.subList(0, 2), ",", null, null, null, 62).concat("…") : ww.B2(arrayList, ",", null, null, null, 62));
            textView.setOnClickListener(new zj(this, i9, textView));
            final int i11 = 11;
            ((TextView) this.x.a(ex0VarArr[22])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i11;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            final int i12 = 12;
            ((TextView) this.v.a(ex0VarArr[20])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i12;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            q().setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i8;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            r().setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i9;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            ((ImageView) this.d.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i10;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            SceneConfigInfo d2 = new fv(this, 2).d(this.N);
            xk1.z(d2, "SceneConfigStore(this).getAppConfig(app)");
            this.P = d2;
            ((Switch) this.G.a(ex0VarArr[31])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            ((TextView) this.B.a(ex0VarArr[26])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i7;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            ((Switch) this.z.a(ex0VarArr[24])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i3;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            final int i13 = 4;
            ((Switch) this.A.a(ex0VarArr[25])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i13;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            final int i14 = 5;
            ((Switch) this.H.a(ex0VarArr[32])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i14;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            ((ImageButton) this.J.a(ex0VarArr[34])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i4;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            final int i15 = 7;
            ((ImageButton) this.I.a(ex0VarArr[33])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i15;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
            final int i16 = 8;
            ((ImageButton) this.L.a(ex0VarArr[36])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
                public final /* synthetic */ ActivityAppDetails d;

                {
                    this.d = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i16;
                    int i42 = 1;
                    ActivityAppDetails activityAppDetails = this.d;
                    switch (i32) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.getOnBackPressedDispatcher().b();
                            return;
                        case 1:
                            ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (mz.A(activityAppDetails)) {
                                SceneConfigInfo w = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w.disNotice = ((Switch) view).isChecked();
                                return;
                            } else {
                                try {
                                    activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                                } catch (Exception unused) {
                                }
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                ((Switch) view).setChecked(!r13.isChecked());
                                return;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                            View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                            int i52 = w80.f674a;
                            Activity activity = (Activity) qlVar.d;
                            xk1.z(inflate, "view");
                            u80 m = nv1.m(activity, inflate, true);
                            View findViewById2 = inflate.findViewById(R.id.orientation_default);
                            ((SwitchOptionItemView) findViewById2).setTag(-1);
                            View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                            ((SwitchOptionItemView) findViewById3).setTag(10);
                            View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                            ((SwitchOptionItemView) findViewById4).setTag(13);
                            View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                            ((SwitchOptionItemView) findViewById5).setTag(6);
                            View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                            ((SwitchOptionItemView) findViewById6).setTag(7);
                            pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                            Integer num = (Integer) qlVar.e;
                            if (num != null) {
                                ArrayList arrayList2 = pb1Var.f457a;
                                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (xk1.g(((View) it2.next()).getTag(), num)) {
                                                Iterator it3 = arrayList2.iterator();
                                                while (it3.hasNext()) {
                                                    View view2 = (View) it3.next();
                                                    ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                            inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                            return;
                        case 3:
                            ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    SceneConfigInfo w2 = activityAppDetails.w();
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    w2.aloneLight = ((Switch) view).isChecked();
                                    return;
                                }
                            } catch (Exception unused2) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent);
                            } catch (Exception unused3) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(false);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w3 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w3.gpsOn = ((Switch) view).isChecked();
                            return;
                        case 5:
                            ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            SceneConfigInfo w4 = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w4.showMonitor = ((Switch) view).isChecked();
                            return;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(false);
                            return;
                        case 7:
                            ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                            return;
                        case 8:
                            ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            activityAppDetails.p(true);
                            return;
                        case 9:
                            ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                            boolean isChecked = ((Checkable) view).isChecked();
                            activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                            if (isChecked) {
                                SharedPreferences sharedPreferences2 = activityAppDetails.S;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                    return;
                                } else {
                                    xk1.C1("sceneBlackList");
                                    throw null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = activityAppDetails.S;
                            if (sharedPreferences22 != null) {
                                sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        case 10:
                            ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            if (activityAppDetails.Q) {
                                SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                                ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                                return;
                            } else {
                                int i62 = w80.f674a;
                                String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                                xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                                nv1.H(activityAppDetails, string2, null);
                                return;
                            }
                        case 11:
                            ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var = activityAppDetails.T;
                            sn snVar = new sn(activityAppDetails, pd1Var.c());
                            nd1 b2 = pd1Var.b(activityAppDetails.N);
                            snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                            return;
                        case 12:
                            ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            pd1 pd1Var2 = activityAppDetails.T;
                            sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                            nd1 b22 = pd1Var2.b(activityAppDetails.N);
                            snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                            return;
                        case 13:
                            ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked2 = ((Switch) view).isChecked();
                                    if (isChecked2 && activityAppDetails.r().isChecked()) {
                                        kq1 kq1Var = activityAppDetails.O;
                                        if (kq1Var != null) {
                                            kq1Var.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked2) {
                                        kq1 kq1Var2 = activityAppDetails.O;
                                        if (kq1Var2 != null) {
                                            kq1Var2.b(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var3 = activityAppDetails.O;
                                    if (kq1Var3 != null) {
                                        kq1Var3.i(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent2);
                            } catch (Exception unused5) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        case 14:
                            ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                if (Settings.System.canWrite(activityAppDetails)) {
                                    xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                    boolean isChecked3 = ((Switch) view).isChecked();
                                    if (isChecked3 && activityAppDetails.q().isChecked()) {
                                        kq1 kq1Var4 = activityAppDetails.O;
                                        if (kq1Var4 != null) {
                                            kq1Var4.a(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    if (isChecked3) {
                                        kq1 kq1Var5 = activityAppDetails.O;
                                        if (kq1Var5 != null) {
                                            kq1Var5.c(activityAppDetails.N);
                                            return;
                                        } else {
                                            xk1.C1("immersivePolicyControl");
                                            throw null;
                                        }
                                    }
                                    kq1 kq1Var6 = activityAppDetails.O;
                                    if (kq1Var6 != null) {
                                        kq1Var6.j(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                            try {
                                Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                                Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                                activityAppDetails.startActivity(intent3);
                            } catch (Exception unused7) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        default:
                            ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                            xk1.A(activityAppDetails, "this$0");
                            try {
                                activityAppDetails.A();
                                activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                                return;
                            } catch (Exception unused8) {
                                Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                                return;
                            }
                    }
                }
            });
        }
        d = null;
        if (d != null) {
        }
        if (valueOf == null) {
        }
        seekBar2.setTag(Integer.valueOf(intValue2));
        seekBar2.setProgress(intValue2);
        ((LinearLayout) this.s.a(ex0VarArr[17])).setVisibility(ze0Var.e() ? 0 : 8);
        TextView textView2 = (TextView) this.t.a(ex0VarArr[18]);
        ArrayList c2 = ze0Var.c(this.N);
        ArrayList arrayList2 = new ArrayList();
        it = c2.iterator();
        while (it.hasNext()) {
        }
        textView2.setText(arrayList2.size() <= 2 ? ww.B2(arrayList2.subList(0, 2), ",", null, null, null, 62).concat("…") : ww.B2(arrayList2, ",", null, null, null, 62));
        textView2.setOnClickListener(new zj(this, i9, textView2));
        final int i112 = 11;
        ((TextView) this.x.a(ex0VarArr[22])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i112;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        final int i122 = 12;
        ((TextView) this.v.a(ex0VarArr[20])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i122;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        q().setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i8;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        r().setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i9;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        ((ImageView) this.d.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i10;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        SceneConfigInfo d22 = new fv(this, 2).d(this.N);
        xk1.z(d22, "SceneConfigStore(this).getAppConfig(app)");
        this.P = d22;
        ((Switch) this.G.a(ex0VarArr[31])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        ((TextView) this.B.a(ex0VarArr[26])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i7;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        ((Switch) this.z.a(ex0VarArr[24])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        final int i132 = 4;
        ((Switch) this.A.a(ex0VarArr[25])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i132;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        final int i142 = 5;
        ((Switch) this.H.a(ex0VarArr[32])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i142;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        ((ImageButton) this.J.a(ex0VarArr[34])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i4;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        final int i152 = 7;
        ((ImageButton) this.I.a(ex0VarArr[33])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i152;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
        final int i162 = 8;
        ((ImageButton) this.L.a(ex0VarArr[36])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k4
            public final /* synthetic */ ActivityAppDetails d;

            {
                this.d = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i162;
                int i42 = 1;
                ActivityAppDetails activityAppDetails = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.getOnBackPressedDispatcher().b();
                        return;
                    case 1:
                        ex0[] ex0VarArr22 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (mz.A(activityAppDetails)) {
                            SceneConfigInfo w = activityAppDetails.w();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            w.disNotice = ((Switch) view).isChecked();
                            return;
                        } else {
                            try {
                                activityAppDetails.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                            } catch (Exception unused) {
                            }
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_notic_listing), 0).show();
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                            ((Switch) view).setChecked(!r13.isChecked());
                            return;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        ql qlVar = new ql(activityAppDetails, Integer.valueOf(activityAppDetails.w().screenOrientation), new n4(activityAppDetails, view));
                        View inflate = ((Activity) qlVar.d).getLayoutInflater().inflate(R.layout.dialog_scene_app_orientation, (ViewGroup) null);
                        int i52 = w80.f674a;
                        Activity activity = (Activity) qlVar.d;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activity, inflate, true);
                        View findViewById2 = inflate.findViewById(R.id.orientation_default);
                        ((SwitchOptionItemView) findViewById2).setTag(-1);
                        View findViewById3 = inflate.findViewById(R.id.orientation_sensor_force);
                        ((SwitchOptionItemView) findViewById3).setTag(10);
                        View findViewById4 = inflate.findViewById(R.id.orientation_sensor_auto);
                        ((SwitchOptionItemView) findViewById4).setTag(13);
                        View findViewById5 = inflate.findViewById(R.id.orientation_landscape);
                        ((SwitchOptionItemView) findViewById5).setTag(6);
                        View findViewById6 = inflate.findViewById(R.id.orientation_portrait);
                        ((SwitchOptionItemView) findViewById6).setTag(7);
                        pb1 pb1Var = new pb1(findViewById2, findViewById3, findViewById4, findViewById5, findViewById6);
                        Integer num = (Integer) qlVar.e;
                        if (num != null) {
                            ArrayList arrayList22 = pb1Var.f457a;
                            if (!(arrayList22 instanceof Collection) || !arrayList22.isEmpty()) {
                                Iterator it2 = arrayList22.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (xk1.g(((View) it2.next()).getTag(), num)) {
                                            Iterator it3 = arrayList22.iterator();
                                            while (it3.hasNext()) {
                                                View view2 = (View) it3.next();
                                                ((Checkable) view2).setChecked(xk1.g(view2.getTag(), num));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 18));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m, pb1Var, qlVar, 18));
                        return;
                    case 3:
                        ex0[] ex0VarArr4 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                SceneConfigInfo w2 = activityAppDetails.w();
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                w2.aloneLight = ((Switch) view).isChecked();
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent);
                        } catch (Exception unused3) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(false);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr5 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w3 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w3.gpsOn = ((Switch) view).isChecked();
                        return;
                    case 5:
                        ex0[] ex0VarArr6 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        SceneConfigInfo w4 = activityAppDetails.w();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        w4.showMonitor = ((Switch) view).isChecked();
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr7 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(false);
                        return;
                    case 7:
                        ex0[] ex0VarArr8 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.startActivity(new Intent(activityAppDetails, (Class<?>) ActivityCommandList.class));
                        return;
                    case 8:
                        ex0[] ex0VarArr9 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        activityAppDetails.p(true);
                        return;
                    case 9:
                        ex0[] ex0VarArr10 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Checkable");
                        boolean isChecked = ((Checkable) view).isChecked();
                        activityAppDetails.y().setVisibility(isChecked ? 0 : 8);
                        if (isChecked) {
                            SharedPreferences sharedPreferences2 = activityAppDetails.S;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().remove(activityAppDetails.N).apply();
                                return;
                            } else {
                                xk1.C1("sceneBlackList");
                                throw null;
                            }
                        }
                        SharedPreferences sharedPreferences22 = activityAppDetails.S;
                        if (sharedPreferences22 != null) {
                            sharedPreferences22.edit().putBoolean(activityAppDetails.N, true).apply();
                            return;
                        } else {
                            xk1.C1("sceneBlackList");
                            throw null;
                        }
                    case 10:
                        ex0[] ex0VarArr11 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        if (activityAppDetails.Q) {
                            SharedPreferences sharedPreferences3 = activityAppDetails.getSharedPreferences("powercfg", 0);
                            ql.O(new ql(activityAppDetails, sharedPreferences3.getString(activityAppDetails.N, ""), new o4(sharedPreferences3, view, activityAppDetails)));
                            return;
                        } else {
                            int i62 = w80.f674a;
                            String string2 = activityAppDetails.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppDetails, string2, null);
                            return;
                        }
                    case 11:
                        ex0[] ex0VarArr12 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var = activityAppDetails.T;
                        sn snVar = new sn(activityAppDetails, pd1Var.c());
                        nd1 b2 = pd1Var.b(activityAppDetails.N);
                        snVar.G(b2 != null ? Integer.valueOf(b2.b) : null, new m4(activityAppDetails, r8));
                        return;
                    case 12:
                        ex0[] ex0VarArr13 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        pd1 pd1Var2 = activityAppDetails.T;
                        sn snVar2 = new sn(activityAppDetails, pd1Var2.c());
                        nd1 b22 = pd1Var2.b(activityAppDetails.N);
                        snVar2.G(b22 != null ? Integer.valueOf(b22.f410a) : null, new m4(activityAppDetails, i42));
                        return;
                    case 13:
                        ex0[] ex0VarArr14 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked2 = ((Switch) view).isChecked();
                                if (isChecked2 && activityAppDetails.r().isChecked()) {
                                    kq1 kq1Var = activityAppDetails.O;
                                    if (kq1Var != null) {
                                        kq1Var.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked2) {
                                    kq1 kq1Var2 = activityAppDetails.O;
                                    if (kq1Var2 != null) {
                                        kq1Var2.b(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var3 = activityAppDetails.O;
                                if (kq1Var3 != null) {
                                    kq1Var3.i(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent2.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent2);
                        } catch (Exception unused5) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    case 14:
                        ex0[] ex0VarArr15 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            if (Settings.System.canWrite(activityAppDetails)) {
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked3 = ((Switch) view).isChecked();
                                if (isChecked3 && activityAppDetails.q().isChecked()) {
                                    kq1 kq1Var4 = activityAppDetails.O;
                                    if (kq1Var4 != null) {
                                        kq1Var4.a(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                if (isChecked3) {
                                    kq1 kq1Var5 = activityAppDetails.O;
                                    if (kq1Var5 != null) {
                                        kq1Var5.c(activityAppDetails.N);
                                        return;
                                    } else {
                                        xk1.C1("immersivePolicyControl");
                                        throw null;
                                    }
                                }
                                kq1 kq1Var6 = activityAppDetails.O;
                                if (kq1Var6 != null) {
                                    kq1Var6.j(activityAppDetails.N);
                                    return;
                                } else {
                                    xk1.C1("immersivePolicyControl");
                                    throw null;
                                }
                            }
                        } catch (Exception unused6) {
                        }
                        try {
                            Toast.makeText(activityAppDetails, "请为Scene授予“修改系统设置”权限，以确保“调节”功能能正常运行！", 1).show();
                            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.setData(Uri.fromParts("package", activityAppDetails.getPackageName(), null));
                            activityAppDetails.startActivity(intent3);
                        } catch (Exception unused7) {
                        }
                        Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.scene_need_write_sys_settings), 0).show();
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        ((Switch) view).setChecked(!r13.isChecked());
                        return;
                    default:
                        ex0[] ex0VarArr16 = ActivityAppDetails.Y;
                        xk1.A(activityAppDetails, "this$0");
                        try {
                            activityAppDetails.A();
                            activityAppDetails.startActivity(activityAppDetails.getPackageManager().getLaunchIntentForPackage(activityAppDetails.N));
                            return;
                        } catch (Exception unused8) {
                            Toast.makeText(activityAppDetails.getApplicationContext(), activityAppDetails.getString(R.string.start_app_fail), 0).show();
                            return;
                        }
                }
            }
        });
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        xk1.A(menu, "menu");
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        xk1.A(menuItem, "item");
        if (menuItem.getItemId() == R.id.action_save) {
            B();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        PackageInfo packageInfo;
        super.onResume();
        SharedPreferences sharedPreferences = getSharedPreferences("powercfg", 0);
        try {
            packageInfo = getPackageManager().getPackageInfo(this.N, 0);
        } catch (Exception unused) {
            Toast.makeText(getApplicationContext(), getString(R.string.detail_app_uninstalled), 0).show();
            packageInfo = null;
        }
        if (packageInfo == null) {
            super.finish();
            return;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            super.finish();
            return;
        }
        ex0[] ex0VarArr = Y;
        ((TextView) this.e.a(ex0VarArr[2])).setText(applicationInfo.loadLabel(getPackageManager()));
        ((TextView) this.f.a(ex0VarArr[3])).setText(packageInfo.packageName);
        ((ImageView) this.d.a(ex0VarArr[1])).setImageDrawable(applicationInfo.loadIcon(getPackageManager()));
        TextView textView = (TextView) this.j.a(ex0VarArr[7]);
        ql qlVar = a41.c;
        String string = sharedPreferences.getString(this.N, null);
        if (string == null) {
            string = "";
        }
        textView.setText(ga1.o(string));
        String str = packageInfo.packageName;
        xk1.z(str, "packageInfo.packageName");
        boolean g = xk1.g(this.U.c(str), Boolean.TRUE);
        Switch s = s();
        String str2 = w().packageName;
        xk1.z(str2, "sceneConfigInfo.packageName");
        ze0 ze0Var = this.V;
        s.setTag(Boolean.valueOf(ze0Var.g(str2)));
        ze0Var.getClass();
        int i = 8;
        if (!ze0.h()) {
            ((LinearLayout) this.l.a(ex0VarArr[10])).setVisibility(8);
        } else if (g) {
            Switch s2 = s();
            String str3 = w().packageName;
            xk1.z(str3, "sceneConfigInfo.packageName");
            s2.setChecked(ze0Var.g(str3));
        }
        this.T.getClass();
        fq fqVar = Scene.e;
        String d = sg0.d(nv1.u(), "features/refresh_rate.conf");
        HashMap hashMap = new HashMap();
        xk1.A(d, "path");
        for (String str4 : lx0.d(d).split("\n")) {
            if (str4.contains("=")) {
                String[] split = str4.split("=");
                if (split.length > 1) {
                    hashMap.put(split[0], split[1]);
                } else {
                    hashMap.put(split[0], "");
                }
            }
        }
        if ((hashMap.containsKey("enable") ? (String) hashMap.get("enable") : "0").equals("1")) {
            u().setVisibility(0);
            z();
        } else {
            u().setVisibility(8);
        }
        if (g) {
            v().setVisibility(8);
        } else {
            v().setVisibility(u().getVisibility());
        }
        t().setVisibility((g && s().isChecked()) ? 0 : 8);
        kq1 kq1Var = this.O;
        if (kq1Var == null) {
            xk1.C1("immersivePolicyControl");
            throw null;
        }
        if (kq1Var.e(this.N)) {
            q().setChecked(true);
            r().setChecked(true);
        } else {
            Switch q = q();
            kq1 kq1Var2 = this.O;
            if (kq1Var2 == null) {
                xk1.C1("immersivePolicyControl");
                throw null;
            }
            String str5 = this.N;
            xk1.A(str5, "packageName");
            q.setChecked(kq1Var2.f((String) kq1Var2.e, str5));
            Switch r = r();
            kq1 kq1Var3 = this.O;
            if (kq1Var3 == null) {
                xk1.C1("immersivePolicyControl");
                throw null;
            }
            String str6 = this.N;
            xk1.A(str6, "packageName");
            r.setChecked(kq1Var3.f((String) kq1Var3.f, str6));
        }
        ((Switch) this.G.a(ex0VarArr[31])).setChecked(w().disNotice);
        ((Switch) this.z.a(ex0VarArr[24])).setChecked(w().aloneLight);
        ((Switch) this.A.a(ex0VarArr[25])).setChecked(w().gpsOn);
        ((Switch) this.H.a(ex0VarArr[32])).setChecked(w().showMonitor);
        Switch x = x();
        if (this.S == null) {
            xk1.C1("sceneBlackList");
            throw null;
        }
        x.setChecked(!r3.contains(this.N));
        LinearLayout y = y();
        if (y().getVisibility() == 0 && x().isChecked()) {
            i = 0;
        }
        y.setVisibility(i);
        ((TextView) this.B.a(ex0VarArr[26])).setText(new ql(this, 19).u(Integer.valueOf(w().screenOrientation)));
        C(false);
        C(true);
    }

    public final void p(boolean z) {
        Object obj;
        ArrayList h = new n1(this, 11).h();
        ArrayList arrayList = new ArrayList(sq.Y1(h, 10));
        Iterator it = h.iterator();
        while (it.hasNext()) {
            h30 h30Var = (h30) it.next();
            mj1 mj1Var = new mj1();
            mj1Var.f378a = h30Var.c;
            mj1Var.c = h30Var.d;
            arrayList.add(mj1Var);
        }
        vg1 vg1Var = z ? new vg1(this, 1) : new vg1(this, 0);
        String str = w().packageName;
        xk1.z(str, "sceneConfigInfo.packageName");
        ArrayList b = vg1Var.b(str);
        if (!(!arrayList.isEmpty()) && !(!b.isEmpty())) {
            Toast.makeText(this, getString(R.string.task_none_actions), 0).show();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = b.iterator();
        while (it2.hasNext()) {
            h30 h30Var2 = (h30) it2.next();
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it3.next();
                    if (xk1.g(((mj1) obj).c, h30Var2.d)) {
                        break;
                    }
                }
            }
            mj1 mj1Var2 = (mj1) obj;
            if (mj1Var2 != null) {
                arrayList2.add(mj1Var2);
            }
        }
        if (!(true ^ arrayList.isEmpty())) {
            Toast.makeText(this, getString(R.string.task_none_actions), 0).show();
            return;
        }
        f90 f90Var = new f90(getThemeMode().f553a, new ArrayList(arrayList), new ArrayList(arrayList2), true, new l4(vg1Var, this, z));
        String string = getString(R.string.task_choose_actions);
        xk1.z(string, "getString(R.string.task_choose_actions)");
        f90Var.s0 = string;
        f90Var.X();
        f90Var.W(getSupportFragmentManager(), "custom-action-picker");
    }

    public final Switch q() {
        return (Switch) this.E.a(Y[29]);
    }

    public final Switch r() {
        return (Switch) this.F.a(Y[30]);
    }

    public final Switch s() {
        return (Switch) this.m.a(Y[11]);
    }

    public final LinearLayout t() {
        return (LinearLayout) this.n.a(Y[12]);
    }

    public final LinearLayout u() {
        return (LinearLayout) this.u.a(Y[19]);
    }

    public final LinearLayout v() {
        return (LinearLayout) this.w.a(Y[21]);
    }

    public final SceneConfigInfo w() {
        SceneConfigInfo sceneConfigInfo = this.P;
        if (sceneConfigInfo != null) {
            return sceneConfigInfo;
        }
        xk1.C1("sceneConfigInfo");
        throw null;
    }

    public final Switch x() {
        return (Switch) this.g.a(Y[4]);
    }

    public final LinearLayout y() {
        return (LinearLayout) this.h.a(Y[5]);
    }

    public final void z() {
        nd1 b = this.T.b(this.N);
        gu1 gu1Var = this.v;
        gu1 gu1Var2 = this.x;
        ex0[] ex0VarArr = Y;
        if (b == null) {
            ((TextView) gu1Var2.a(ex0VarArr[22])).setText(getString(R.string._default));
            ((TextView) gu1Var.a(ex0VarArr[20])).setText(getString(R.string._default));
            return;
        }
        ((TextView) gu1Var2.a(ex0VarArr[22])).setText(b.b + "Hz");
        ((TextView) gu1Var.a(ex0VarArr[20])).setText(b.f410a + "Hz");
    }
}
