package com.omarea.vtools.activities;

import a.am1;
import a.ex0;
import a.fd1;
import a.fq;
import a.gu1;
import a.nv1;
import a.p5;
import a.ta1;
import a.va1;
import a.xk1;
import a.zj;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAutoClick;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ActivityAutoClick extends p5 {
    public static final /* synthetic */ ex0[] m;
    public final gu1 d = xk1.o(this, R.id.ad_skip_blacklist);
    public final gu1 e = xk1.o(this, R.id.nav_scene_service_not_active);
    public final gu1 f = xk1.o(this, R.id.settings_auto_allow);
    public final gu1 g = xk1.o(this, R.id.settings_auto_install);
    public final gu1 h = xk1.o(this, R.id.settings_quickly_grant);
    public final gu1 i = xk1.o(this, R.id.settings_skip_ad);
    public final gu1 j = xk1.o(this, R.id.settings_skip_ad_panel);
    public final gu1 k = xk1.o(this, R.id.settings_skip_ad_precise);
    public ta1 l;

    static {
        va1 va1Var = new va1(ActivityAutoClick.class, "ad_skip_blacklist", "getAd_skip_blacklist()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        m = new ex0[]{va1Var, new va1(ActivityAutoClick.class, "nav_scene_service_not_active", "getNav_scene_service_not_active()Landroid/view/View;"), new va1(ActivityAutoClick.class, "settings_auto_allow", "getSettings_auto_allow()Landroid/widget/Switch;"), new va1(ActivityAutoClick.class, "settings_auto_install", "getSettings_auto_install()Landroid/widget/Switch;"), new va1(ActivityAutoClick.class, "settings_quickly_grant", "getSettings_quickly_grant()Landroid/widget/Switch;"), new va1(ActivityAutoClick.class, "settings_skip_ad", "getSettings_skip_ad()Landroid/widget/Switch;"), new va1(ActivityAutoClick.class, "settings_skip_ad_panel", "getSettings_skip_ad_panel()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityAutoClick.class, "settings_skip_ad_precise", "getSettings_skip_ad_precise()Landroid/widget/Switch;")};
    }

    public static void p(Switch r2, SharedPreferences sharedPreferences, String str) {
        r2.setChecked(sharedPreferences.getBoolean(str, false));
        r2.setOnClickListener(new zj(sharedPreferences, 15, str));
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_auto_click);
        setBackArrow();
        this.l = new ta1(this, null);
        ex0[] ex0VarArr = m;
        Switch r0 = (Switch) this.g.a(ex0VarArr[3]);
        fq fqVar = Scene.e;
        p(r0, nv1.E(), "is_auto_install");
        p((Switch) this.f.a(ex0VarArr[2]), nv1.E(), "is_auto_allow");
        ex0 ex0Var = ex0VarArr[5];
        gu1 gu1Var = this.i;
        p((Switch) gu1Var.a(ex0Var), nv1.E(), "is_skip_ad");
        ex0 ex0Var2 = ex0VarArr[7];
        gu1 gu1Var2 = this.k;
        p((Switch) gu1Var2.a(ex0Var2), nv1.E(), "is_skip_ad_precise2");
        p((Switch) this.h.a(ex0VarArr[4]), nv1.E(), "quickly_grant");
        ((Switch) gu1Var.a(ex0VarArr[5])).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: a.j5
            public final /* synthetic */ ActivityAutoClick b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ft0 ft0Var = ft0.c;
                int i = r2;
                ActivityAutoClick activityAutoClick = this.b;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        xk1.A(compoundButton, "<anonymous parameter 0>");
                        if (z) {
                            fq fqVar2 = Scene.e;
                            if (nv1.E().getBoolean("is_skip_ad_precise2", false)) {
                                Context context = activityAutoClick.getContext();
                                xk1.A(context, "context");
                                q30.K0(ft0Var, za0.b, new br(true, context, null), 2);
                                break;
                            }
                        }
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        xk1.A(compoundButton, "<anonymous parameter 0>");
                        if (z) {
                            Context context2 = activityAutoClick.getContext();
                            xk1.A(context2, "context");
                            q30.K0(ft0Var, za0.b, new br(true, context2, null), 2);
                            break;
                        }
                        break;
                }
            }
        });
        final int i = 1;
        ((Switch) gu1Var2.a(ex0VarArr[7])).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: a.j5
            public final /* synthetic */ ActivityAutoClick b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ft0 ft0Var = ft0.c;
                int i2 = i;
                ActivityAutoClick activityAutoClick = this.b;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        xk1.A(compoundButton, "<anonymous parameter 0>");
                        if (z) {
                            fq fqVar2 = Scene.e;
                            if (nv1.E().getBoolean("is_skip_ad_precise2", false)) {
                                Context context = activityAutoClick.getContext();
                                xk1.A(context, "context");
                                q30.K0(ft0Var, za0.b, new br(true, context, null), 2);
                                break;
                            }
                        }
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        xk1.A(compoundButton, "<anonymous parameter 0>");
                        if (z) {
                            Context context2 = activityAutoClick.getContext();
                            xk1.A(context2, "context");
                            q30.K0(ft0Var, za0.b, new br(true, context2, null), 2);
                            break;
                        }
                        break;
                }
            }
        });
        ((LinearLayout) this.d.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener(this) { // from class: a.k5
            public final /* synthetic */ ActivityAutoClick d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = r2;
                final ActivityAutoClick activityAutoClick = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        ta1 ta1Var = activityAutoClick.l;
                        if (ta1Var == null) {
                            xk1.C1("processBarDialog");
                            throw null;
                        }
                        ta1.c(ta1Var);
                        final int i3 = 0;
                        new Thread(new Runnable() { // from class: a.l5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i3;
                                ActivityAutoClick activityAutoClick2 = activityAutoClick;
                                switch (i4) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        ex0[] ex0VarArr3 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        SharedPreferences sharedPreferences = activityAutoClick2.getContext().getSharedPreferences("AUTO_SKIP_BLACKLIST", 0);
                                        List<AppInfo> L2 = ww.L2(new sp(activityAutoClick2.getContext(), false).f(), new vz(21));
                                        ArrayList arrayList = new ArrayList(sq.Y1(L2, 10));
                                        for (AppInfo appInfo : L2) {
                                            appInfo.setSelected(sharedPreferences.getBoolean(appInfo.getPackageName(), false));
                                            arrayList.add(appInfo);
                                        }
                                        fq fqVar2 = Scene.e;
                                        nv1.M(new yc0(activityAutoClick2, arrayList, sharedPreferences, 15));
                                        break;
                                    default:
                                        ex0[] ex0VarArr4 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        activityAutoClick2.q();
                                        break;
                                }
                            }
                        }).start();
                        return;
                    default:
                        ex0[] ex0VarArr3 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        final int i4 = 1;
                        new mz().V(activityAutoClick, new Runnable() { // from class: a.l5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i4;
                                ActivityAutoClick activityAutoClick2 = activityAutoClick;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        ex0[] ex0VarArr32 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        SharedPreferences sharedPreferences = activityAutoClick2.getContext().getSharedPreferences("AUTO_SKIP_BLACKLIST", 0);
                                        List<AppInfo> L2 = ww.L2(new sp(activityAutoClick2.getContext(), false).f(), new vz(21));
                                        ArrayList arrayList = new ArrayList(sq.Y1(L2, 10));
                                        for (AppInfo appInfo : L2) {
                                            appInfo.setSelected(sharedPreferences.getBoolean(appInfo.getPackageName(), false));
                                            arrayList.add(appInfo);
                                        }
                                        fq fqVar2 = Scene.e;
                                        nv1.M(new yc0(activityAutoClick2, arrayList, sharedPreferences, 15));
                                        break;
                                    default:
                                        ex0[] ex0VarArr4 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        activityAutoClick2.q();
                                        break;
                                }
                            }
                        });
                        return;
                }
            }
        });
        BlurViewLinearLayout blurViewLinearLayout = (BlurViewLinearLayout) this.j.a(ex0VarArr[6]);
        Locale locale = nv1.u().getResources().getConfiguration().getLocales().get(0);
        xk1.z(locale, "{\n                contex…ales.get(0)\n            }");
        String language = locale.getLanguage();
        xk1.z(language, "locale.language");
        blurViewLinearLayout.setVisibility(am1.z2(language, "zh") ? 0 : 8);
        this.e.a(ex0VarArr[1]).setOnClickListener(new View.OnClickListener(this) { // from class: a.k5
            public final /* synthetic */ ActivityAutoClick d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                final ActivityAutoClick activityAutoClick = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        ta1 ta1Var = activityAutoClick.l;
                        if (ta1Var == null) {
                            xk1.C1("processBarDialog");
                            throw null;
                        }
                        ta1.c(ta1Var);
                        final int i3 = 0;
                        new Thread(new Runnable() { // from class: a.l5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i3;
                                ActivityAutoClick activityAutoClick2 = activityAutoClick;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        ex0[] ex0VarArr32 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        SharedPreferences sharedPreferences = activityAutoClick2.getContext().getSharedPreferences("AUTO_SKIP_BLACKLIST", 0);
                                        List<AppInfo> L2 = ww.L2(new sp(activityAutoClick2.getContext(), false).f(), new vz(21));
                                        ArrayList arrayList = new ArrayList(sq.Y1(L2, 10));
                                        for (AppInfo appInfo : L2) {
                                            appInfo.setSelected(sharedPreferences.getBoolean(appInfo.getPackageName(), false));
                                            arrayList.add(appInfo);
                                        }
                                        fq fqVar2 = Scene.e;
                                        nv1.M(new yc0(activityAutoClick2, arrayList, sharedPreferences, 15));
                                        break;
                                    default:
                                        ex0[] ex0VarArr4 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        activityAutoClick2.q();
                                        break;
                                }
                            }
                        }).start();
                        return;
                    default:
                        ex0[] ex0VarArr3 = ActivityAutoClick.m;
                        xk1.A(activityAutoClick, "this$0");
                        final int i4 = 1;
                        new mz().V(activityAutoClick, new Runnable() { // from class: a.l5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i42 = i4;
                                ActivityAutoClick activityAutoClick2 = activityAutoClick;
                                switch (i42) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        ex0[] ex0VarArr32 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        SharedPreferences sharedPreferences = activityAutoClick2.getContext().getSharedPreferences("AUTO_SKIP_BLACKLIST", 0);
                                        List<AppInfo> L2 = ww.L2(new sp(activityAutoClick2.getContext(), false).f(), new vz(21));
                                        ArrayList arrayList = new ArrayList(sq.Y1(L2, 10));
                                        for (AppInfo appInfo : L2) {
                                            appInfo.setSelected(sharedPreferences.getBoolean(appInfo.getPackageName(), false));
                                            arrayList.add(appInfo);
                                        }
                                        fq fqVar2 = Scene.e;
                                        nv1.M(new yc0(activityAutoClick2, arrayList, sharedPreferences, 15));
                                        break;
                                    default:
                                        ex0[] ex0VarArr4 = ActivityAutoClick.m;
                                        xk1.A(activityAutoClick2, "this$0");
                                        activityAutoClick2.q();
                                        break;
                                }
                            }
                        });
                        return;
                }
            }
        });
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_auto_click));
        q();
    }

    public final void q() {
        boolean z;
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
        this.e.a(m[1]).setVisibility(z ? 8 : 0);
    }
}
