package com.omarea.vtools.activities;

import a.a11;
import a.ag;
import a.am1;
import a.c00;
import a.cd1;
import a.dl1;
import a.ex0;
import a.f;
import a.f30;
import a.fc0;
import a.fd1;
import a.fg;
import a.fq;
import a.gg;
import a.gu1;
import a.hg;
import a.j40;
import a.k30;
import a.kz;
import a.ls1;
import a.m00;
import a.mz;
import a.ng;
import a.nv1;
import a.o80;
import a.pc0;
import a.pm;
import a.q30;
import a.rv;
import a.sd0;
import a.sg0;
import a.sl1;
import a.ta1;
import a.tg;
import a.to1;
import a.u80;
import a.ug;
import a.ur1;
import a.va1;
import a.w80;
import a.x5;
import a.xf;
import a.xk1;
import a.yf;
import a.yl1;
import a.ym1;
import a.za0;
import a.zb;
import a.zf;
import a.zl;
import a.zx0;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.services.KeepAliveService;
import java.util.Iterator;
import java.util.Locale;
import java.util.Timer;

/* loaded from: classes.dex */
public final class ActivityStartSplash extends pm {
    public static final fc0 q;
    public static final /* synthetic */ ex0[] r;
    public static boolean s;
    public final gu1 c = xk1.o(this, R.id.mode_adb);
    public final gu1 d = xk1.o(this, R.id.mode_basic);
    public final gu1 e = xk1.o(this, R.id.mode_root);
    public final gu1 f = xk1.o(this, R.id.start_state_text);
    public final gu1 g = xk1.o(this, R.id.footer_menu);
    public final gu1 h = xk1.o(this, R.id.splash_bg);
    public final gu1 i = xk1.o(this, R.id.splash_title);
    public final gu1 j = xk1.o(this, R.id.working_mode);
    public final ym1 k = new ym1(new ng(this, 2));
    public final ym1 l = new ym1(new ng(this, 0));
    public final ym1 m = new ym1(new ng(this, 1));
    public final long n = System.currentTimeMillis();
    public String o = "";
    public final String p = "/storage/emulated/0/Android/data/com.omarea.vtools/up.sh";

    static {
        va1 va1Var = new va1(ActivityStartSplash.class, "mode_adb", "getMode_adb()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        r = new ex0[]{va1Var, new va1(ActivityStartSplash.class, "mode_basic", "getMode_basic()Landroid/widget/LinearLayout;"), new va1(ActivityStartSplash.class, "mode_root", "getMode_root()Landroid/widget/LinearLayout;"), new va1(ActivityStartSplash.class, "start_state_text", "getStart_state_text()Landroid/widget/TextView;"), new va1(ActivityStartSplash.class, "footer_menu", "getFooter_menu()Landroid/widget/LinearLayout;"), new va1(ActivityStartSplash.class, "splash_bg", "getSplash_bg()Landroid/widget/ImageView;"), new va1(ActivityStartSplash.class, "splash_title", "getSplash_title()Landroid/widget/LinearLayout;"), new va1(ActivityStartSplash.class, "working_mode", "getWorking_mode()Landroid/widget/LinearLayout;")};
        q = new fc0(22, 0);
    }

    public static final Object h(ActivityStartSplash activityStartSplash, kz kzVar) {
        activityStartSplash.getClass();
        Object a2 = new rv(activityStartSplash, new xf(activityStartSplash, 1), new xf(activityStartSplash, 2)).a(kzVar);
        return a2 == m00.c ? a2 : ur1.f627a;
    }

    public static final Object i(ActivityStartSplash activityStartSplash, kz kzVar) {
        activityStartSplash.getClass();
        fq fqVar = Scene.e;
        nv1.P("working_mode", "root");
        j40 j40Var = za0.f763a;
        Object L1 = q30.L1(a11.f10a, new ug(activityStartSplash, null), kzVar);
        return L1 == m00.c ? L1 : ur1.f627a;
    }

    @Override // a.pm, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xk1.A(context, "newBase");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale != null && xk1.g(locale.getLanguage(), "zh")) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.SIMPLIFIED_CHINESE);
            context = context.createConfigurationContext(configuration);
            xk1.z(context, "context.createConfigurationContext(config)");
        }
        super.attachBaseContext(context);
    }

    public final void j() {
        fq fqVar = Scene.e;
        String F = nv1.F("working_mode", "");
        String F2 = nv1.F("scene1_contract", "");
        if (F == null || F.length() == 0 || !xk1.g(F, F2)) {
            n();
        } else {
            t(new zb(F, 6, this));
        }
    }

    public final void k() {
        zl.e();
        mz.U(this);
        r().setText(getString(R.string.scene_permissions));
        fq fqVar = Scene.e;
        if (xk1.g(nv1.F("scene1_contract", ""), "adb")) {
            q30.K0(q30.b(za0.b), null, new fg(this, null), 3);
        } else {
            s("adb");
        }
    }

    public final void l() {
        zl.e();
        mz.U(this);
        f30 f30Var = f30.f142a;
        if (!xk1.g(f30.u(), "basic")) {
            q30.r1(new gg(2, null));
        }
        u();
    }

    public final void m() {
        r().setText(getString(R.string.scene_permissions));
        fq fqVar = Scene.e;
        if (!xk1.g(nv1.F("scene1_contract", ""), "root")) {
            s("root");
            return;
        }
        c00 c00Var = za0.b;
        hg hgVar = new hg(this, null);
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
        f zx0Var = i2 == 2 ? new zx0(O, hgVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, hgVar);
    }

    public final void n() {
        int i = 1;
        boolean z = !new ls1(this).a();
        gu1 gu1Var = this.e;
        ex0[] ex0VarArr = r;
        int i2 = 2;
        if (z) {
            ((LinearLayout) gu1Var.a(ex0VarArr[2])).setVisibility(8);
        }
        r().setText(getString(R.string.scene_working_mode));
        ex0 ex0Var = ex0VarArr[7];
        gu1 gu1Var2 = this.j;
        if (((LinearLayout) gu1Var2.a(ex0Var)).getVisibility() != 0) {
            ((LinearLayout) gu1Var2.a(ex0VarArr[7])).setVisibility(0);
        }
        ((LinearLayout) this.d.a(ex0VarArr[1])).setOnClickListener(new yf(this, i));
        ((LinearLayout) this.c.a(ex0VarArr[0])).setOnClickListener(new yf(this, i2));
        ((LinearLayout) gu1Var.a(ex0VarArr[2])).setOnClickListener(new yf(this, 3));
    }

    public final LinearLayout o() {
        return (LinearLayout) this.g.a(r[4]);
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        to1.e(this);
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("port")) {
            String stringExtra = getIntent().getStringExtra("port");
            if (stringExtra == null) {
                stringExtra = "";
            }
            Integer Z1 = yl1.Z1(stringExtra);
            if (Z1 != null) {
                int intValue = Z1.intValue();
                ym1 ym1Var = ls1.b;
                nv1.w().f236a = intValue;
                f30 f30Var = f30.f142a;
                if (1 <= intValue && intValue < 65535) {
                    f30.c = intValue;
                }
            }
        }
        setContentView(R.layout.activity_start_splash);
        int i = 0;
        o().postDelayed(new xf(this, i), 750L);
        fq fqVar = Scene.e;
        new pc0(nv1.u()).a(false);
        if (nv1.E().contains("agreement_v6")) {
            j();
        } else {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_user_agreement, (ViewGroup) null);
            int i2 = w80.f674a;
            xk1.z(inflate, "view");
            u80 m = nv1.m(this, inflate, false);
            WebView webView = (WebView) inflate.findViewById(R.id.agreement_content);
            webView.setWebViewClient(new tg());
            webView.loadUrl("http://vtools.omarea.com/scene-policy.html");
            ((Button) inflate.findViewById(R.id.btn_cancel)).setOnClickListener(new yf(this, i));
            ((Button) inflate.findViewById(R.id.btn_confirm)).setOnClickListener(new zf(m, this, i));
        }
        if (nv1.E().getBoolean("daemon_auto", false)) {
            Context applicationContext = getApplicationContext();
            xk1.z(applicationContext, "applicationContext");
            ComponentName componentName = new ComponentName(nv1.u(), (Class<?>) KeepAliveService.class);
            Object systemService = applicationContext.getSystemService("activity");
            xk1.y(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            if (((ActivityManager) systemService).getRunningServiceControlPanel(componentName) != null) {
                return;
            }
            Context applicationContext2 = getApplicationContext();
            xk1.z(applicationContext2, "applicationContext");
            Object systemService2 = applicationContext2.getSystemService("accessibility");
            xk1.y(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService2).getEnabledAccessibilityServiceList(-1).iterator();
            while (it.hasNext()) {
                String id = it.next().getId();
                xk1.z(id, "serviceInfo.id");
                if (am1.e2(id, "AccessibilitySceneMode", false)) {
                    return;
                }
            }
            startForegroundService(new Intent(getApplicationContext(), (Class<?>) KeepAliveService.class));
        }
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Log.d("Scene", ">>>>启动耗时" + (System.currentTimeMillis() - this.n));
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        ((ta1) this.k.a()).a();
        super.onPause();
    }

    public final ImageView p() {
        return (ImageView) this.h.a(r[5]);
    }

    public final LinearLayout q() {
        return (LinearLayout) this.i.a(r[6]);
    }

    public final TextView r() {
        return (TextView) this.f.a(r[3]);
    }

    public final void s(String str) {
        View inflate = getLayoutInflater().inflate((xk1.g(str, "root") || xk1.g(str, "adb")) ? R.layout.dialog_danger_agreement : R.layout.dialog_basic_agreement, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.confirm_message)).setText(xk1.g(str, "root") ? getString(R.string.scene_contract_root) : xk1.g(str, "adb") ? getString(R.string.scene_contract_adb) : getString(R.string.scene_contract_basic));
        int i = w80.f674a;
        u80 m = nv1.m(this, inflate, false);
        Button button = (Button) inflate.findViewById(R.id.btn_confirm);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.agreement);
        Timer timer = new Timer("SplashTimeout");
        cd1 cd1Var = new cd1();
        int i2 = 3;
        cd1Var.c = xk1.g(str, "root") ? 9 : xk1.g(str, "adb") ? 3 : 1;
        cd1 cd1Var2 = new cd1();
        timer.schedule(new x5(cd1Var, button, timer, this, 1), 0L, 1000L);
        m.b.add(new o80(i2, timer));
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new zf(m, this, 1));
        button.setOnClickListener(new ag(switchOptionItemView, cd1Var, cd1Var2, m, str, this, 0));
    }

    public final void t(Runnable runnable) {
        String d = sg0.d(this, "busybox");
        if (!dl1.w(d)) {
            AssetManager assets = getAssets();
            xk1.z(assets, "assets");
            if (!xk1.g(sg0.g(assets, "toolkit/busybox", "busybox", this), d)) {
                return;
            }
        }
        String a2 = new k30(this).a();
        if (a2 == null) {
            fq fqVar = Scene.e;
            nv1.Y("Unable to extract file!", 0);
            return;
        }
        this.o = a2;
        f30 f30Var = f30.f142a;
        ym1 ym1Var = ls1.b;
        f30.F(a2, nv1.w());
        runnable.run();
    }

    public final void u() {
        r().setText("Completed!");
        startActivity(new Intent(getApplicationContext(), (Class<?>) ActivityMain.class));
        s = true;
        finish();
    }
}
