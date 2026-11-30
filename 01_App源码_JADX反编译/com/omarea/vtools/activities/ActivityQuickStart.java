package com.omarea.vtools.activities;

import a.Cif;
import a.ex0;
import a.fd1;
import a.gf;
import a.gu1;
import a.hf;
import a.i2;
import a.q30;
import a.rv;
import a.va1;
import a.xk1;
import a.za0;
import android.app.ActionBar;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ActivityQuickStart extends Activity {
    public static final /* synthetic */ ex0[] f;
    public final gu1 c = xk1.o(this, R.id.start_state_text);
    public String d;
    public String e;

    static {
        va1 va1Var = new va1(ActivityQuickStart.class, "start_state_text", "getStart_state_text()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        f = new ex0[]{va1Var};
    }

    public final String a() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        xk1.C1("appPackageName");
        throw null;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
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

    public final TextView b() {
        return (TextView) this.c.a(f[0]);
    }

    public final void c() {
        PackageManager packageManager = getPackageManager();
        ApplicationInfo applicationInfo = null;
        try {
        } catch (Exception unused) {
            b().setText(getString(R.string.freezer_qs_start_fail));
        }
        if (this.e == null) {
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(a());
            if (launchIntentForPackage != null) {
                q30.K0(q30.b(za0.f763a), null, new hf(launchIntentForPackage, this, null), 3);
                return;
            }
            try {
                applicationInfo = packageManager.getApplicationInfo(a(), 0);
            } catch (Exception unused2) {
            }
            b().setText(applicationInfo == null ? getString(R.string.freezer_qs_uninstalled) : getString(R.string.freezer_qs_start_fail));
            return;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        String a2 = a();
        String str = this.e;
        xk1.x(str);
        intent.setComponent(new ComponentName(a2, str));
        intent.setFlags(268500992);
        q30.K0(q30.b(za0.f763a), null, new Cif(intent, this, null), 3);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ApplicationInfo applicationInfo;
        super.onCreate(bundle);
        setContentView(R.layout.activity_quick_start);
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
        View decorView = getWindow().getDecorView();
        xk1.z(decorView, "window.decorView");
        decorView.setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("packageName")) {
            b().setText(getString(R.string.freezer_qs_invalid));
            return;
        }
        String string = extras.getString("packageName");
        xk1.x(string);
        this.d = string;
        if (extras.containsKey("className")) {
            String string2 = extras.getString("className");
            xk1.x(string2);
            this.e = string2;
        }
        try {
            applicationInfo = getPackageManager().getApplicationInfo(a(), 0);
        } catch (Exception unused) {
            applicationInfo = null;
        }
        if (applicationInfo != null && applicationInfo.enabled && (applicationInfo.flags & 1073741824) == 0) {
            c();
        } else {
            q30.K0(q30.b(za0.b), null, new gf(new rv(this, new i2(this, a()), null), null), 3);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        finish();
    }
}
