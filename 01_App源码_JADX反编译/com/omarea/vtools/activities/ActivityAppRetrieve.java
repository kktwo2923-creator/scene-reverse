package com.omarea.vtools.activities;

import a.c00;
import a.ex0;
import a.f;
import a.f30;
import a.fd1;
import a.gu1;
import a.j40;
import a.mz;
import a.p5;
import a.q30;
import a.qi;
import a.sd0;
import a.sl1;
import a.t4;
import a.ta1;
import a.va1;
import a.xk1;
import a.za0;
import a.zx0;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.omarea.common.ui.OverScrollListView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityAppRetrieve extends p5 {
    public static final /* synthetic */ ex0[] k;
    public ta1 g;
    public WeakReference h;
    public PackageManager j;
    public final gu1 d = xk1.o(this, R.id.apps_force_reset);
    public final gu1 e = xk1.o(this, R.id.fab_confirm);
    public final gu1 f = xk1.o(this, R.id.hidden_app);
    public final Handler i = new Handler(Looper.getMainLooper());

    static {
        va1 va1Var = new va1(ActivityAppRetrieve.class, "apps_force_reset", "getApps_force_reset()Landroid/widget/ImageView;");
        fd1.f150a.getClass();
        k = new ex0[]{va1Var, new va1(ActivityAppRetrieve.class, "fab_confirm", "getFab_confirm()Lcom/google/android/material/floatingactionbutton/FloatingActionButton;"), new va1(ActivityAppRetrieve.class, "hidden_app", "getHidden_app()Lcom/omarea/common/ui/OverScrollListView;")};
    }

    public static final void p(ActivityAppRetrieve activityAppRetrieve) {
        qi qiVar;
        activityAppRetrieve.getClass();
        FloatingActionButton floatingActionButton = (FloatingActionButton) activityAppRetrieve.e.a(k[1]);
        WeakReference weakReference = activityAppRetrieve.h;
        floatingActionButton.setVisibility((weakReference == null || (qiVar = (qi) weakReference.get()) == null || !qiVar.d()) ? 8 : 0);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_retrieve);
        setBackArrow();
        PackageManager packageManager = getPackageManager();
        xk1.z(packageManager, "packageManager");
        this.j = packageManager;
        this.g = new ta1(this, null);
        r().addHeaderView(getLayoutInflater().inflate(R.layout.list_header_app, (ViewGroup) null));
        ex0[] ex0VarArr = k;
        final int i = 1;
        final int i2 = 0;
        ((FloatingActionButton) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.r4
            public final /* synthetic */ ActivityAppRetrieve d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qi qiVar;
                int i3 = i2;
                ActivityAppRetrieve activityAppRetrieve = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppRetrieve.k;
                        xk1.A(activityAppRetrieve, "this$0");
                        WeakReference weakReference = activityAppRetrieve.h;
                        if (weakReference != null && (qiVar = (qi) weakReference.get()) != null) {
                            ArrayList c = qiVar.c();
                            if (c.size() > 0) {
                                String B2 = ww.B2(c, "，", null, null, p4.g, 30);
                                int i4 = w80.f674a;
                                String string = activityAppRetrieve.getString(R.string.apps_retrieve_confirm_apps);
                                xk1.z(string, "getString(R.string.apps_retrieve_confirm_apps)");
                                nv1.j(activityAppRetrieve, string, B2, new vp(c, 18, activityAppRetrieve), null);
                                break;
                            }
                        }
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActivityAppRetrieve.k;
                        xk1.A(activityAppRetrieve, "this$0");
                        int i5 = w80.f674a;
                        String string2 = activityAppRetrieve.getString(R.string.apps_retrieve_confirm);
                        xk1.z(string2, "getString(R.string.apps_retrieve_confirm)");
                        nv1.j(activityAppRetrieve, string2, "", new lx(26, activityAppRetrieve), null);
                        break;
                }
            }
        });
        f30 f30Var = f30.f142a;
        boolean g = xk1.g(f30.u(), "root");
        gu1 gu1Var = this.d;
        if (g) {
            ((ImageView) gu1Var.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener(this) { // from class: a.r4
                public final /* synthetic */ ActivityAppRetrieve d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qi qiVar;
                    int i3 = i;
                    ActivityAppRetrieve activityAppRetrieve = this.d;
                    switch (i3) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAppRetrieve.k;
                            xk1.A(activityAppRetrieve, "this$0");
                            WeakReference weakReference = activityAppRetrieve.h;
                            if (weakReference != null && (qiVar = (qi) weakReference.get()) != null) {
                                ArrayList c = qiVar.c();
                                if (c.size() > 0) {
                                    String B2 = ww.B2(c, "，", null, null, p4.g, 30);
                                    int i4 = w80.f674a;
                                    String string = activityAppRetrieve.getString(R.string.apps_retrieve_confirm_apps);
                                    xk1.z(string, "getString(R.string.apps_retrieve_confirm_apps)");
                                    nv1.j(activityAppRetrieve, string, B2, new vp(c, 18, activityAppRetrieve), null);
                                    break;
                                }
                            }
                            break;
                        default:
                            ex0[] ex0VarArr3 = ActivityAppRetrieve.k;
                            xk1.A(activityAppRetrieve, "this$0");
                            int i5 = w80.f674a;
                            String string2 = activityAppRetrieve.getString(R.string.apps_retrieve_confirm);
                            xk1.z(string2, "getString(R.string.apps_retrieve_confirm)");
                            nv1.j(activityAppRetrieve, string2, "", new lx(26, activityAppRetrieve), null);
                            break;
                    }
                }
            });
        } else {
            ((ImageView) gu1Var.a(ex0VarArr[0])).setVisibility(8);
        }
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        getDelegate().f();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        s();
    }

    public final AppInfo q(ApplicationInfo applicationInfo) {
        AppInfo appInfo = new AppInfo();
        PackageManager packageManager = this.j;
        if (packageManager == null) {
            xk1.C1("pm");
            throw null;
        }
        CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) loadLabel);
        appInfo.setAppName(sb.toString());
        String str = applicationInfo.packageName;
        xk1.z(str, "it.packageName");
        appInfo.setPackageName(str);
        appInfo.enabled = Boolean.valueOf(applicationInfo.enabled);
        appInfo.path = applicationInfo.sourceDir;
        return appInfo;
    }

    public final OverScrollListView r() {
        return (OverScrollListView) this.f.a(k[2]);
    }

    public final void s() {
        ta1 ta1Var = this.g;
        if (ta1Var == null) {
            xk1.C1("progressBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        c00 c00Var = za0.b;
        t4 t4Var = new t4(this, null);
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
        f zx0Var = i2 == 2 ? new zx0(O, t4Var) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, t4Var);
    }
}
