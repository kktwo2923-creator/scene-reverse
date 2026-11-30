package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class pp0 extends tm0 {
    public static final /* synthetic */ ex0[] x0;
    public final gu1 W = xk1.n(R.id.config_author, this);
    public final gu1 X = xk1.n(R.id.config_author_icon, this);
    public final gu1 Y = xk1.n(R.id.custom_balance, this);
    public final gu1 Z = xk1.n(R.id.custom_fast, this);
    public final gu1 a0 = xk1.n(R.id.custom_features, this);
    public final gu1 b0 = xk1.n(R.id.custom_modes, this);
    public final gu1 c0 = xk1.n(R.id.custom_performance, this);
    public final gu1 d0 = xk1.n(R.id.custom_powersave, this);
    public final gu1 e0 = xk1.n(R.id.custom_state, this);
    public final gu1 f0 = xk1.n(R.id.dynamic_control, this);
    public final gu1 g0 = xk1.n(R.id.dynamic_control_opts, this);
    public final gu1 h0 = xk1.n(R.id.extreme_performance, this);
    public final gu1 i0 = xk1.n(R.id.extreme_performance_on, this);
    public final gu1 j0 = xk1.n(R.id.first_mode_view, this);
    public final gu1 k0 = xk1.n(R.id.first_mode, this);
    public final gu1 l0 = xk1.n(R.id.nav_app_scene, this);
    public final gu1 m0 = xk1.n(R.id.nav_freeze, this);
    public final gu1 n0 = xk1.n(R.id.nav_more, this);
    public final gu1 o0 = xk1.n(R.id.nav_scene_service_not_active, this);
    public final gu1 p0 = xk1.n(R.id.nav_skip_ad, this);
    public final gu1 q0 = xk1.n(R.id.nav_thermal, this);
    public final gu1 r0 = xk1.n(R.id.pedestal_mode, this);
    public final gu1 s0 = xk1.n(R.id.pedestal_mode_view, this);
    public String t0 = "";
    public final a41 u0 = new a41();
    public final SharedPreferences v0;
    public final ma1 w0;

    static {
        va1 va1Var = new va1(pp0.class, "config_author", "getConfig_author()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        x0 = new ex0[]{va1Var, new va1(pp0.class, "config_author_icon", "getConfig_author_icon()Landroid/widget/ImageButton;"), new va1(pp0.class, "custom_balance", "getCustom_balance()Landroid/widget/TextView;"), new va1(pp0.class, "custom_fast", "getCustom_fast()Landroid/widget/TextView;"), new va1(pp0.class, "custom_features", "getCustom_features()Landroid/widget/ImageButton;"), new va1(pp0.class, "custom_modes", "getCustom_modes()Landroid/widget/LinearLayout;"), new va1(pp0.class, "custom_performance", "getCustom_performance()Landroid/widget/TextView;"), new va1(pp0.class, "custom_powersave", "getCustom_powersave()Landroid/widget/TextView;"), new va1(pp0.class, "custom_state", "getCustom_state()Landroid/widget/TextView;"), new va1(pp0.class, "dynamic_control", "getDynamic_control()Landroid/widget/Switch;"), new va1(pp0.class, "dynamic_control_opts", "getDynamic_control_opts()Landroid/widget/LinearLayout;"), new va1(pp0.class, "extreme_performance", "getExtreme_performance()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(pp0.class, "extreme_performance_on", "getExtreme_performance_on()Landroid/widget/Switch;"), new va1(pp0.class, "first_mode_view", "getFirst_mode_view()Landroid/widget/LinearLayout;"), new va1(pp0.class, "first_mode", "getFirst_mode()Lcom/omarea/common/ui/SelectView;"), new va1(pp0.class, "nav_app_scene", "getNav_app_scene()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(pp0.class, "nav_freeze", "getNav_freeze()Landroid/widget/TextView;"), new va1(pp0.class, "nav_more", "getNav_more()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(pp0.class, "nav_scene_service_not_active", "getNav_scene_service_not_active()Landroid/view/View;"), new va1(pp0.class, "nav_skip_ad", "getNav_skip_ad()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(pp0.class, "nav_thermal", "getNav_thermal()Landroid/widget/TextView;"), new va1(pp0.class, "pedestal_mode", "getPedestal_mode()Landroid/widget/Switch;"), new va1(pp0.class, "pedestal_mode_view", "getPedestal_mode_view()Landroid/widget/LinearLayout;")};
    }

    public pp0() {
        fq fqVar = Scene.e;
        this.v0 = nv1.u().getSharedPreferences("powercfg", 0);
        this.w0 = new ma1();
    }

    public static final Object T(pp0 pp0Var, kz kzVar) {
        Object C;
        pp0Var.getClass();
        C = f30.f142a.C("", "", "stop", "manual", "", false, false, kzVar);
        return C == m00.c ? C : ur1.f627a;
    }

    public static /* synthetic */ void b0(pp0 pp0Var, String str, int i) {
        if ((i & 1) != 0) {
            str = "normal";
        }
        pp0Var.a0(str, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00a8, code lost:
    
        if (r4 == null) goto L12;
     */
    /* JADX WARN: Type inference failed for: r14v18, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    @Override // a.tm0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(View view, Bundle bundle) {
        xk1.A(view, "view");
        int i = 0;
        Y().setOnClickListener(new vo0(this, i));
        Y().setOnCheckedChangeListener(new wo0(this, i));
        ex0[] ex0VarArr = x0;
        ((Switch) this.r0.a(ex0VarArr[21])).setOnClickListener(new vo0(this, 8));
        int i2 = 14;
        SelectView selectView = (SelectView) this.k0.a(ex0VarArr[14]);
        List E0 = xk1.E0(a41.i, a41.l, a41.j, a41.k);
        String[] stringArray = selectView.getResources().getStringArray(R.array.default_powercfg_mode_options);
        xk1.z(stringArray, "resources.getStringArray…lt_powercfg_mode_options)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            String str = stringArray[i3];
            xk1.z(str, "label");
            arrayList.add(new mj1(str, (String) E0.get(i4)));
            i3++;
            i4++;
        }
        selectView.setItems(arrayList);
        String string = this.v0.getString("*", a41.l);
        if (string != null) {
            if (!Boolean.valueOf(E0.contains(string)).booleanValue()) {
                string = null;
            }
        }
        string = a41.i;
        selectView.setValue(string);
        int i5 = 5;
        selectView.setOnItemSelected(new rj1(i5, this));
        vo0 vo0Var = new vo0(this, 9);
        int i6 = 1;
        ((ImageButton) this.X.a(ex0VarArr[1])).setOnClickListener(vo0Var);
        ((TextView) this.W.a(ex0VarArr[0])).setOnClickListener(vo0Var);
        int i7 = 15;
        int i8 = 10;
        ((BlurViewLinearLayout) this.l0.a(ex0VarArr[15])).setOnClickListener(new vo0(this, i8));
        this.o0.a(ex0VarArr[18]).setOnClickListener(new vo0(this, 11));
        ((BlurViewLinearLayout) this.p0.a(ex0VarArr[19])).setOnClickListener(new vo0(this, 12));
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            ((BlurViewLinearLayout) this.n0.a(ex0VarArr[17])).setVisibility(0);
            this.u0.getClass();
            if (!a41.d() && a41.b() == null) {
                a0("normal", true);
            }
            String str2 = Build.MANUFACTURER;
            xk1.z(str2, "MANUFACTURER");
            Locale locale = Locale.getDefault();
            xk1.z(locale, "getDefault()");
            String lowerCase = str2.toLowerCase(locale);
            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (xk1.g(lowerCase, "xiaomi") || xk1.g(lowerCase, "poco")) {
                Z().setOnClickListener(new vo0(this, 13));
            } else if ((xk1.g(lowerCase, "oppo") || xk1.g(lowerCase, "realme") || xk1.g(lowerCase, "oneplus")) && xk1.L0()) {
                Z().setOnClickListener(new vo0(this, i2));
            } else if ((xk1.g(lowerCase, "iqoo") || xk1.g(lowerCase, "vivo")) && xk1.L0()) {
                Z().setOnClickListener(new vo0(this, i7));
            } else if (xk1.g(lowerCase, "meizu") && xk1.L0()) {
                Z().setOnClickListener(new vo0(this, i6));
            } else {
                Z().setVisibility(8);
            }
        } else {
            Z().setVisibility(8);
        }
        ((TextView) this.m0.a(ex0VarArr[16])).setOnClickListener(new vo0(this, 2));
        ((Switch) this.i0.a(ex0VarArr[12])).setOnClickListener(new b71(i8));
        ar0 ar0Var = this.R;
        if (ar0Var == null) {
            throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
        }
        q30.K0(q30.c0(ar0Var), null, new jp0(this, null), 3);
        ((TextView) this.d0.a(ex0VarArr[7])).setOnClickListener(new vo0(this, 3));
        ((TextView) this.Y.a(ex0VarArr[2])).setOnClickListener(new vo0(this, 4));
        ((TextView) this.c0.a(ex0VarArr[6])).setOnClickListener(new vo0(this, i5));
        ((TextView) this.Z.a(ex0VarArr[3])).setOnClickListener(new vo0(this, 6));
        V().setOnClickListener(new vo0(this, 7));
    }

    public final void U(Runnable runnable) {
        if (!ga1.r()) {
            runnable.run();
            return;
        }
        int i = w80.f674a;
        xm0 L = L();
        String m = m(R.string.make_choice);
        xk1.z(m, "getString(R.string.make_choice)");
        String m2 = m(R.string.schedule_remove_outside);
        xk1.z(m2, "getString(R.string.schedule_remove_outside)");
        nv1.a0(L, m, m2, new zb(this, 18, runnable), null, 16);
    }

    public final ImageButton V() {
        return (ImageButton) this.a0.a(x0[4]);
    }

    public final LinearLayout W() {
        return (LinearLayout) this.b0.a(x0[5]);
    }

    public final TextView X() {
        return (TextView) this.e0.a(x0[8]);
    }

    public final Switch Y() {
        return (Switch) this.f0.a(x0[9]);
    }

    public final TextView Z() {
        return (TextView) this.q0.a(x0[20]);
    }

    public final void a0(String str, boolean z) {
        Context applicationContext = M().getApplicationContext();
        xk1.z(applicationContext, "this.requireContext().applicationContext");
        ph1 ph1Var = new ph1(applicationContext);
        fq fqVar = Scene.e;
        q30.K0(q30.b(za0.b), null, new ip0(ph1Var, str, z, !xk1.g(nv1.F("CLOUD_PROFILE_BRANCH", "normal"), str), this, null), 3);
    }

    public final void c0(String str) {
        Intent intent = new Intent(f(), (Class<?>) ActivityCpuControl.class);
        intent.putExtra("cpuModeName", str);
        S(intent);
    }

    public final void d0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            S(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0185, code lost:
    
        if (r4.equals("FAS_RS") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x018c, code lost:
    
        if (r4.equals("SOURCE_OUTSIDE") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015f, code lost:
    
        if (r11.length() != 0) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x025b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v15, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0() {
        String str;
        String F;
        Iterator<AccessibilityServiceInfo> it;
        int i;
        boolean z;
        ar0 ar0Var;
        if (this.C || this.v == null || !this.n) {
            return;
        }
        if (!ga1.r()) {
            ga1.p();
        }
        ql qlVar = a41.c;
        String l = ga1.l();
        this.t0 = l;
        int hashCode = l.hashCode();
        a41 a41Var = this.u0;
        boolean z2 = false;
        int i2 = 8;
        if (hashCode == -610722744) {
            if (l.equals("SOURCE_SCENE_CUSTOM")) {
                V().setVisibility(0);
                X().setVisibility(8);
                W().setVisibility(0);
            }
            X().setVisibility(8);
            V().setVisibility(8);
            W().setVisibility(8);
        } else if (hashCode != -273856726) {
            if (hashCode == 1873639777 && l.equals("SOURCE_OUTSIDE")) {
                a41Var.getClass();
                rw b = a41.b();
                if (b != null) {
                    X().setVisibility(0);
                    X().setText("🌏 Version: " + b.e + " " + b.d);
                } else {
                    X().setVisibility(8);
                }
                V().setVisibility(0);
                W().setVisibility(8);
            }
            X().setVisibility(8);
            V().setVisibility(8);
            W().setVisibility(8);
        } else {
            if (l.equals("SOURCE_SCENE_ONLINE")) {
                X().setVisibility(0);
                V().setVisibility(0);
                a41Var.getClass();
                rw b2 = a41.b();
                if (b2 != null) {
                    X().setText("🌍 Version: " + b2.e + " " + b2.d);
                } else {
                    TextView X = X();
                    fq fqVar = Scene.e;
                    X.setText("🌍 Version: " + nv1.E().getLong("CLOUD_PROFILE_VERSION", 0L));
                }
                W().setVisibility(8);
            }
            X().setVisibility(8);
            V().setVisibility(8);
            W().setVisibility(8);
        }
        ex0[] ex0VarArr = x0;
        TextView textView = (TextView) this.W.a(ex0VarArr[0]);
        String l2 = ga1.l();
        if (xk1.g(l2, "SOURCE_OUTSIDE")) {
            rw b3 = a41.b();
            str = b3 != null ? b3.f : null;
            if (str == null || str.length() == 0) {
                str = b3 != null ? b3.g : null;
                if (str != null) {
                }
            }
            textView.setText(str);
            Object systemService = M().getSystemService("accessibility");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
            while (true) {
                i = 1;
                if (it.hasNext()) {
                    z = false;
                } else {
                    String id = it.next().getId();
                    xk1.z(id, "serviceInfo.id");
                    if (am1.e2(id, "AccessibilitySceneMode", false)) {
                        z = true;
                    }
                }
            }
            boolean e0 = xk1.e0("dynamic_control", false);
            Y().setChecked(!e0 && (z || xk1.e0("daemon_auto", false)));
            this.o0.a(ex0VarArr[18]).setVisibility((!z || xk1.e0("daemon_auto", false)) ? 8 : 0);
            ((BlurViewLinearLayout) this.p0.a(ex0VarArr[19])).setVisibility(!z ? 0 : 8);
            ar0Var = this.R;
            if (ar0Var != null) {
                throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
            }
            q30.K0(q30.c0(ar0Var), za0.b, new op0(e0, this, null), 2);
            a41Var.getClass();
            rw b4 = a41.b();
            boolean z3 = b4 != null ? b4.b : false;
            if (!z3 && xk1.e0("pedestal_mode", false)) {
                fq fqVar2 = Scene.e;
                nv1.E().edit().putBoolean("pedestal_mode", false).apply();
            }
            LinearLayout linearLayout = (LinearLayout) this.s0.a(ex0VarArr[22]);
            if (z3) {
                i2 = 0;
            } else {
                fq fqVar3 = Scene.e;
                nv1.E().edit().putBoolean("pedestal_mode", false).apply();
            }
            linearLayout.setVisibility(i2);
            ex0 ex0Var = ex0VarArr[21];
            gu1 gu1Var = this.r0;
            ((Switch) gu1Var.a(ex0Var)).setOnCheckedChangeListener(new wo0(this, i));
            Switch r0 = (Switch) gu1Var.a(ex0VarArr[21]);
            if (z3 && xk1.e0("pedestal_mode", false)) {
                z2 = true;
            }
            r0.setChecked(z2);
            return;
        }
        fq fqVar4 = Scene.e;
        Application u = nv1.u();
        int hashCode2 = l2.hashCode();
        int i3 = R.string.source_outside;
        switch (hashCode2) {
            case -610722744:
                if (l2.equals("SOURCE_SCENE_CUSTOM")) {
                    i3 = R.string.source_custom;
                    break;
                }
                i3 = R.string.source_unknown;
                break;
            case -273856726:
                if (l2.equals("SOURCE_SCENE_ONLINE")) {
                    i3 = R.string.source_online;
                    break;
                }
                i3 = R.string.source_unknown;
                break;
            case 1873639777:
                break;
            case 2066636008:
                break;
            case 2097700060:
                if (l2.equals("SOURCE_NONE")) {
                    i3 = R.string.source_undefined;
                    break;
                }
                i3 = R.string.source_unknown;
                break;
            default:
                i3 = R.string.source_unknown;
                break;
        }
        String string = u.getString(i3);
        xk1.z(string, "Scene.context.getString(…ce_unknown\n            })");
        if (xk1.g(l2, "SOURCE_SCENE_ONLINE") && (F = nv1.F("CLOUD_PROFILE_BRANCH", "CLOUD_PROFILE_BRANCH")) != null) {
            int hashCode3 = F.hashCode();
            if (hashCode3 != -1039745817) {
                if (hashCode3 != 3243) {
                    if (hashCode3 == 3460 && F.equals("lp")) {
                        string = nv1.u().getString(R.string.schedule_fas);
                        xk1.z(string, "Scene.context.getString(R.string.schedule_fas)");
                    }
                } else if (F.equals("ep")) {
                    string = nv1.u().getString(R.string.schedule_ep);
                    xk1.z(string, "Scene.context.getString(R.string.schedule_ep)");
                }
            } else if (F.equals("normal")) {
                string = nv1.u().getString(R.string.schedule_hp);
                xk1.z(string, "Scene.context.getString(R.string.schedule_hp)");
            }
        }
        str = string;
        textView.setText(str);
        Object systemService2 = M().getSystemService("accessibility");
        xk1.y(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        it = ((AccessibilityManager) systemService2).getEnabledAccessibilityServiceList(-1).iterator();
        while (true) {
            i = 1;
            if (it.hasNext()) {
            }
        }
        boolean e02 = xk1.e0("dynamic_control", false);
        Y().setChecked(!e02 && (z || xk1.e0("daemon_auto", false)));
        this.o0.a(ex0VarArr[18]).setVisibility((!z || xk1.e0("daemon_auto", false)) ? 8 : 0);
        ((BlurViewLinearLayout) this.p0.a(ex0VarArr[19])).setVisibility(!z ? 0 : 8);
        ar0Var = this.R;
        if (ar0Var != null) {
        }
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_perf, viewGroup, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        if (a.xk1.g(a.nv1.F("platform", r1), r1) == false) goto L24;
     */
    @Override // a.tm0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z() {
        File[] listFiles;
        this.F = true;
        String str = this.t0;
        try {
            e0();
        } catch (Throwable th) {
            xk1.R(th);
        }
        if (Y().isChecked() && str.length() > 0 && !xk1.g(str, this.t0)) {
            ArrayList arrayList = ge0.f180a;
            ge0.a(ne0.u, null);
        }
        ql qlVar = a41.c;
        if (!xk1.g(ga1.l(), "SOURCE_SCENE_ONLINE")) {
            ma1.b(new ma1());
            return;
        }
        String B = mz.B();
        this.u0.getClass();
        if (a41.d()) {
            if (B.length() > 0) {
                fq fqVar = Scene.e;
            }
            Context applicationContext = M().getApplicationContext();
            xk1.z(applicationContext, "requireContext().applicationContext");
            q30.K0(q30.b(za0.b), null, new mp0(new ph1(applicationContext), this, null), 3);
            return;
        }
        ma1 ma1Var = new ma1();
        ma1Var.a();
        for (String str2 : xk1.h("/fas-params", "/features", "/objects", "/charge")) {
            String str3 = sg0.f545a;
            File file = new File(wk1.e(sg0.c(ma1Var.f370a), str2));
            if (file.exists() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    file2.delete();
                }
            }
        }
        fq fqVar2 = Scene.e;
        nv1.E().edit().remove("CLOUD_PROFILE_VERSION").remove("scene_profile_source").remove("CLOUD_PROFILE_BRANCH").putString("platform", B).apply();
        a0("normal", true);
        try {
            e0();
        } catch (Throwable th2) {
            xk1.R(th2);
        }
    }
}
