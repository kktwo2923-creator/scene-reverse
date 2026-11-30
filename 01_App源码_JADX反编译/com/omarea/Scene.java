package com.omarea;

import a.a91;
import a.cv;
import a.f30;
import a.fq;
import a.ga1;
import a.ge0;
import a.gv;
import a.ig1;
import a.k30;
import a.kg1;
import a.ls1;
import a.m30;
import a.mg1;
import a.ng1;
import a.ni1;
import a.ns;
import a.nv1;
import a.og1;
import a.oi1;
import a.pg1;
import a.q30;
import a.qg1;
import a.qi1;
import a.sg0;
import a.t30;
import a.xg1;
import a.xk1;
import a.ym1;
import a.z30;
import a.za0;
import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.omarea.data.customer.BatteryReceiver;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Scene extends Application {
    public static fq e;
    public static AccessibilitySceneMode f;
    public static Application h;
    public static Activity i;
    public static String j;
    public Context c;
    public Context d;
    public static final Handler g = new Handler(Looper.getMainLooper());
    public static final ym1 k = new ym1(ig1.f);
    public static final ym1 l = new ym1(ig1.e);

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        this.c = context;
        boolean z = false;
        t30 t30Var = null;
        if (context != null) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            if (locale != null && xk1.g(locale.getLanguage(), "zh")) {
                Configuration configuration = new Configuration(context.getResources().getConfiguration());
                configuration.setLocale(Locale.SIMPLIFIED_CHINESE);
                context = context.createConfigurationContext(configuration);
                xk1.z(context, "context.createConfigurationContext(config)");
            }
        } else {
            context = null;
        }
        this.d = context;
        super.attachBaseContext(context);
        h = this;
        String packageName = getPackageName();
        xk1.z(packageName, "this.packageName");
        j = packageName;
        String string = nv1.E().getString("su_alias7", "");
        int i2 = 2;
        if (string != null && string.length() != 0) {
            if (Build.VERSION.SDK_INT >= 30 && xk1.g(string, "su")) {
                q30.K0(q30.b(za0.b), null, new kg1(2, null), 3);
            }
            q30.U = string;
        }
        f30 f30Var = f30.f142a;
        String D = nv1.D(this, getApplicationInfo().packageName);
        xk1.z(D, "SignTool().getSignature(context)");
        f30.f = D;
        xk1.z(D.getBytes(gv.f197a), "this as java.lang.String).getBytes(charset)");
        String a2 = new k30(this).a();
        if (a2 != null) {
            ym1 ym1Var = ls1.b;
            f30.F(a2, nv1.w());
        }
        new xg1().m(false);
        f30.E(Boolean.valueOf(nv1.t("daemon_alive", false)));
        mg1 mg1Var = new mg1();
        Object systemService = nv1.u().getSystemService("notification");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        mg1Var.f376a = (NotificationManager) systemService;
        f30.g = mg1Var;
        SharedPreferences sharedPreferences = getSharedPreferences("daemon-info", 0);
        if (!xk1.g(sharedPreferences.getString("version", ""), f30.d)) {
            f30.h = true;
            sharedPreferences.edit().putString("version", f30.d).apply();
        }
        String str = sg0.f545a;
        String string2 = getString(R.string.config_toolkit_install_path);
        xk1.z(string2, "getString(R.string.config_toolkit_install_path)");
        String d = sg0.d(this, string2);
        try {
            File file = new File(d);
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (Exception unused) {
        }
        q30.R = d;
        ga1.t();
        String string3 = nv1.E().getString("random_id2", "");
        if (string3 == null) {
            string3 = "";
        }
        if (string3.length() == 0) {
            q30.r1(new ng1(2, null));
        } else {
            String F = nv1.F("working_mode", "");
            if (string3.length() > 0 && xk1.g(F, "root")) {
                q30.r1(new og1(F, null));
            }
            f30 f30Var2 = f30.f142a;
            f30.e = string3;
            if (f30.x == 3) {
                f30.g(string3);
            }
        }
        qi1 qi1Var = new qi1();
        qi1Var.f489a = this;
        Context applicationContext = getApplicationContext() != null ? getApplicationContext() : this;
        applicationContext.registerReceiver(qi1Var, new IntentFilter("android.intent.action.SCREEN_OFF"));
        applicationContext.registerReceiver(qi1Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        applicationContext.registerReceiver(qi1Var, new IntentFilter("android.intent.action.SCREEN_ON"));
        applicationContext.registerReceiver(qi1Var, new IntentFilter("android.intent.action.USER_PRESENT"));
        z30 z30Var = za0.b;
        q30.K0(q30.b(z30Var), null, new oi1(qi1Var, null), 3);
        ns nsVar = new ns(this);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BOOT_COMPLETED");
        Context context2 = nsVar.f418a;
        context2.registerReceiver(nsVar, intentFilter);
        context2.registerReceiver(nsVar, new IntentFilter("android.intent.action.ACTION_POWER_CONNECTED"));
        context2.registerReceiver(nsVar, new IntentFilter("android.intent.action.ACTION_POWER_DISCONNECTED"));
        context2.registerReceiver(nsVar, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        context2.registerReceiver(nsVar, new IntentFilter("android.intent.action.BATTERY_LOW"));
        ArrayList arrayList = ge0.f180a;
        ge0.c(new BatteryReceiver(this, z, i2, t30Var));
        ge0.c(new cv(this));
        ge0.c(new a91(this));
        ge0.c(new m30());
        q30.K0(q30.b(z30Var), null, new pg1(2, null), 3);
        ge0.c(new ni1(nv1.u()));
        e = new fq(this);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Context context = this.d;
        Resources resources = context != null ? context.getResources() : null;
        if (resources != null) {
            return resources;
        }
        Resources resources2 = super.getResources();
        xk1.z(resources2, "super.getResources()");
        return resources2;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Context context = this.c;
        if (context != null) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            if (locale != null && xk1.g(locale.getLanguage(), "zh")) {
                Configuration configuration2 = new Configuration(context.getResources().getConfiguration());
                configuration2.setLocale(Locale.SIMPLIFIED_CHINESE);
                context = context.createConfigurationContext(configuration2);
                xk1.z(context, "context.createConfigurationContext(config)");
            }
        } else {
            context = null;
        }
        this.d = context;
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new qg1());
    }
}
