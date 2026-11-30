package com.omarea.vtools.activities;

import a.ex0;
import a.f1;
import a.fd1;
import a.fq;
import a.gu1;
import a.ho0;
import a.lx;
import a.nv1;
import a.ou0;
import a.p5;
import a.qu0;
import a.va1;
import a.w4;
import a.w80;
import a.x4;
import a.xk1;
import a.xx1;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.xposed.XposedCheck;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ActivityAppXposedDetails extends p5 {
    public static final /* synthetic */ ex0[] s;
    public xx1 n;
    public xx1 o;
    public boolean p;
    public qu0 q;
    public final gu1 d = xk1.o(this, R.id.app_details_dpi);
    public final gu1 e = xk1.o(this, R.id.app_details_excludetask);
    public final gu1 f = xk1.o(this, R.id.app_details_icon);
    public final gu1 g = xk1.o(this, R.id.app_details_name);
    public final gu1 h = xk1.o(this, R.id.app_details_packagename);
    public final gu1 i = xk1.o(this, R.id.app_details_scrollopt);
    public final gu1 j = xk1.o(this, R.id.app_details_vaddins_notactive);
    public final gu1 k = xk1.o(this, R.id.app_details_vaddins_notinstall);
    public final gu1 l = xk1.o(this, R.id.app_details_web_debug);
    public String m = "";
    public final x4 r = new x4(this);

    static {
        va1 va1Var = new va1(ActivityAppXposedDetails.class, "app_details_dpi", "getApp_details_dpi()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        s = new ex0[]{va1Var, new va1(ActivityAppXposedDetails.class, "app_details_excludetask", "getApp_details_excludetask()Landroid/widget/Switch;"), new va1(ActivityAppXposedDetails.class, "app_details_icon", "getApp_details_icon()Landroid/widget/ImageView;"), new va1(ActivityAppXposedDetails.class, "app_details_name", "getApp_details_name()Landroid/widget/TextView;"), new va1(ActivityAppXposedDetails.class, "app_details_packagename", "getApp_details_packagename()Landroid/widget/TextView;"), new va1(ActivityAppXposedDetails.class, "app_details_scrollopt", "getApp_details_scrollopt()Landroid/widget/Switch;"), new va1(ActivityAppXposedDetails.class, "app_details_vaddins_notactive", "getApp_details_vaddins_notactive()Landroid/widget/TextView;"), new va1(ActivityAppXposedDetails.class, "app_details_vaddins_notinstall", "getApp_details_vaddins_notinstall()Landroid/widget/TextView;"), new va1(ActivityAppXposedDetails.class, "app_details_web_debug", "getApp_details_web_debug()Landroid/widget/Switch;")};
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        try {
            if (this.q != null) {
                unbindService(this.r);
                this.q = null;
            }
        } catch (Exception unused) {
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_xposed_details);
        View findViewById = findViewById(R.id.toolbar);
        xk1.y(findViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) findViewById;
        setSupportActionBar(toolbar);
        f1 supportActionBar = getSupportActionBar();
        xk1.x(supportActionBar);
        supportActionBar.n();
        f1 supportActionBar2 = getSupportActionBar();
        xk1.x(supportActionBar2);
        supportActionBar2.m(true);
        toolbar.setNavigationOnClickListener(new w4(this, 1));
        int i = 4;
        getOnBackPressedDispatcher().a(this, new ho0(this, i));
        xk1.z(getSharedPreferences("global", 0), "getSharedPreferences(Spf…PF, Context.MODE_PRIVATE)");
        if (getIntent() == null) {
            setResult(0, getIntent());
            finish();
            return;
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("app")) {
            setResult(0, getIntent());
            finish();
            return;
        }
        String string = extras.getString("app");
        xk1.x(string);
        this.m = string;
        fq fqVar = Scene.e;
        nv1.E().getBoolean("dynamic_control", false);
        ex0[] ex0VarArr = s;
        ((ImageView) this.f.a(ex0VarArr[2])).setOnClickListener(new w4(this, 2));
        this.n = new xx1(this.m);
        this.o = new xx1(this.m);
        if (r().b >= 96) {
            p().setText(String.valueOf(r().b));
        }
        ((Switch) this.e.a(ex0VarArr[1])).setOnClickListener(new w4(this, 3));
        ((Switch) this.i.a(ex0VarArr[5])).setOnClickListener(new w4(this, i));
        ((Switch) this.l.a(ex0VarArr[8])).setOnClickListener(new w4(this, 5));
        if (XposedCheck.xposedIsRunning()) {
            if (r().b >= 96) {
                p().setText(String.valueOf(r().b));
            } else {
                p().setText(getString(R.string._default));
            }
            p().setOnClickListener(new w4(this, 6));
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        xk1.A(menu, "menu");
        getMenuInflater().inflate(R.menu.save, menu);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        xk1.A(menuItem, "item");
        if (menuItem.getItemId() == R.id.action_save) {
            t();
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|(1:3)(1:66)|4|5|6|(1:8)(1:64)|9|(1:62)(1:12)|13|(4:54|55|56|(7:58|25|(1:27)(1:43)|28|29|30|(2:32|33)(2:35|(2:37|38)(2:39|40))))|15|(2:17|(5:19|(2:48|49)|21|22|(1:24)(2:44|45))(1:52))(1:53)|25|(0)(0)|28|29|30|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0123, code lost:
    
        android.widget.Toast.makeText(getApplicationContext(), getString(com.omarea.vtools.R.string.xp_app_uninstalled), 0).show();
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    @Override // a.p5, a.xm0, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResume() {
        int i;
        super.onResume();
        boolean xposedIsRunning = XposedCheck.xposedIsRunning();
        ex0[] ex0VarArr = s;
        ex0 ex0Var = ex0VarArr[6];
        gu1 gu1Var = this.j;
        int i2 = 0;
        ((TextView) gu1Var.a(ex0Var)).setVisibility(xposedIsRunning ? 8 : 0);
        try {
            boolean z = getPackageManager().getPackageInfo("com.omarea.vaddin", 0) != null;
            this.p = z;
            xposedIsRunning = xposedIsRunning && z;
        } catch (Exception unused) {
            this.p = false;
        }
        ex0 ex0Var2 = ex0VarArr[7];
        gu1 gu1Var2 = this.k;
        ((TextView) gu1Var2.a(ex0Var2)).setOnClickListener(new w4(this, i2));
        PackageInfo packageInfo = null;
        if (this.p) {
            try {
                i = getPackageManager().getPackageInfo("com.omarea.vaddin", 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                i = 0;
            }
            if (i < getResources().getInteger(R.integer.addin_minimum_version)) {
                s();
                ((TextView) gu1Var.a(ex0VarArr[6])).setVisibility(!XposedCheck.xposedIsRunning() ? 8 : 0);
                p().setEnabled(xposedIsRunning);
                ((Switch) this.e.a(ex0VarArr[1])).setEnabled(xposedIsRunning);
                ((Switch) this.i.a(ex0VarArr[5])).setEnabled(xposedIsRunning);
                ((Switch) this.l.a(ex0VarArr[8])).setEnabled(xposedIsRunning);
                packageInfo = getPackageManager().getPackageInfo(this.m, 0);
                if (packageInfo != null) {
                    finish();
                    return;
                }
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null) {
                    finish();
                    return;
                }
                ((TextView) this.g.a(ex0VarArr[3])).setText(applicationInfo.loadLabel(getPackageManager()));
                ((TextView) this.h.a(ex0VarArr[4])).setText(packageInfo.packageName);
                ((ImageView) this.f.a(ex0VarArr[2])).setImageDrawable(applicationInfo.loadIcon(getPackageManager()));
                return;
            }
        }
        if (this.p) {
            ((TextView) gu1Var2.a(ex0VarArr[7])).setVisibility(8);
            qu0 qu0Var = this.q;
            if (qu0Var == null) {
                if (qu0Var != null) {
                    try {
                        unbindService(this.r);
                        this.q = null;
                    } catch (Exception unused2) {
                    }
                }
                try {
                    Intent intent = new Intent();
                    intent.setAction("com.omarea.vaddin.ConfigUpdateService");
                    intent.setComponent(new ComponentName("com.omarea.vaddin", "com.omarea.vaddin.ConfigUpdateService"));
                    if (!bindService(intent, this.r, 1)) {
                        throw new Exception("");
                    }
                } catch (Exception unused3) {
                    Toast.makeText(getApplicationContext(), getString(R.string.xp_self_start_fail), 1).show();
                }
            } else {
                u();
            }
        } else {
            ((TextView) gu1Var2.a(ex0VarArr[7])).setVisibility(0);
        }
        ((TextView) gu1Var.a(ex0VarArr[6])).setVisibility(!XposedCheck.xposedIsRunning() ? 8 : 0);
        p().setEnabled(xposedIsRunning);
        ((Switch) this.e.a(ex0VarArr[1])).setEnabled(xposedIsRunning);
        ((Switch) this.i.a(ex0VarArr[5])).setEnabled(xposedIsRunning);
        ((Switch) this.l.a(ex0VarArr[8])).setEnabled(xposedIsRunning);
        packageInfo = getPackageManager().getPackageInfo(this.m, 0);
        if (packageInfo != null) {
        }
    }

    public final TextView p() {
        return (TextView) this.d.a(s[0]);
    }

    public final xx1 q() {
        xx1 xx1Var = this.o;
        if (xx1Var != null) {
            return xx1Var;
        }
        xk1.C1("originConfig");
        throw null;
    }

    public final xx1 r() {
        xx1 xx1Var = this.n;
        if (xx1Var != null) {
            return xx1Var;
        }
        xk1.C1("sceneConfigInfo");
        throw null;
    }

    public final void s() {
        int i = w80.f674a;
        Context context = getContext();
        String string = getString(R.string.scene_addin_miss);
        xk1.z(string, "getString(R.string.scene_addin_miss)");
        String string2 = getString(R.string.scene_addin_miss_desc);
        xk1.z(string2, "getString(R.string.scene_addin_miss_desc)");
        nv1.a0(context, string, string2, new lx(27, this), null, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[Catch: Exception -> 0x0093, TRY_LEAVE, TryCatch #0 {Exception -> 0x0093, blocks: (B:2:0x0000, B:4:0x000f, B:6:0x001d, B:8:0x002b, B:11:0x003a, B:12:0x004a, B:14:0x004e, B:19:0x0042), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        try {
            if (r().b == q().b && r().c == q().c && r().d == q().d && r().e == q().e) {
                setResult(0, getIntent());
                if (this.q == null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("dpi", r().b);
                    jSONObject.put("excludeRecent", r().c);
                    jSONObject.put("smoothScroll", r().d);
                    jSONObject.put("webDebug", r().e);
                    String jSONObject2 = jSONObject.toString(0);
                    qu0 qu0Var = this.q;
                    xk1.x(qu0Var);
                    ((ou0) qu0Var).d(r().f732a, jSONObject2);
                    return;
                }
                return;
            }
            setResult(-1, getIntent());
            if (this.q == null) {
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void u() {
        int i;
        if (this.q != null) {
            try {
                int integer = getResources().getInteger(R.integer.addin_minimum_version);
                try {
                    i = getPackageManager().getPackageInfo("com.omarea.vaddin", 0).versionCode;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    i = 0;
                }
                if (integer > i) {
                    if (this.q != null) {
                        unbindService(this.r);
                        this.q = null;
                    }
                    s();
                    return;
                }
                qu0 qu0Var = this.q;
                xk1.x(qu0Var);
                JSONObject jSONObject = new JSONObject(((ou0) qu0Var).b(this.m));
                Iterator<String> keys = jSONObject.keys();
                xk1.z(keys, "config.keys()");
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null) {
                        switch (next.hashCode()) {
                            case -743846049:
                                if (!next.equals("webDebug")) {
                                    break;
                                } else {
                                    r().e = jSONObject.getBoolean(next);
                                    q().e = r().e;
                                    break;
                                }
                            case 99677:
                                if (!next.equals("dpi")) {
                                    break;
                                } else {
                                    r().b = jSONObject.getInt(next);
                                    q().b = r().b;
                                    break;
                                }
                            case 539018453:
                                if (!next.equals("excludeRecent")) {
                                    break;
                                } else {
                                    r().c = jSONObject.getBoolean(next);
                                    q().c = r().c;
                                    break;
                                }
                            case 848088603:
                                if (!next.equals("smoothScroll")) {
                                    break;
                                } else {
                                    r().d = jSONObject.getBoolean(next);
                                    q().d = r().d;
                                    break;
                                }
                        }
                    }
                }
                ex0[] ex0VarArr = s;
                ((Switch) this.i.a(ex0VarArr[5])).setChecked(r().d);
                ((Switch) this.e.a(ex0VarArr[1])).setChecked(r().c);
                ((Switch) this.l.a(ex0VarArr[8])).setChecked(r().e);
                if (r().b >= 96) {
                    p().setText(String.valueOf(r().b));
                } else {
                    p().setText("默认");
                }
            } catch (Exception unused) {
                Toast.makeText(getApplicationContext(), getString(R.string.scene_addin_sync_fail), 0).show();
            }
        }
    }
}
