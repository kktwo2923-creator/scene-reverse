package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.omarea.krscript.model.PageNode;
import com.omarea.ui.NavItem;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAddin;
import com.omarea.vtools.activities.ActivityAppConfig2;
import com.omarea.vtools.activities.ActivityAppContents;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityAutoClick;
import com.omarea.vtools.activities.ActivityChargeControl;
import com.omarea.vtools.activities.ActivityChargeStat;
import com.omarea.vtools.activities.ActivityCommandList;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityFiles;
import com.omarea.vtools.activities.ActivityFpsSessions;
import com.omarea.vtools.activities.ActivityImg;
import com.omarea.vtools.activities.ActivityMagisk;
import com.omarea.vtools.activities.ActivityMiuiThermal;
import com.omarea.vtools.activities.ActivityModules;
import com.omarea.vtools.activities.ActivityOplusORMS;
import com.omarea.vtools.activities.ActivityPerfBench;
import com.omarea.vtools.activities.ActivityPowerBench;
import com.omarea.vtools.activities.ActivityPowerStat;
import com.omarea.vtools.activities.ActivityProcess;
import com.omarea.vtools.activities.ActivityScreenTest;
import com.omarea.vtools.activities.ActivitySwap;
import com.omarea.xposed.XposedCheck;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class to0 extends tm0 implements View.OnClickListener {
    public static final fc0 Z;
    public static final /* synthetic */ ex0[] a0;
    public final gu1 W = xk1.n(R.id.nav_auto_click, this);
    public final String X;
    public final ArrayList Y;

    static {
        va1 va1Var = new va1(to0.class, "nav_auto_click", "getNav_auto_click()Lcom/omarea/ui/NavItem;");
        fd1.f150a.getClass();
        a0 = new ex0[]{va1Var};
        Z = new fc0(26, 0);
    }

    public to0() {
        f30 f30Var = f30.f142a;
        this.X = f30.u();
        this.Y = xk1.h("basic", "adb", "root");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089 A[SYNTHETIC] */
    @Override // a.tm0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(View view, Bundle bundle) {
        String str;
        int i;
        xk1.A(view, "view");
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.nav);
        int childCount = linearLayout.getChildCount();
        String str2 = this.X;
        boolean z = false;
        if (childCount >= 0) {
            int i2 = 0;
            while (true) {
                View childAt = linearLayout.getChildAt(i2);
                if (childAt instanceof GridLayout) {
                    GridLayout gridLayout = (GridLayout) childAt;
                    int childCount2 = gridLayout.getChildCount();
                    for (int i3 = 0; i3 < childCount2; i3++) {
                        View childAt2 = gridLayout.getChildAt(i3);
                        xk1.z(childAt2, "ele.getChildAt(index2)");
                        childAt2.setOnClickListener(this);
                        Object tag = childAt2.getTag();
                        String obj = tag != null ? tag.toString() : null;
                        if (obj != null) {
                            int hashCode = obj.hashCode();
                            if (hashCode != 96415) {
                                if (hashCode != 3506402) {
                                    if (hashCode == 93508654 && obj.equals("basic")) {
                                        i = 0;
                                    }
                                } else if (obj.equals("root")) {
                                    i = 2;
                                }
                            } else if (obj.equals("adb")) {
                                i = 1;
                            }
                            if (i <= this.Y.indexOf(str2)) {
                                childAt2.setEnabled(false);
                            }
                            childAt2.getId();
                        }
                        i = -1;
                        if (i <= this.Y.indexOf(str2)) {
                        }
                        childAt2.getId();
                    }
                }
                if (i2 == childCount) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (!xk1.g(str2, "root")) {
            if (xk1.g(str2, "adb")) {
                Object systemService = M().getSystemService("accessibility");
                xk1.y(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1).iterator();
                while (it.hasNext()) {
                    String id = it.next().getId();
                    xk1.z(id, "serviceInfo.id");
                    if (am1.e2(id, "AccessibilitySceneMode", false)) {
                        return;
                    }
                }
                ((NavItem) this.W.a(a0[0])).setVisibility(8);
                return;
            }
            return;
        }
        String str3 = Build.MANUFACTURER;
        if (str3 != null) {
            Locale locale = Locale.ENGLISH;
            str = dl1.l(locale, "ENGLISH", str3, locale, "this as java.lang.String).toLowerCase(locale)");
        } else {
            str = "";
        }
        View view2 = this.H;
        View findViewById = view2 != null ? view2.findViewById(R.id.nav_miui_thermal) : null;
        View view3 = this.H;
        View findViewById2 = view3 != null ? view3.findViewById(R.id.nav_oplus_orms) : null;
        if (findViewById != null) {
            findViewById.setEnabled(xk1.g(str, "xiaomi") || xk1.g(str, "poco"));
        }
        if (findViewById2 != null) {
            String str4 = v51.b;
            if (str3 != null) {
                String lowerCase = str3.toLowerCase();
                if (lowerCase.equals("realme") || lowerCase.equals("oppo") || lowerCase.equals("oneplus")) {
                    z = mz.p("/odm/etc/orms/orms_core_config.xml") || mz.p(v51.b);
                }
            }
            findViewById2.setEnabled(z);
        }
    }

    public final void T(Runnable runnable) {
        int i = 1;
        try {
            if (M().getPackageManager().getPackageInfo("com.omarea.vaddin", 0) != null) {
                if (XposedCheck.xposedIsRunning()) {
                    runnable.run();
                    return;
                } else {
                    Toast.makeText(f(), m(R.string.scene_addin_disabled), 1).show();
                    return;
                }
            }
        } catch (Exception unused) {
        }
        int i2 = w80.f674a;
        Context M = M();
        String m = m(R.string.scene_addin_miss);
        xk1.z(m, "getString(R.string.scene_addin_miss)");
        String m2 = m(R.string.scene_addin_miss_desc);
        xk1.z(m2, "getString(R.string.scene_addin_miss_desc)");
        nv1.a0(M, m, m2, new so0(this, i), null, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i;
        int id;
        PageNode pageNode;
        if (view == null) {
            return;
        }
        Object tag = view.getTag();
        String str = null;
        String obj = tag != null ? tag.toString() : null;
        int i2 = 0;
        if (obj != null) {
            int hashCode = obj.hashCode();
            if (hashCode != 96415) {
                if (hashCode != 3506402) {
                    if (hashCode == 93508654 && obj.equals("basic")) {
                        i = 0;
                    }
                } else if (obj.equals("root")) {
                    i = 2;
                }
            } else if (obj.equals("adb")) {
                i = 1;
            }
            if (i > this.Y.indexOf(this.X)) {
                if (i == 1) {
                    Toast.makeText(view.getContext(), m(R.string.only_adb_mode), 0).show();
                    return;
                } else if (i == 2) {
                    Toast.makeText(view.getContext(), m(R.string.only_root_mode), 0).show();
                    return;
                }
            }
            id = view.getId();
            if (id != R.id.nav_applictions) {
                S(new Intent(view.getContext(), (Class<?>) ActivityApplications.class));
                return;
            }
            if (id == R.id.nav_activities) {
                S(new Intent(view.getContext(), (Class<?>) ActivityAppContents.class));
                return;
            }
            if (id == R.id.nav_freeze) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setClassName("com.omarea.vtools", "com.omarea.vtools.activities.ActivityFreezeApps2");
                S(intent);
                return;
            }
            if (id == R.id.nav_swap) {
                S(new Intent(view.getContext(), (Class<?>) ActivitySwap.class));
                return;
            }
            if (id == R.id.nav_charge) {
                S(new Intent(view.getContext(), (Class<?>) ActivityChargeStat.class));
                return;
            }
            if (id == R.id.nav_charge_control) {
                ym1 ym1Var = new ym1(ps.f);
                ym1 ym1Var2 = new ym1(ps.e);
                if (((Boolean) ym1Var.a()).booleanValue() || ((Boolean) ym1Var2.a()).booleanValue() || rs.a()) {
                    S(new Intent(view.getContext(), (Class<?>) ActivityChargeControl.class));
                    return;
                } else {
                    Toast.makeText(view.getContext(), m(R.string.device_unsupport), 0).show();
                    return;
                }
            }
            if (id == R.id.nav_power_utilization) {
                S(new Intent(view.getContext(), (Class<?>) ActivityPowerStat.class));
                return;
            }
            if (id == R.id.nav_img) {
                String str2 = ir.f256a;
                String[] strArr = {"/dev/block/bootdevice/by-name", "/dev/block/by-name", "/dev/block/platform/bootdevice/by-name"};
                for (int i3 = 0; i3 < 3; i3++) {
                    String str3 = strArr[i3];
                    xk1.A(str3, "path");
                    File file = new File(str3);
                    if (!file.exists() || !file.isDirectory()) {
                        f30 f30Var = f30.f142a;
                        if (!am1.z2(f30.M("path-basic-info", str3, 10000L), "dir")) {
                        }
                    }
                    str = str3;
                }
                if (str != null) {
                    S(new Intent(view.getContext(), (Class<?>) ActivityImg.class));
                    return;
                } else {
                    Toast.makeText(view.getContext(), m(R.string.device_unsupport), 0).show();
                    return;
                }
            }
            if (id == R.id.nav_core_control) {
                S(new Intent(view.getContext(), (Class<?>) ActivityCpuControl.class));
                return;
            }
            if (id == R.id.nav_miui_thermal) {
                String str4 = Build.MANUFACTURER;
                xk1.z(str4, "MANUFACTURER");
                Locale locale = Locale.ENGLISH;
                String l = dl1.l(locale, "ENGLISH", str4, locale, "this as java.lang.String).toLowerCase(locale)");
                if (xk1.g(l, "vivo") || xk1.g(l, "iqoo")) {
                    new rt();
                    if (mz.I()) {
                        d80 d80Var = new d80((p5) L(), 0);
                        String str5 = u01.E;
                        ArrayList arrayList = new ArrayList();
                        File file2 = new File("/vendor/etc/thermal");
                        Pattern compile = Pattern.compile("thermal_policy_[0-9]{2}.conf");
                        xk1.z(compile, "compile(pattern)");
                        if (file2.canRead()) {
                            String[] list = file2.list();
                            int length = list.length;
                            while (i2 < length) {
                                String str6 = list[i2];
                                xk1.A(str6, "input");
                                if (compile.matcher(str6).matches()) {
                                    arrayList.add(str6);
                                }
                                i2++;
                            }
                        }
                        if (arrayList.size() > 0) {
                            p5 p5Var = d80Var.f100a;
                            boolean z = p5Var.getThemeMode().f553a;
                            ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                String str7 = (String) it.next();
                                xk1.z(str7, "it");
                                arrayList2.add(new mj1(str7, str7));
                            }
                            a90 a90Var = new a90(z, arrayList2, false, new y1(5, d80Var), 7);
                            a90Var.t0 = "切换温控配置";
                            a90Var.Z();
                            a90Var.W(p5Var.getSupportFragmentManager(), "ThermalPolicy");
                            return;
                        }
                    }
                }
                S(new Intent(view.getContext(), (Class<?>) ActivityMiuiThermal.class));
                return;
            }
            if (id == R.id.nav_oplus_orms) {
                S(new Intent(view.getContext(), (Class<?>) ActivityOplusORMS.class));
                return;
            }
            if (id == R.id.nav_app_scene) {
                S(new Intent(view.getContext(), (Class<?>) ActivityAppConfig2.class));
                return;
            }
            if (id == R.id.nav_app_magisk) {
                S(new Intent(view.getContext(), (Class<?>) ActivityMagisk.class));
                return;
            }
            if (id == R.id.nav_modules) {
                S(new Intent(view.getContext(), (Class<?>) ActivityModules.class));
                return;
            }
            if (id == R.id.nav_xposed_app) {
                T(new zb(view, 16, this));
                return;
            }
            if (id == R.id.nav_xposed_global) {
                T(new so0(this, i2));
                return;
            }
            if (id == R.id.nav_processes) {
                S(new Intent(view.getContext(), (Class<?>) ActivityProcess.class));
                return;
            }
            if (id == R.id.nav_fps_chart) {
                S(new Intent(view.getContext(), (Class<?>) ActivityFpsSessions.class));
                return;
            }
            if (id == R.id.nav_additional) {
                S(new Intent(view.getContext(), (Class<?>) ActivityAddin.class));
                return;
            }
            if (id == R.id.nav_screen_test) {
                S(new Intent(view.getContext(), (Class<?>) ActivityScreenTest.class));
                return;
            }
            if (id == R.id.nav_perf_bench) {
                S(new Intent(view.getContext(), (Class<?>) ActivityPerfBench.class));
                return;
            }
            if (id == R.id.nav_power_bench) {
                S(new Intent(view.getContext(), (Class<?>) ActivityPowerBench.class));
                return;
            }
            if (id == R.id.nav_dpi_adb) {
                k50 k50Var = new k50(L());
                Display defaultDisplay = L().getWindowManager().getDefaultDisplay();
                xk1.z(defaultDisplay, "requireActivity().windowManager.defaultDisplay");
                k50Var.d(defaultDisplay, L());
                return;
            }
            if (id == R.id.nav_dex2oat_adb) {
                new e50((p5) L(), 0).d();
                return;
            }
            if (id != R.id.nav_additional_all) {
                if (id == R.id.nav_app_files) {
                    S(new Intent(view.getContext(), (Class<?>) ActivityFiles.class));
                    return;
                } else if (id == R.id.nav_command_list) {
                    S(new Intent(view.getContext(), (Class<?>) ActivityCommandList.class));
                    return;
                } else {
                    if (id == R.id.nav_auto_click) {
                        S(new Intent(view.getContext(), (Class<?>) ActivityAutoClick.class));
                        return;
                    }
                    return;
                }
            }
            new bk().b(M());
            xm0 L = L();
            if (bk.f != null) {
                pageNode = new PageNode("");
                if (bk.f.containsKey("page_list_config_sh")) {
                    pageNode.setPageConfigSh((String) bk.f.get("page_list_config_sh"));
                }
                if (bk.f.containsKey("page_list_config")) {
                    pageNode.setPageConfigPath((String) bk.f.get("page_list_config"));
                }
            } else {
                pageNode = null;
            }
            if (pageNode != null) {
                sn snVar = new sn(L);
                String m = m(R.string.menu_additional);
                xk1.z(m, "getString(R.string.menu_additional)");
                pageNode.setTitle(m);
                snVar.C(pageNode, null);
                return;
            }
            return;
        }
        i = -1;
        if (i > this.Y.indexOf(this.X)) {
        }
        id = view.getId();
        if (id != R.id.nav_applictions) {
        }
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        f30 f30Var = f30.f142a;
        String u = f30.u();
        int hashCode = u.hashCode();
        int i = R.layout.fragment_nav_basic;
        if (hashCode != 96415) {
            if (hashCode != 3506402) {
                if (hashCode == 93508654) {
                    u.equals("basic");
                }
            } else if (u.equals("root")) {
                i = R.layout.fragment_nav;
            }
        } else if (u.equals("adb")) {
            i = R.layout.fragment_nav_adb;
        }
        return layoutInflater.inflate(i, viewGroup, false);
    }

    @Override // a.tm0
    public final void z() {
        this.F = true;
        if (this.C) {
            return;
        }
        L().setTitle(m(R.string.app_name));
    }
}
