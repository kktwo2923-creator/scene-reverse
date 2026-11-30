package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.omarea.Scene;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppConfig2;
import com.omarea.vtools.activities.ActivityAutoClick;
import com.omarea.vtools.activities.ActivityPerfOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final /* synthetic */ class vo0 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ pp0 d;

    public /* synthetic */ vo0(pp0 pp0Var, int i) {
        this.c = i;
        this.d = pp0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x057c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i;
        rw b;
        String str;
        String[] strArr;
        String str2;
        u80 u80Var;
        String[] strArr2;
        int i2;
        int i3 = this.c;
        final int i4 = 3;
        final int i5 = 0;
        final int i6 = 2;
        final int i7 = 1;
        final pp0 pp0Var = this.d;
        switch (i3) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = pp0.x0;
                xk1.A(pp0Var, "this$0");
                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                Switch r0 = (Switch) view;
                boolean isChecked = r0.isChecked();
                if (isChecked) {
                    pp0Var.u0.getClass();
                    if (!a41.d()) {
                        r0.setChecked(false);
                        int i8 = w80.f674a;
                        Context M = pp0Var.M();
                        String m = pp0Var.m(R.string.sorry);
                        xk1.z(m, "getString(R.string.sorry)");
                        String m2 = pp0Var.m(R.string.schedule_unfinished);
                        xk1.z(m2, "getString(R.string.schedule_unfinished)");
                        nv1.a(M, m, m2, null);
                        break;
                    }
                }
                if (isChecked) {
                    Object systemService = pp0Var.M().getSystemService("accessibility");
                    xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                    Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            fq fqVar = Scene.e;
                            if (!nv1.E().getBoolean("daemon_auto", false)) {
                                r0.setChecked(false);
                                new mz().V(pp0Var.L(), new xo0(pp0Var, 1));
                                break;
                            }
                        } else {
                            String id = it.next().getId();
                            xk1.z(id, "serviceInfo.id");
                            if (am1.e2(id, "AccessibilitySceneMode", false)) {
                            }
                        }
                    }
                }
                fq fqVar2 = Scene.e;
                nv1.E().edit().putBoolean("dynamic_control", isChecked).apply();
                ArrayList arrayList = ge0.f180a;
                ge0.a(ne0.u, null);
                break;
            case 1:
                ex0[] ex0VarArr2 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                PageNode pageNode = new PageNode("");
                pageNode.setTitle("Flyme");
                pageNode.setPageConfigPath("file:///android_asset/kr-script/flyme/flyme.xml");
                new sn(pp0Var.L()).C(pageNode, null);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setClassName(pp0Var.M().getPackageName(), "com.omarea.vtools.activities.ActivityFreezeApps2");
                pp0Var.S(intent);
                break;
            case 3:
                ex0[] ex0VarArr4 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.c0(a41.i);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.c0(a41.l);
                break;
            case 5:
                ex0[] ex0VarArr6 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.c0(a41.j);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr7 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.c0(a41.k);
                break;
            case 7:
                ex0[] ex0VarArr8 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                xm0 L = pp0Var.L();
                final pn pnVar = new pn();
                pnVar.f467a = L;
                pnVar.b = "features/refresh_rate.conf";
                pnVar.c = "features/bypass_power.conf";
                pnVar.d = "features/limiter.conf";
                pnVar.e = "features/cpuset.conf";
                pnVar.f = new ze0();
                View inflate = ((Activity) pnVar.f467a).getLayoutInflater().inflate(R.layout.dialog_features, (ViewGroup) null);
                int i9 = w80.f674a;
                Activity activity = (Activity) pnVar.f467a;
                xk1.z(inflate, "view");
                u80 m3 = nv1.m(activity, inflate, true);
                ql qlVar = a41.c;
                String l = ga1.l();
                boolean g = new pd1().g();
                boolean g2 = xk1.g("SOURCE_SCENE_ONLINE", l);
                SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.bypass_power_supply);
                SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.refresh_rate);
                inflate.findViewById(R.id.custom_features_faq).setOnClickListener(new View.OnClickListener() { // from class: a.ha0
                    /* JADX WARN: Can't wrap try/catch for region: R(13:3|(2:5|(11:9|10|11|12|(4:17|18|(1:26)(1:22)|23)|28|(1:30)(1:31)|18|(1:20)|26|23))|33|10|11|12|(6:14|17|18|(0)|26|23)|28|(0)(0)|18|(0)|26|23) */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
                    @Override // android.view.View.OnClickListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void onClick(View view2) {
                        boolean z;
                        String obj;
                        String property;
                        int i10 = i5;
                        pn pnVar2 = pnVar;
                        switch (i10) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(pnVar2, "this$0");
                                int i11 = w80.f674a;
                                nv1.o((Activity) pnVar2.f467a, R.layout.dialog_features_faq);
                                break;
                            case 1:
                                xk1.A(pnVar2, "this$0");
                                fc0 fc0Var = ActivityPerfOptions.f;
                                Activity activity2 = (Activity) pnVar2.f467a;
                                ww0 d = new n1(activity2, 9).d();
                                String str3 = (String) pnVar2.e;
                                String string = ((Activity) pnVar2.f467a).getString(R.string.schedule_feature_cpus);
                                xk1.z(string, "context.getString(R.string.schedule_feature_cpus)");
                                fc0Var.getClass();
                                fc0.s(activity2, d, str3, string);
                                break;
                            default:
                                xk1.A(pnVar2, "this$0");
                                fc0 fc0Var2 = ActivityPerfOptions.f;
                                Activity activity3 = (Activity) pnVar2.f467a;
                                fe0 fe0Var = new fe0(activity3);
                                ql qlVar2 = a41.c;
                                boolean z2 = !xk1.g(ga1.l(), "SOURCE_SCENE_ONLINE");
                                if (ls0.i()) {
                                    String w = mz.w();
                                    if (xk1.g(w, "waipio") || xk1.g(w, "lahaina")) {
                                        z = true;
                                        property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                        if (property != null && property.length() != 0) {
                                            obj = am1.E2(property).toString();
                                            ww0 ww0Var = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                            String string2 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                            xk1.z(string2, "context.getString(R.string.schedule_env)");
                                            fc0Var2.getClass();
                                            fc0.s(activity3, ww0Var, "features/env.conf", string2);
                                            break;
                                        }
                                        f30 f30Var = f30.f142a;
                                        String M2 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                        obj = !xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                                        ww0 ww0Var2 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                        String string22 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                        xk1.z(string22, "context.getString(R.string.schedule_env)");
                                        fc0Var2.getClass();
                                        fc0.s(activity3, ww0Var2, "features/env.conf", string22);
                                    }
                                }
                                z = false;
                                property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                if (property != null) {
                                    obj = am1.E2(property).toString();
                                    ww0 ww0Var22 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                    String string222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                    xk1.z(string222, "context.getString(R.string.schedule_env)");
                                    fc0Var2.getClass();
                                    fc0.s(activity3, ww0Var22, "features/env.conf", string222);
                                }
                                f30 f30Var2 = f30.f142a;
                                String M22 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                if (!xk1.g(M22, "error")) {
                                }
                                ww0 ww0Var222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                String string2222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                xk1.z(string2222, "context.getString(R.string.schedule_env)");
                                fc0Var2.getClass();
                                fc0.s(activity3, ww0Var222, "features/env.conf", string2222);
                                break;
                        }
                    }
                });
                lx0 lx0Var = lx0.f363a;
                switchOptionItemView.setVisibility(lx0.a(new String[]{"/sys/class/power_supply/battery/night_charging", "/sys/class/qcom-battery/night_charging", "/sys/devices/platform/11e01000.i2c/i2c-5/5-0034/11e01000.i2c:mt6375@34:mtk_gauge/power_supply/battery/night_charging", "/proc/oplus-votable/CHG_DISABLE/force_active", "/sys/class/power_supply/battery/charging_enabled", "/sys/class/power_supply/battery/battery_charging_enabled", "/sys/class/power_supply/battery/mmi_charging_enable", "/sys/class/power_supply/battery/charge_control_limit", "/sys/class/meizu/charger/wired_level", "/sys/class/meizu/charger/wired/wired_level", "/sys/class/cms_class/disable_charge"}) != null ? 0 : 8);
                String string = switchOptionItemView.getContext().getString(R.string.schedule_feature_details);
                xk1.z(string, "context.getString(R.stri…schedule_feature_details)");
                xk1.a(switchOptionItemView.getDescView(), string, new i9(switchOptionItemView, 4, pnVar));
                Context context = switchOptionItemView.getContext();
                String str3 = (String) pnVar.c;
                if (!str3.startsWith("/")) {
                    str3 = sg0.d(context, str3);
                }
                HashMap hashMap = new HashMap();
                xk1.A(str3, "path");
                String[] split = lx0.d(str3).split("\n");
                int length = split.length;
                int i10 = 0;
                while (true) {
                    String str4 = "=";
                    if (i10 < length) {
                        int i11 = length;
                        String str5 = split[i10];
                        if (str5.contains("=")) {
                            String[] split2 = str5.split("=");
                            strArr2 = split;
                            if (split2.length > 1) {
                                u80Var = m3;
                                hashMap.put(split2[0], split2[1]);
                            } else {
                                u80Var = m3;
                                hashMap.put(split2[0], "");
                            }
                        } else {
                            u80Var = m3;
                            strArr2 = split;
                        }
                        i10++;
                        length = i11;
                        split = strArr2;
                        m3 = u80Var;
                    } else {
                        u80 u80Var2 = m3;
                        String str6 = "0";
                        switchOptionItemView.setChecked((hashMap.containsKey("enable") ? (String) hashMap.get("enable") : "0").equals("1"));
                        if (g) {
                            switchOptionItemView2.setVisibility(0);
                            Activity activity2 = (Activity) pnVar.f467a;
                            String str7 = (String) pnVar.b;
                            if (!str7.startsWith("/")) {
                                str7 = sg0.d(activity2, str7);
                            }
                            HashMap hashMap2 = new HashMap();
                            xk1.A(str7, "path");
                            lx0 lx0Var2 = lx0.f363a;
                            String[] split3 = lx0.d(str7).split("\n");
                            int length2 = split3.length;
                            int i12 = 0;
                            while (i12 < length2) {
                                String str8 = split3[i12];
                                if (str8.contains(str4)) {
                                    String[] split4 = str8.split(str4);
                                    str = str4;
                                    strArr = split3;
                                    if (split4.length > 1) {
                                        str2 = str6;
                                        hashMap2.put(split4[0], split4[1]);
                                    } else {
                                        str2 = str6;
                                        hashMap2.put(split4[0], "");
                                    }
                                } else {
                                    str = str4;
                                    strArr = split3;
                                    str2 = str6;
                                }
                                i12++;
                                str4 = str;
                                split3 = strArr;
                                str6 = str2;
                            }
                            switchOptionItemView2.setChecked((hashMap2.containsKey("enable") ? (String) hashMap2.get("enable") : str6).equals("1"));
                            String string2 = ((Activity) pnVar.f467a).getString(R.string.schedule_feature_details);
                            xk1.z(string2, "context.getString(R.stri…schedule_feature_details)");
                            xk1.a(switchOptionItemView2.getDescView(), string2, new wf1(26, pnVar));
                        }
                        final int i13 = 1;
                        inflate.findViewById(R.id.cpus_control).setOnClickListener(new View.OnClickListener() { // from class: a.ha0
                            /* JADX WARN: Can't wrap try/catch for region: R(13:3|(2:5|(11:9|10|11|12|(4:17|18|(1:26)(1:22)|23)|28|(1:30)(1:31)|18|(1:20)|26|23))|33|10|11|12|(6:14|17|18|(0)|26|23)|28|(0)(0)|18|(0)|26|23) */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
                            /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
                            /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
                            @Override // android.view.View.OnClickListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void onClick(View view2) {
                                boolean z;
                                String obj;
                                String property;
                                int i102 = i13;
                                pn pnVar2 = pnVar;
                                switch (i102) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(pnVar2, "this$0");
                                        int i112 = w80.f674a;
                                        nv1.o((Activity) pnVar2.f467a, R.layout.dialog_features_faq);
                                        break;
                                    case 1:
                                        xk1.A(pnVar2, "this$0");
                                        fc0 fc0Var = ActivityPerfOptions.f;
                                        Activity activity22 = (Activity) pnVar2.f467a;
                                        ww0 d = new n1(activity22, 9).d();
                                        String str32 = (String) pnVar2.e;
                                        String string3 = ((Activity) pnVar2.f467a).getString(R.string.schedule_feature_cpus);
                                        xk1.z(string3, "context.getString(R.string.schedule_feature_cpus)");
                                        fc0Var.getClass();
                                        fc0.s(activity22, d, str32, string3);
                                        break;
                                    default:
                                        xk1.A(pnVar2, "this$0");
                                        fc0 fc0Var2 = ActivityPerfOptions.f;
                                        Activity activity3 = (Activity) pnVar2.f467a;
                                        fe0 fe0Var = new fe0(activity3);
                                        ql qlVar2 = a41.c;
                                        boolean z2 = !xk1.g(ga1.l(), "SOURCE_SCENE_ONLINE");
                                        if (ls0.i()) {
                                            String w = mz.w();
                                            if (xk1.g(w, "waipio") || xk1.g(w, "lahaina")) {
                                                z = true;
                                                property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                                if (property != null && property.length() != 0) {
                                                    obj = am1.E2(property).toString();
                                                    ww0 ww0Var222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                    String string2222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                    xk1.z(string2222, "context.getString(R.string.schedule_env)");
                                                    fc0Var2.getClass();
                                                    fc0.s(activity3, ww0Var222, "features/env.conf", string2222);
                                                    break;
                                                }
                                                f30 f30Var2 = f30.f142a;
                                                String M22 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                                obj = !xk1.g(M22, "error") ? "" : am1.E2(M22).toString();
                                                ww0 ww0Var2222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                String string22222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                xk1.z(string22222, "context.getString(R.string.schedule_env)");
                                                fc0Var2.getClass();
                                                fc0.s(activity3, ww0Var2222, "features/env.conf", string22222);
                                            }
                                        }
                                        z = false;
                                        property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                        if (property != null) {
                                            obj = am1.E2(property).toString();
                                            ww0 ww0Var22222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                            String string222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                            xk1.z(string222222, "context.getString(R.string.schedule_env)");
                                            fc0Var2.getClass();
                                            fc0.s(activity3, ww0Var22222, "features/env.conf", string222222);
                                        }
                                        f30 f30Var22 = f30.f142a;
                                        String M222 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                        if (!xk1.g(M222, "error")) {
                                        }
                                        ww0 ww0Var222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                        String string2222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                        xk1.z(string2222222, "context.getString(R.string.schedule_env)");
                                        fc0Var2.getClass();
                                        fc0.s(activity3, ww0Var222222, "features/env.conf", string2222222);
                                        break;
                                }
                            }
                        });
                        View findViewById = inflate.findViewById(R.id.cpus_limiter);
                        if (g2) {
                            fq fqVar3 = Scene.e;
                            String F = nv1.F("CLOUD_PROFILE_BRANCH", "");
                            if (F == null) {
                                F = "normal";
                            }
                            if (!xk1.g(F, "ep") && ((b = a41.b()) == null || !xk1.g(b.n, Boolean.FALSE))) {
                                findViewById.setOnClickListener(new zj(findViewById, 28, pnVar));
                                i = 0;
                                findViewById.setVisibility(i);
                                final int i14 = 2;
                                inflate.findViewById(R.id.env).setOnClickListener(new View.OnClickListener() { // from class: a.ha0
                                    /* JADX WARN: Can't wrap try/catch for region: R(13:3|(2:5|(11:9|10|11|12|(4:17|18|(1:26)(1:22)|23)|28|(1:30)(1:31)|18|(1:20)|26|23))|33|10|11|12|(6:14|17|18|(0)|26|23)|28|(0)(0)|18|(0)|26|23) */
                                    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
                                    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
                                    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
                                    @Override // android.view.View.OnClickListener
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void onClick(View view2) {
                                        boolean z;
                                        String obj;
                                        String property;
                                        int i102 = i14;
                                        pn pnVar2 = pnVar;
                                        switch (i102) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                xk1.A(pnVar2, "this$0");
                                                int i112 = w80.f674a;
                                                nv1.o((Activity) pnVar2.f467a, R.layout.dialog_features_faq);
                                                break;
                                            case 1:
                                                xk1.A(pnVar2, "this$0");
                                                fc0 fc0Var = ActivityPerfOptions.f;
                                                Activity activity22 = (Activity) pnVar2.f467a;
                                                ww0 d = new n1(activity22, 9).d();
                                                String str32 = (String) pnVar2.e;
                                                String string3 = ((Activity) pnVar2.f467a).getString(R.string.schedule_feature_cpus);
                                                xk1.z(string3, "context.getString(R.string.schedule_feature_cpus)");
                                                fc0Var.getClass();
                                                fc0.s(activity22, d, str32, string3);
                                                break;
                                            default:
                                                xk1.A(pnVar2, "this$0");
                                                fc0 fc0Var2 = ActivityPerfOptions.f;
                                                Activity activity3 = (Activity) pnVar2.f467a;
                                                fe0 fe0Var = new fe0(activity3);
                                                ql qlVar2 = a41.c;
                                                boolean z2 = !xk1.g(ga1.l(), "SOURCE_SCENE_ONLINE");
                                                if (ls0.i()) {
                                                    String w = mz.w();
                                                    if (xk1.g(w, "waipio") || xk1.g(w, "lahaina")) {
                                                        z = true;
                                                        property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                                        if (property != null && property.length() != 0) {
                                                            obj = am1.E2(property).toString();
                                                            ww0 ww0Var222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                            String string2222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                            xk1.z(string2222222, "context.getString(R.string.schedule_env)");
                                                            fc0Var2.getClass();
                                                            fc0.s(activity3, ww0Var222222, "features/env.conf", string2222222);
                                                            break;
                                                        }
                                                        f30 f30Var22 = f30.f142a;
                                                        String M222 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                                        obj = !xk1.g(M222, "error") ? "" : am1.E2(M222).toString();
                                                        ww0 ww0Var2222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                        String string22222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                        xk1.z(string22222222, "context.getString(R.string.schedule_env)");
                                                        fc0Var2.getClass();
                                                        fc0.s(activity3, ww0Var2222222, "features/env.conf", string22222222);
                                                    }
                                                }
                                                z = false;
                                                property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                                if (property != null) {
                                                    obj = am1.E2(property).toString();
                                                    ww0 ww0Var22222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                    String string222222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                    xk1.z(string222222222, "context.getString(R.string.schedule_env)");
                                                    fc0Var2.getClass();
                                                    fc0.s(activity3, ww0Var22222222, "features/env.conf", string222222222);
                                                }
                                                f30 f30Var222 = f30.f142a;
                                                String M2222 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                                if (!xk1.g(M2222, "error")) {
                                                }
                                                ww0 ww0Var222222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                String string2222222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                xk1.z(string2222222222, "context.getString(R.string.schedule_env)");
                                                fc0Var2.getClass();
                                                fc0.s(activity3, ww0Var222222222, "features/env.conf", string2222222222);
                                                break;
                                        }
                                    }
                                });
                                ((ze0) pnVar.f).getClass();
                                if (ze0.h()) {
                                    View findViewById2 = inflate.findViewById(R.id.fas);
                                    findViewById2.setVisibility(0);
                                    findViewById2.setOnClickListener(new ia0(findViewById2, 0));
                                }
                                inflate.findViewById(R.id.btn_confirm).setOnClickListener(new ja0(u80Var2, g, pnVar, switchOptionItemView2, switchOptionItemView));
                                inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(u80Var2, 23));
                                u80Var2.b.add(new ka0());
                                break;
                            }
                        }
                        i = 8;
                        findViewById.setVisibility(i);
                        final int i142 = 2;
                        inflate.findViewById(R.id.env).setOnClickListener(new View.OnClickListener() { // from class: a.ha0
                            /* JADX WARN: Can't wrap try/catch for region: R(13:3|(2:5|(11:9|10|11|12|(4:17|18|(1:26)(1:22)|23)|28|(1:30)(1:31)|18|(1:20)|26|23))|33|10|11|12|(6:14|17|18|(0)|26|23)|28|(0)(0)|18|(0)|26|23) */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
                            /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
                            /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
                            @Override // android.view.View.OnClickListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void onClick(View view2) {
                                boolean z;
                                String obj;
                                String property;
                                int i102 = i142;
                                pn pnVar2 = pnVar;
                                switch (i102) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(pnVar2, "this$0");
                                        int i112 = w80.f674a;
                                        nv1.o((Activity) pnVar2.f467a, R.layout.dialog_features_faq);
                                        break;
                                    case 1:
                                        xk1.A(pnVar2, "this$0");
                                        fc0 fc0Var = ActivityPerfOptions.f;
                                        Activity activity22 = (Activity) pnVar2.f467a;
                                        ww0 d = new n1(activity22, 9).d();
                                        String str32 = (String) pnVar2.e;
                                        String string3 = ((Activity) pnVar2.f467a).getString(R.string.schedule_feature_cpus);
                                        xk1.z(string3, "context.getString(R.string.schedule_feature_cpus)");
                                        fc0Var.getClass();
                                        fc0.s(activity22, d, str32, string3);
                                        break;
                                    default:
                                        xk1.A(pnVar2, "this$0");
                                        fc0 fc0Var2 = ActivityPerfOptions.f;
                                        Activity activity3 = (Activity) pnVar2.f467a;
                                        fe0 fe0Var = new fe0(activity3);
                                        ql qlVar2 = a41.c;
                                        boolean z2 = !xk1.g(ga1.l(), "SOURCE_SCENE_ONLINE");
                                        if (ls0.i()) {
                                            String w = mz.w();
                                            if (xk1.g(w, "waipio") || xk1.g(w, "lahaina")) {
                                                z = true;
                                                property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                                if (property != null && property.length() != 0) {
                                                    obj = am1.E2(property).toString();
                                                    ww0 ww0Var222222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                    String string2222222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                    xk1.z(string2222222222, "context.getString(R.string.schedule_env)");
                                                    fc0Var2.getClass();
                                                    fc0.s(activity3, ww0Var222222222, "features/env.conf", string2222222222);
                                                    break;
                                                }
                                                f30 f30Var222 = f30.f142a;
                                                String M2222 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                                obj = !xk1.g(M2222, "error") ? "" : am1.E2(M2222).toString();
                                                ww0 ww0Var2222222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                                String string22222222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                                xk1.z(string22222222222, "context.getString(R.string.schedule_env)");
                                                fc0Var2.getClass();
                                                fc0.s(activity3, ww0Var2222222222, "features/env.conf", string22222222222);
                                            }
                                        }
                                        z = false;
                                        property = System.getProperty("ro.boottime.gameopt_hal_service-1-0");
                                        if (property != null) {
                                            obj = am1.E2(property).toString();
                                            ww0 ww0Var22222222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                            String string222222222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                            xk1.z(string222222222222, "context.getString(R.string.schedule_env)");
                                            fc0Var2.getClass();
                                            fc0.s(activity3, ww0Var22222222222, "features/env.conf", string222222222222);
                                        }
                                        f30 f30Var2222 = f30.f142a;
                                        String M22222 = f30.M("get-prop", "ro.boottime.gameopt_hal_service-1-0", null);
                                        if (!xk1.g(M22222, "error")) {
                                        }
                                        ww0 ww0Var222222222222 = new ww0(new ee0(fe0Var, z, obj.length() <= 0 && !xk1.g(obj, "error"), z2));
                                        String string2222222222222 = ((Activity) pnVar2.f467a).getString(R.string.schedule_env);
                                        xk1.z(string2222222222222, "context.getString(R.string.schedule_env)");
                                        fc0Var2.getClass();
                                        fc0.s(activity3, ww0Var222222222222, "features/env.conf", string2222222222222);
                                        break;
                                }
                            }
                        });
                        ((ze0) pnVar.f).getClass();
                        if (ze0.h()) {
                        }
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new ja0(u80Var2, g, pnVar, switchOptionItemView2, switchOptionItemView));
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(u80Var2, 23));
                        u80Var2.b.add(new ka0());
                    }
                }
                break;
            case 8:
                ex0[] ex0VarArr9 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                boolean isChecked2 = ((CompoundButton) view).isChecked();
                fq fqVar4 = Scene.e;
                nv1.E().edit().putBoolean("pedestal_mode", isChecked2).apply();
                f30.A("custom-cache");
                if (!isChecked2) {
                    String m4 = pp0Var.m(R.string.accessibility_app_config_updated);
                    xk1.z(m4, "getString(R.string.acces…ility_app_config_updated)");
                    nv1.Y(m4, 0);
                    break;
                } else {
                    pp0Var.u0.e(a41.m, a41.c.y(), "manual");
                    break;
                }
            case 9:
                ex0[] ex0VarArr10 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                LayoutInflater layoutInflater = pp0Var.N;
                if (layoutInflater == null) {
                    layoutInflater = pp0Var.x(null);
                    pp0Var.N = layoutInflater;
                }
                View inflate2 = layoutInflater.inflate(R.layout.dialog_powercfg_source, (ViewGroup) null);
                int i15 = w80.f674a;
                xm0 L2 = pp0Var.L();
                xk1.z(inflate2, "view");
                final u80 m5 = nv1.m(L2, inflate2, true);
                String w = mz.w();
                Locale locale = Locale.ENGLISH;
                String l2 = dl1.l(locale, "ENGLISH", w, locale, "this as java.lang.String).toLowerCase(locale)");
                View findViewById3 = inflate2.findViewById(R.id.source_official_hp);
                View findViewById4 = inflate2.findViewById(R.id.source_official_lp);
                View findViewById5 = inflate2.findViewById(R.id.source_official_ep);
                View findViewById6 = inflate2.findViewById(R.id.source_fas_rs);
                View findViewById7 = inflate2.findViewById(R.id.help);
                findViewById3.setOnClickListener(new View.OnClickListener() { // from class: a.yo0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i16 = i5;
                        final int i17 = 2;
                        final u80 u80Var3 = m5;
                        final pp0 pp0Var2 = pp0Var;
                        switch (i16) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr11 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                if (new ph1(pp0Var2.M()).o("normal") <= 0) {
                                    int i18 = w80.f674a;
                                    xm0 L3 = pp0Var2.L();
                                    String m6 = pp0Var2.m(R.string.schedule_unsupported);
                                    xk1.z(m6, "getString(R.string.schedule_unsupported)");
                                    nv1.H(L3, m6, null);
                                    break;
                                } else {
                                    pp0Var2.U(new Runnable() { // from class: a.zo0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i19 = i17;
                                            u80 u80Var4 = u80Var3;
                                            pp0 pp0Var3 = pp0Var2;
                                            switch (i19) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    ex0[] ex0VarArr12 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "ep", 2);
                                                    u80Var4.a();
                                                    break;
                                                case 1:
                                                    ex0[] ex0VarArr13 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "lp", 2);
                                                    u80Var4.a();
                                                    break;
                                                default:
                                                    ex0[] ex0VarArr14 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, null, 3);
                                                    u80Var4.a();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                            case 1:
                                ex0[] ex0VarArr12 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                final int i19 = 1;
                                pp0Var2.U(new Runnable() { // from class: a.zo0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i192 = i19;
                                        u80 u80Var4 = u80Var3;
                                        pp0 pp0Var3 = pp0Var2;
                                        switch (i192) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                ex0[] ex0VarArr122 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "ep", 2);
                                                u80Var4.a();
                                                break;
                                            case 1:
                                                ex0[] ex0VarArr13 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "lp", 2);
                                                u80Var4.a();
                                                break;
                                            default:
                                                ex0[] ex0VarArr14 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, null, 3);
                                                u80Var4.a();
                                                break;
                                        }
                                    }
                                });
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr13 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                final int i20 = 0;
                                pp0Var2.U(new Runnable() { // from class: a.zo0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i192 = i20;
                                        u80 u80Var4 = u80Var3;
                                        pp0 pp0Var3 = pp0Var2;
                                        switch (i192) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                ex0[] ex0VarArr122 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "ep", 2);
                                                u80Var4.a();
                                                break;
                                            case 1:
                                                ex0[] ex0VarArr132 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "lp", 2);
                                                u80Var4.a();
                                                break;
                                            default:
                                                ex0[] ex0VarArr14 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, null, 3);
                                                u80Var4.a();
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 3:
                                ex0[] ex0VarArr14 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                int i21 = w80.f674a;
                                xm0 L4 = pp0Var2.L();
                                String m7 = pp0Var2.m(R.string.tip);
                                xk1.z(m7, "getString(R.string.tip)");
                                String m8 = pp0Var2.m(R.string.schedule_uperf_summary);
                                xk1.z(m8, "getString(R.string.schedule_uperf_summary)");
                                nv1.a(L4, m7, m8, new xo0(pp0Var2, 4));
                                u80Var3.a();
                                break;
                            default:
                                ex0[] ex0VarArr15 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                int i22 = w80.f674a;
                                xm0 L5 = pp0Var2.L();
                                String m9 = pp0Var2.m(R.string.tip);
                                xk1.z(m9, "getString(R.string.tip)");
                                String m10 = pp0Var2.m(R.string.schedule_uperf_gt_summary);
                                xk1.z(m10, "getString(R.string.schedule_uperf_gt_summary)");
                                nv1.a(L5, m9, m10, new xo0(pp0Var2, 2));
                                u80Var3.a();
                                break;
                        }
                    }
                });
                int i16 = Build.VERSION.SDK_INT;
                if (i16 <= 30 || !xk1.h("mt6893", "mt6895", "mt6897", "mt6983", "mt6985", "mt6989", "lahaina", "waipio", "cape", "ukee", "kalama", "pineapple", "cliffs", "sun", "canoe").contains(l2)) {
                    findViewById4.setVisibility(8);
                } else {
                    findViewById4.setOnClickListener(new View.OnClickListener() { // from class: a.yo0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            int i162 = i7;
                            final int i17 = 2;
                            final u80 u80Var3 = m5;
                            final pp0 pp0Var2 = pp0Var;
                            switch (i162) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    ex0[] ex0VarArr11 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    if (new ph1(pp0Var2.M()).o("normal") <= 0) {
                                        int i18 = w80.f674a;
                                        xm0 L3 = pp0Var2.L();
                                        String m6 = pp0Var2.m(R.string.schedule_unsupported);
                                        xk1.z(m6, "getString(R.string.schedule_unsupported)");
                                        nv1.H(L3, m6, null);
                                        break;
                                    } else {
                                        pp0Var2.U(new Runnable() { // from class: a.zo0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i192 = i17;
                                                u80 u80Var4 = u80Var3;
                                                pp0 pp0Var3 = pp0Var2;
                                                switch (i192) {
                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                        ex0[] ex0VarArr122 = pp0.x0;
                                                        xk1.A(pp0Var3, "this$0");
                                                        xk1.A(u80Var4, "$dialog");
                                                        pp0.b0(pp0Var3, "ep", 2);
                                                        u80Var4.a();
                                                        break;
                                                    case 1:
                                                        ex0[] ex0VarArr132 = pp0.x0;
                                                        xk1.A(pp0Var3, "this$0");
                                                        xk1.A(u80Var4, "$dialog");
                                                        pp0.b0(pp0Var3, "lp", 2);
                                                        u80Var4.a();
                                                        break;
                                                    default:
                                                        ex0[] ex0VarArr14 = pp0.x0;
                                                        xk1.A(pp0Var3, "this$0");
                                                        xk1.A(u80Var4, "$dialog");
                                                        pp0.b0(pp0Var3, null, 3);
                                                        u80Var4.a();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                case 1:
                                    ex0[] ex0VarArr12 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    final int i19 = 1;
                                    pp0Var2.U(new Runnable() { // from class: a.zo0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i192 = i19;
                                            u80 u80Var4 = u80Var3;
                                            pp0 pp0Var3 = pp0Var2;
                                            switch (i192) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    ex0[] ex0VarArr122 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "ep", 2);
                                                    u80Var4.a();
                                                    break;
                                                case 1:
                                                    ex0[] ex0VarArr132 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "lp", 2);
                                                    u80Var4.a();
                                                    break;
                                                default:
                                                    ex0[] ex0VarArr14 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, null, 3);
                                                    u80Var4.a();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                    ex0[] ex0VarArr13 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    final int i20 = 0;
                                    pp0Var2.U(new Runnable() { // from class: a.zo0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i192 = i20;
                                            u80 u80Var4 = u80Var3;
                                            pp0 pp0Var3 = pp0Var2;
                                            switch (i192) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    ex0[] ex0VarArr122 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "ep", 2);
                                                    u80Var4.a();
                                                    break;
                                                case 1:
                                                    ex0[] ex0VarArr132 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "lp", 2);
                                                    u80Var4.a();
                                                    break;
                                                default:
                                                    ex0[] ex0VarArr14 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, null, 3);
                                                    u80Var4.a();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 3:
                                    ex0[] ex0VarArr14 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    int i21 = w80.f674a;
                                    xm0 L4 = pp0Var2.L();
                                    String m7 = pp0Var2.m(R.string.tip);
                                    xk1.z(m7, "getString(R.string.tip)");
                                    String m8 = pp0Var2.m(R.string.schedule_uperf_summary);
                                    xk1.z(m8, "getString(R.string.schedule_uperf_summary)");
                                    nv1.a(L4, m7, m8, new xo0(pp0Var2, 4));
                                    u80Var3.a();
                                    break;
                                default:
                                    ex0[] ex0VarArr15 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    int i22 = w80.f674a;
                                    xm0 L5 = pp0Var2.L();
                                    String m9 = pp0Var2.m(R.string.tip);
                                    xk1.z(m9, "getString(R.string.tip)");
                                    String m10 = pp0Var2.m(R.string.schedule_uperf_gt_summary);
                                    xk1.z(m10, "getString(R.string.schedule_uperf_gt_summary)");
                                    nv1.a(L5, m9, m10, new xo0(pp0Var2, 2));
                                    u80Var3.a();
                                    break;
                            }
                        }
                    });
                    q30.K0(q30.b(za0.b), null, new cp0(findViewById4, null), 3);
                }
                if (i16 <= 30 || !xk1.h("mt6895", "mt6897", "mt6899", "mt6983", "mt6985", "mt6989", "mt6991", "cape", "ukee", "kalama", "pineapple", "sun", "canoe").contains(l2)) {
                    i2 = 8;
                    findViewById5.setVisibility(8);
                } else {
                    findViewById5.setOnClickListener(new View.OnClickListener() { // from class: a.yo0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            int i162 = i6;
                            final int i17 = 2;
                            final u80 u80Var3 = m5;
                            final pp0 pp0Var2 = pp0Var;
                            switch (i162) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    ex0[] ex0VarArr11 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    if (new ph1(pp0Var2.M()).o("normal") <= 0) {
                                        int i18 = w80.f674a;
                                        xm0 L3 = pp0Var2.L();
                                        String m6 = pp0Var2.m(R.string.schedule_unsupported);
                                        xk1.z(m6, "getString(R.string.schedule_unsupported)");
                                        nv1.H(L3, m6, null);
                                        break;
                                    } else {
                                        pp0Var2.U(new Runnable() { // from class: a.zo0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i192 = i17;
                                                u80 u80Var4 = u80Var3;
                                                pp0 pp0Var3 = pp0Var2;
                                                switch (i192) {
                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                        ex0[] ex0VarArr122 = pp0.x0;
                                                        xk1.A(pp0Var3, "this$0");
                                                        xk1.A(u80Var4, "$dialog");
                                                        pp0.b0(pp0Var3, "ep", 2);
                                                        u80Var4.a();
                                                        break;
                                                    case 1:
                                                        ex0[] ex0VarArr132 = pp0.x0;
                                                        xk1.A(pp0Var3, "this$0");
                                                        xk1.A(u80Var4, "$dialog");
                                                        pp0.b0(pp0Var3, "lp", 2);
                                                        u80Var4.a();
                                                        break;
                                                    default:
                                                        ex0[] ex0VarArr14 = pp0.x0;
                                                        xk1.A(pp0Var3, "this$0");
                                                        xk1.A(u80Var4, "$dialog");
                                                        pp0.b0(pp0Var3, null, 3);
                                                        u80Var4.a();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                case 1:
                                    ex0[] ex0VarArr12 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    final int i19 = 1;
                                    pp0Var2.U(new Runnable() { // from class: a.zo0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i192 = i19;
                                            u80 u80Var4 = u80Var3;
                                            pp0 pp0Var3 = pp0Var2;
                                            switch (i192) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    ex0[] ex0VarArr122 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "ep", 2);
                                                    u80Var4.a();
                                                    break;
                                                case 1:
                                                    ex0[] ex0VarArr132 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "lp", 2);
                                                    u80Var4.a();
                                                    break;
                                                default:
                                                    ex0[] ex0VarArr14 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, null, 3);
                                                    u80Var4.a();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                    ex0[] ex0VarArr13 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    final int i20 = 0;
                                    pp0Var2.U(new Runnable() { // from class: a.zo0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i192 = i20;
                                            u80 u80Var4 = u80Var3;
                                            pp0 pp0Var3 = pp0Var2;
                                            switch (i192) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    ex0[] ex0VarArr122 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "ep", 2);
                                                    u80Var4.a();
                                                    break;
                                                case 1:
                                                    ex0[] ex0VarArr132 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "lp", 2);
                                                    u80Var4.a();
                                                    break;
                                                default:
                                                    ex0[] ex0VarArr14 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, null, 3);
                                                    u80Var4.a();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 3:
                                    ex0[] ex0VarArr14 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    int i21 = w80.f674a;
                                    xm0 L4 = pp0Var2.L();
                                    String m7 = pp0Var2.m(R.string.tip);
                                    xk1.z(m7, "getString(R.string.tip)");
                                    String m8 = pp0Var2.m(R.string.schedule_uperf_summary);
                                    xk1.z(m8, "getString(R.string.schedule_uperf_summary)");
                                    nv1.a(L4, m7, m8, new xo0(pp0Var2, 4));
                                    u80Var3.a();
                                    break;
                                default:
                                    ex0[] ex0VarArr15 = pp0.x0;
                                    xk1.A(pp0Var2, "this$0");
                                    xk1.A(u80Var3, "$dialog");
                                    int i22 = w80.f674a;
                                    xm0 L5 = pp0Var2.L();
                                    String m9 = pp0Var2.m(R.string.tip);
                                    xk1.z(m9, "getString(R.string.tip)");
                                    String m10 = pp0Var2.m(R.string.schedule_uperf_gt_summary);
                                    xk1.z(m10, "getString(R.string.schedule_uperf_gt_summary)");
                                    nv1.a(L5, m9, m10, new xo0(pp0Var2, 2));
                                    u80Var3.a();
                                    break;
                            }
                        }
                    });
                    i2 = 8;
                }
                if (i16 > 30) {
                    findViewById6.setOnClickListener(new vo0(pp0Var, 16));
                } else {
                    findViewById6.setVisibility(i2);
                }
                inflate2.findViewById(R.id.source_download).setOnClickListener(new View.OnClickListener() { // from class: a.yo0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i162 = i4;
                        final int i17 = 2;
                        final u80 u80Var3 = m5;
                        final pp0 pp0Var2 = pp0Var;
                        switch (i162) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr11 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                if (new ph1(pp0Var2.M()).o("normal") <= 0) {
                                    int i18 = w80.f674a;
                                    xm0 L3 = pp0Var2.L();
                                    String m6 = pp0Var2.m(R.string.schedule_unsupported);
                                    xk1.z(m6, "getString(R.string.schedule_unsupported)");
                                    nv1.H(L3, m6, null);
                                    break;
                                } else {
                                    pp0Var2.U(new Runnable() { // from class: a.zo0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i192 = i17;
                                            u80 u80Var4 = u80Var3;
                                            pp0 pp0Var3 = pp0Var2;
                                            switch (i192) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    ex0[] ex0VarArr122 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "ep", 2);
                                                    u80Var4.a();
                                                    break;
                                                case 1:
                                                    ex0[] ex0VarArr132 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "lp", 2);
                                                    u80Var4.a();
                                                    break;
                                                default:
                                                    ex0[] ex0VarArr14 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, null, 3);
                                                    u80Var4.a();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                            case 1:
                                ex0[] ex0VarArr12 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                final int i19 = 1;
                                pp0Var2.U(new Runnable() { // from class: a.zo0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i192 = i19;
                                        u80 u80Var4 = u80Var3;
                                        pp0 pp0Var3 = pp0Var2;
                                        switch (i192) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                ex0[] ex0VarArr122 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "ep", 2);
                                                u80Var4.a();
                                                break;
                                            case 1:
                                                ex0[] ex0VarArr132 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "lp", 2);
                                                u80Var4.a();
                                                break;
                                            default:
                                                ex0[] ex0VarArr14 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, null, 3);
                                                u80Var4.a();
                                                break;
                                        }
                                    }
                                });
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr13 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                final int i20 = 0;
                                pp0Var2.U(new Runnable() { // from class: a.zo0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i192 = i20;
                                        u80 u80Var4 = u80Var3;
                                        pp0 pp0Var3 = pp0Var2;
                                        switch (i192) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                ex0[] ex0VarArr122 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "ep", 2);
                                                u80Var4.a();
                                                break;
                                            case 1:
                                                ex0[] ex0VarArr132 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "lp", 2);
                                                u80Var4.a();
                                                break;
                                            default:
                                                ex0[] ex0VarArr14 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, null, 3);
                                                u80Var4.a();
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 3:
                                ex0[] ex0VarArr14 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                int i21 = w80.f674a;
                                xm0 L4 = pp0Var2.L();
                                String m7 = pp0Var2.m(R.string.tip);
                                xk1.z(m7, "getString(R.string.tip)");
                                String m8 = pp0Var2.m(R.string.schedule_uperf_summary);
                                xk1.z(m8, "getString(R.string.schedule_uperf_summary)");
                                nv1.a(L4, m7, m8, new xo0(pp0Var2, 4));
                                u80Var3.a();
                                break;
                            default:
                                ex0[] ex0VarArr15 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                int i22 = w80.f674a;
                                xm0 L5 = pp0Var2.L();
                                String m9 = pp0Var2.m(R.string.tip);
                                xk1.z(m9, "getString(R.string.tip)");
                                String m10 = pp0Var2.m(R.string.schedule_uperf_gt_summary);
                                xk1.z(m10, "getString(R.string.schedule_uperf_gt_summary)");
                                nv1.a(L5, m9, m10, new xo0(pp0Var2, 2));
                                u80Var3.a();
                                break;
                        }
                    }
                });
                final int i17 = 4;
                inflate2.findViewById(R.id.source_download3).setOnClickListener(new View.OnClickListener() { // from class: a.yo0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i162 = i17;
                        final int i172 = 2;
                        final u80 u80Var3 = m5;
                        final pp0 pp0Var2 = pp0Var;
                        switch (i162) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr11 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                if (new ph1(pp0Var2.M()).o("normal") <= 0) {
                                    int i18 = w80.f674a;
                                    xm0 L3 = pp0Var2.L();
                                    String m6 = pp0Var2.m(R.string.schedule_unsupported);
                                    xk1.z(m6, "getString(R.string.schedule_unsupported)");
                                    nv1.H(L3, m6, null);
                                    break;
                                } else {
                                    pp0Var2.U(new Runnable() { // from class: a.zo0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i192 = i172;
                                            u80 u80Var4 = u80Var3;
                                            pp0 pp0Var3 = pp0Var2;
                                            switch (i192) {
                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                    ex0[] ex0VarArr122 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "ep", 2);
                                                    u80Var4.a();
                                                    break;
                                                case 1:
                                                    ex0[] ex0VarArr132 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, "lp", 2);
                                                    u80Var4.a();
                                                    break;
                                                default:
                                                    ex0[] ex0VarArr14 = pp0.x0;
                                                    xk1.A(pp0Var3, "this$0");
                                                    xk1.A(u80Var4, "$dialog");
                                                    pp0.b0(pp0Var3, null, 3);
                                                    u80Var4.a();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                            case 1:
                                ex0[] ex0VarArr12 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                final int i19 = 1;
                                pp0Var2.U(new Runnable() { // from class: a.zo0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i192 = i19;
                                        u80 u80Var4 = u80Var3;
                                        pp0 pp0Var3 = pp0Var2;
                                        switch (i192) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                ex0[] ex0VarArr122 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "ep", 2);
                                                u80Var4.a();
                                                break;
                                            case 1:
                                                ex0[] ex0VarArr132 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "lp", 2);
                                                u80Var4.a();
                                                break;
                                            default:
                                                ex0[] ex0VarArr14 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, null, 3);
                                                u80Var4.a();
                                                break;
                                        }
                                    }
                                });
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr13 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                final int i20 = 0;
                                pp0Var2.U(new Runnable() { // from class: a.zo0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i192 = i20;
                                        u80 u80Var4 = u80Var3;
                                        pp0 pp0Var3 = pp0Var2;
                                        switch (i192) {
                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                ex0[] ex0VarArr122 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "ep", 2);
                                                u80Var4.a();
                                                break;
                                            case 1:
                                                ex0[] ex0VarArr132 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, "lp", 2);
                                                u80Var4.a();
                                                break;
                                            default:
                                                ex0[] ex0VarArr14 = pp0.x0;
                                                xk1.A(pp0Var3, "this$0");
                                                xk1.A(u80Var4, "$dialog");
                                                pp0.b0(pp0Var3, null, 3);
                                                u80Var4.a();
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 3:
                                ex0[] ex0VarArr14 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                int i21 = w80.f674a;
                                xm0 L4 = pp0Var2.L();
                                String m7 = pp0Var2.m(R.string.tip);
                                xk1.z(m7, "getString(R.string.tip)");
                                String m8 = pp0Var2.m(R.string.schedule_uperf_summary);
                                xk1.z(m8, "getString(R.string.schedule_uperf_summary)");
                                nv1.a(L4, m7, m8, new xo0(pp0Var2, 4));
                                u80Var3.a();
                                break;
                            default:
                                ex0[] ex0VarArr15 = pp0.x0;
                                xk1.A(pp0Var2, "this$0");
                                xk1.A(u80Var3, "$dialog");
                                int i22 = w80.f674a;
                                xm0 L5 = pp0Var2.L();
                                String m9 = pp0Var2.m(R.string.tip);
                                xk1.z(m9, "getString(R.string.tip)");
                                String m10 = pp0Var2.m(R.string.schedule_uperf_gt_summary);
                                xk1.z(m10, "getString(R.string.schedule_uperf_gt_summary)");
                                nv1.a(L5, m9, m10, new xo0(pp0Var2, 2));
                                u80Var3.a();
                                break;
                        }
                    }
                });
                View findViewById8 = inflate2.findViewById(R.id.source_custom);
                findViewById8.setOnClickListener(new vh(pp0Var, findViewById8, m5, 21));
                findViewById7.setOnClickListener(new vo0(pp0Var, 17));
                break;
            case 10:
                ex0[] ex0VarArr11 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.u0.getClass();
                rw b2 = a41.b();
                if (b2 != null) {
                    String str9 = b2.f;
                    Locale locale2 = Locale.ENGLISH;
                    String l3 = dl1.l(locale2, "ENGLISH", str9, locale2, "this as java.lang.String).toLowerCase(locale)");
                    boolean z2 = am1.z2(l3, "uperf");
                    if (b2.d != 3 && !am1.d2(l3, "v3")) {
                        i7 = 0;
                    }
                    if (z2 && i7 != 0 && xk1.g(ga1.k(), a41.n)) {
                        pp0Var.S(new Intent(pp0Var.f(), (Class<?>) ActivityAppConfig2.class));
                        break;
                    }
                }
                if (!pp0Var.Y().isChecked()) {
                    int i18 = w80.f674a;
                    xm0 L3 = pp0Var.L();
                    String m6 = pp0Var.m(R.string.please_notice);
                    xk1.z(m6, "getString(R.string.please_notice)");
                    String m7 = pp0Var.m(R.string.schedule_dynamic_off);
                    xk1.z(m7, "getString(R.string.schedule_dynamic_off)");
                    nv1.a0(L3, m6, m7, new xo0(pp0Var, i5), null, 16);
                    break;
                } else {
                    pp0Var.S(new Intent(pp0Var.f(), (Class<?>) ActivityAppConfig2.class));
                    break;
                }
                break;
            case 11:
                ex0[] ex0VarArr12 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                new mz().V(pp0Var.L(), new xo0(pp0Var, i7));
                break;
            case 12:
                ex0[] ex0VarArr13 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.S(new Intent(pp0Var.f(), (Class<?>) ActivityAutoClick.class));
                break;
            case 13:
                ex0[] ex0VarArr14 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                wf1 wf1Var = new wf1(27, pp0Var);
                int i19 = w80.f674a;
                xm0 L4 = pp0Var.L();
                String m8 = pp0Var.m(R.string.thermal_one_key_policy);
                xk1.z(m8, "getString(R.string.thermal_one_key_policy)");
                String m9 = pp0Var.m(R.string.thermal_one_key_policy_desc);
                xk1.z(m9, "getString(R.string.thermal_one_key_policy_desc)");
                String m10 = pp0Var.m(R.string.btn_apply);
                xk1.z(m10, "getString(R.string.btn_apply)");
                t80 t80Var = new t80(m10, new zb(pp0Var, 17, wf1Var), 4);
                String m11 = pp0Var.m(R.string.btn_skip);
                xk1.z(m11, "getString(R.string.btn_skip)");
                nv1.g(L4, m8, m9, t80Var, new t80(m11, new wd(wf1Var, i6), 4));
                break;
            case 14:
                ex0[] ex0VarArr15 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                PageNode pageNode2 = new PageNode("");
                String m12 = pp0Var.m(R.string.kr_oppo);
                xk1.z(m12, "getString(R.string.kr_oppo)");
                pageNode2.setTitle(m12);
                pageNode2.setPageConfigPath("file:///android_asset/kr-script/oppo/oppo.xml");
                new sn(pp0Var.L()).C(pageNode2, null);
                break;
            case 15:
                ex0[] ex0VarArr16 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                PageNode pageNode3 = new PageNode("");
                String m13 = pp0Var.m(R.string.kr_vivo);
                xk1.z(m13, "getString(R.string.kr_vivo)");
                pageNode3.setTitle(m13);
                pageNode3.setPageConfigPath("file:///android_asset/kr-script/vivo/vivo.xml");
                new sn(pp0Var.L()).C(pageNode3, null);
                break;
            case 16:
                ex0[] ex0VarArr17 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                int i20 = w80.f674a;
                xm0 L5 = pp0Var.L();
                String m14 = pp0Var.m(R.string.tip);
                xk1.z(m14, "getString(R.string.tip)");
                String m15 = pp0Var.m(R.string.schedule_fas_rs_summary);
                xk1.z(m15, "getString(R.string.schedule_fas_rs_summary)");
                nv1.a(L5, m14, m15, new xo0(pp0Var, i4));
                break;
            default:
                ex0[] ex0VarArr18 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.d0("http://download.omarea.com/#/markdown?doc=%2F%2Fdownload.omarea.com%2Fscene9%2Fcompare%2Fhp_lp_ep.md&folder=scene9");
                break;
        }
    }
}
