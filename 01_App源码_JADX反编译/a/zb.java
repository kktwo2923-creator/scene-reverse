package a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.model.ProcessInfo;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;
import com.omarea.vtools.activities.ActivityModuleUpload;
import com.omarea.vtools.activities.ActivityOplusORMS;
import com.omarea.vtools.activities.ActivityPowerBench;
import com.omarea.vtools.activities.ActivityProcess;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class zb implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zb(Object obj, int i, Object obj2) {
        this.c = i;
        this.e = obj;
        this.d = obj2;
    }

    public /* synthetic */ zb(Object obj, String str, int i) {
        this.c = i;
        this.d = obj;
        this.e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x054e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        qu0 qu0Var;
        yx1 yx1Var;
        String str;
        uk ukVar;
        int i = this.c;
        final int i2 = 1;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String str2 = (String) obj2;
                jw0 jw0Var = (jw0) obj;
                ex0[] ex0VarArr = ActivityMiuiCloudProfile.v;
                xk1.A(str2, "$fileName");
                xk1.A(jw0Var, "$json");
                String r = jw0Var.r(2);
                xk1.z(r, "json.toString(2)");
                if (mz.Y(str2, r)) {
                    fq fqVar = Scene.e;
                    nv1.Y("OK", 0);
                    break;
                }
                break;
            case 1:
                ActivityMiuiCloudProfile activityMiuiCloudProfile = (ActivityMiuiCloudProfile) obj2;
                jw0 jw0Var2 = (jw0) obj;
                ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                xk1.A(activityMiuiCloudProfile, "this$0");
                xk1.A(jw0Var2, "$data");
                String r2 = jw0Var2.r(2);
                xk1.z(r2, "data.toString(2)");
                activityMiuiCloudProfile.x(r2);
                activityMiuiCloudProfile.u();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                MagiskModuleUnofficial magiskModuleUnofficial = (MagiskModuleUnofficial) obj2;
                ActivityModuleUpload activityModuleUpload = (ActivityModuleUpload) obj;
                ex0[] ex0VarArr3 = ActivityModuleUpload.q;
                xk1.A(magiskModuleUnofficial, "$module");
                xk1.A(activityModuleUpload, "this$0");
                q30.K0(q30.b(za0.b), null, new uc(magiskModuleUnofficial, activityModuleUpload, null), 3);
                break;
            case 3:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ex0[] ex0VarArr4 = ActivityOplusORMS.i;
                xk1.A(str3, "$fileName");
                xk1.A(str4, "$content");
                if (!mz.Y(str3, str4)) {
                    fq fqVar2 = Scene.e;
                    nv1.Y(">_<", 0);
                    break;
                } else {
                    fq fqVar3 = Scene.e;
                    nv1.Y("OK, ^_^", 0);
                    break;
                }
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ActivityPowerBench activityPowerBench = (ActivityPowerBench) obj2;
                ArrayList<w81> arrayList = (ArrayList) obj;
                ex0[] ex0VarArr5 = ActivityPowerBench.U;
                xk1.A(activityPowerBench, "this$0");
                xk1.A(arrayList, "$records");
                activityPowerBench.t().setSamples(arrayList);
                break;
            case 5:
                ActivityProcess activityProcess = (ActivityProcess) obj2;
                ArrayList<ProcessInfo> arrayList2 = (ArrayList) obj;
                ex0[] ex0VarArr6 = ActivityProcess.x;
                xk1.A(activityProcess, "this$0");
                xk1.A(arrayList2, "$data");
                if (!activityProcess.n) {
                    qk qkVar = activityProcess.m;
                    if (qkVar != null) {
                        qkVar.g = arrayList2;
                        qkVar.r();
                        qkVar.s();
                        break;
                    }
                } else {
                    activityProcess.v().setList(arrayList2);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                String str5 = (String) obj2;
                ActivityStartSplash activityStartSplash = (ActivityStartSplash) obj;
                fc0 fc0Var = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                int hashCode = str5.hashCode();
                if (hashCode == 96415) {
                    if (str5.equals("adb")) {
                        activityStartSplash.k();
                        break;
                    }
                } else if (hashCode == 3506402) {
                    if (str5.equals("root")) {
                        activityStartSplash.m();
                        break;
                    }
                } else if (hashCode == 93508654 && str5.equals("basic")) {
                    activityStartSplash.l();
                    break;
                }
                break;
            case 7:
                final k50 k50Var = (k50) obj2;
                Handler handler = (Handler) obj;
                xk1.A(k50Var, "this$0");
                xk1.A(handler, "$handler");
                Activity activity = k50Var.f303a;
                View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_addin_dpi_confirm, (ViewGroup) null);
                TextView textView = (TextView) inflate.findViewById(R.id.dpi_modify_timeout);
                int i3 = w80.f674a;
                final u80 m = nv1.m(activity, inflate, false);
                cd1 cd1Var = new cd1();
                cd1Var.c = 30;
                new Timer("ModifyDPI").schedule(new j50(cd1Var, m, handler, k50Var, textView), 1000L, 1000L);
                textView.setText(String.valueOf(cd1Var.c));
                final int i4 = 0;
                ((Button) inflate.findViewById(R.id.btn_cancel)).setOnClickListener(new View.OnClickListener() { // from class: a.i50
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = i4;
                        k50 k50Var2 = k50Var;
                        u80 u80Var = m;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(k50Var2, "this$0");
                                u80Var.a();
                                f30.l(2000L, "wm size reset\nwm density reset\nwm overscan reset\n");
                                f30.l(2000L, "settings put system pointer_location 0");
                                break;
                            default:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(k50Var2, "this$0");
                                u80Var.a();
                                f30.l(2000L, "settings put system pointer_location 0");
                                break;
                        }
                    }
                });
                ((Button) inflate.findViewById(R.id.btn_confirm)).setOnClickListener(new View.OnClickListener() { // from class: a.i50
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = i2;
                        k50 k50Var2 = k50Var;
                        u80 u80Var = m;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(k50Var2, "this$0");
                                u80Var.a();
                                f30.l(2000L, "wm size reset\nwm density reset\nwm overscan reset\n");
                                f30.l(2000L, "settings put system pointer_location 0");
                                break;
                            default:
                                xk1.A(u80Var, "$dialog");
                                xk1.A(k50Var2, "this$0");
                                u80Var.a();
                                f30.l(2000L, "settings put system pointer_location 0");
                                break;
                        }
                    }
                });
                f30 f30Var = f30.f142a;
                f30.l(2000L, "settings put system pointer_location 1");
                break;
            case 8:
                TextView textView2 = (TextView) obj2;
                cd1 cd1Var2 = (cd1) obj;
                int i5 = j50.h;
                xk1.A(cd1Var2, "$timeOut");
                try {
                    textView2.setText(String.valueOf(cd1Var2.c));
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 9:
                String str6 = (String) obj2;
                v50 v50Var = (v50) obj;
                xk1.A(str6, "$text");
                xk1.A(v50Var, "this$0");
                Pattern compile = Pattern.compile("^\\[.*]$");
                xk1.z(compile, "compile(pattern)");
                boolean matches = compile.matcher(str6).matches();
                TextView textView3 = v50Var.d;
                if (!matches) {
                    textView3.setText(str6);
                    break;
                } else {
                    Context context = v50Var.f633a;
                    String string = context.getString(R.string.apps_op_translate_copy);
                    xk1.z(string, "context.getString(R.string.apps_op_translate_copy)");
                    String t2 = am1.t2(str6, "[copy ", string);
                    String string2 = context.getString(R.string.apps_op_translate_uninstall);
                    xk1.z(string2, "context.getString(R.stri…s_op_translate_uninstall)");
                    String t22 = am1.t2(t2, "[uninstall ", string2);
                    String string3 = context.getString(R.string.apps_op_translate_install);
                    xk1.z(string3, "context.getString(R.stri…pps_op_translate_install)");
                    String t23 = am1.t2(t22, "[install ", string3);
                    String string4 = context.getString(R.string.apps_op_translate_restore);
                    xk1.z(string4, "context.getString(R.stri…pps_op_translate_restore)");
                    String t24 = am1.t2(t23, "[restore ", string4);
                    String string5 = context.getString(R.string.apps_op_translate_backup);
                    xk1.z(string5, "context.getString(R.stri…apps_op_translate_backup)");
                    String t25 = am1.t2(t24, "[backup ", string5);
                    String string6 = context.getString(R.string.apps_op_translate_show);
                    xk1.z(string6, "context.getString(R.string.apps_op_translate_show)");
                    String t26 = am1.t2(t25, "[unhide ", string6);
                    String string7 = context.getString(R.string.apps_op_translate_hide);
                    xk1.z(string7, "context.getString(R.string.apps_op_translate_hide)");
                    String t27 = am1.t2(t26, "[hide ", string7);
                    String string8 = context.getString(R.string.apps_op_translate_delete);
                    xk1.z(string8, "context.getString(R.stri…apps_op_translate_delete)");
                    String t28 = am1.t2(t27, "[delete ", string8);
                    String string9 = context.getString(R.string.apps_op_translate_disable);
                    xk1.z(string9, "context.getString(R.stri…pps_op_translate_disable)");
                    String t29 = am1.t2(t28, "[disable ", string9);
                    String string10 = context.getString(R.string.apps_op_translate_enable);
                    xk1.z(string10, "context.getString(R.stri…apps_op_translate_enable)");
                    String t210 = am1.t2(t29, "[enable ", string10);
                    String string11 = context.getString(R.string.apps_op_translate_clear_cache);
                    xk1.z(string11, "context.getString(R.stri…op_translate_clear_cache)");
                    String t211 = am1.t2(t210, "[trim caches ", string11);
                    String string12 = context.getString(R.string.apps_op_translate_clear_data);
                    xk1.z(string12, "context.getString(R.stri…_op_translate_clear_data)");
                    String t212 = am1.t2(t211, "[clear ", string12);
                    String string13 = context.getString(R.string.apps_op_translate_skip);
                    xk1.z(string13, "context.getString(R.string.apps_op_translate_skip)");
                    String t213 = am1.t2(t212, "[skip ", string13);
                    String string14 = context.getString(R.string.apps_op_translate_link);
                    xk1.z(string14, "context.getString(R.string.apps_op_translate_link)");
                    String t214 = am1.t2(t213, "[link ", string14);
                    String string15 = context.getString(R.string.apps_op_translate_compile);
                    xk1.z(string15, "context.getString(R.stri…pps_op_translate_compile)");
                    textView3.setText(am1.t2(t214, "[compile ", string15));
                    break;
                }
            case 10:
                p60 p60Var = (p60) obj;
                String str7 = (String) obj2;
                xk1.A(p60Var, "this$0");
                xk1.A(str7, "$copyData");
                p60Var.b(str7);
                break;
            case 11:
                ed1 ed1Var = (ed1) obj2;
                Runnable runnable = (Runnable) obj;
                xk1.A(ed1Var, "$outAbsPath");
                xk1.A(runnable, "$doCopy");
                mz.j((String) ed1Var.c);
                runnable.run();
                break;
            case 12:
                a80 a80Var = (a80) obj2;
                v80 v80Var = (v80) obj;
                lr0 lr0Var = a80Var.f;
                if (lr0Var != null) {
                    lr0Var.b();
                }
                v80Var.a();
                fq fqVar4 = Scene.e;
                dl1.o(a80Var.f17a, R.string.fs_op_failed, "activity.getString(R.string.fs_op_failed)", 0);
                break;
            case 13:
                String str8 = (String) obj2;
                d80 d80Var = (d80) obj;
                xk1.A(str8, "$file");
                xk1.A(d80Var, "this$0");
                String substring = str8.substring(am1.n2(str8, "_", 6) + 1, am1.n2(str8, ".", 6));
                xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                u01.a2(50331648, Integer.parseInt(substring));
                int i6 = w80.f674a;
                nv1.H(d80Var.f100a, "完工，但此操作并非一直生效。重启手机必然失效，切换应用/游戏也可能失效。", null);
                break;
            case 14:
                u90 u90Var = (u90) obj2;
                ql qlVar = (ql) obj;
                xk1.A(u90Var, "this$0");
                xk1.A(qlVar, "$xposedExtension");
                Object obj3 = qlVar.e;
                if (((qu0) obj3) != null) {
                    try {
                        qu0Var = (qu0) obj3;
                    } catch (Exception unused2) {
                    }
                    if (qu0Var != null) {
                        yx1 yx1Var2 = new yx1();
                        ou0 ou0Var = (ou0) qu0Var;
                        yx1Var2.f755a = ou0Var.a("com.android.systemui_hide_su");
                        yx1Var2.b = ou0Var.a("android_dis_service_foreground");
                        yx1Var2.c = ou0Var.a("reverse_optimizer");
                        yx1Var2.d = ou0Var.a("android_scroll");
                        yx1Var = yx1Var2;
                        if (yx1Var == null) {
                            View inflate2 = u90Var.b.getLayoutInflater().inflate(R.layout.dialog_xposed_global_config, (ViewGroup) null);
                            int i7 = w80.f674a;
                            Activity activity2 = u90Var.b;
                            xk1.z(inflate2, "view");
                            u80 m2 = nv1.m(activity2, inflate2, true);
                            SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.xposed_android_scroll);
                            switchOptionItemView.setChecked(yx1Var.d);
                            SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate2.findViewById(R.id.xposed_root_icon_hide);
                            switchOptionItemView2.setChecked(yx1Var.f755a);
                            SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate2.findViewById(R.id.xposed_foreground_disable);
                            switchOptionItemView3.setChecked(yx1Var.b);
                            SwitchOptionItemView switchOptionItemView4 = (SwitchOptionItemView) inflate2.findViewById(R.id.xposed_reverse_optimizer);
                            switchOptionItemView4.setChecked(yx1Var.c);
                            inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new pa0(m2, 0, qlVar));
                            inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new zg(m2, yx1Var, switchOptionItemView, switchOptionItemView2, switchOptionItemView3, switchOptionItemView4, qlVar, u90Var));
                            break;
                        }
                    }
                }
                yx1Var = null;
                if (yx1Var == null) {
                }
                break;
            case 15:
                do0 do0Var = (do0) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ex0[] ex0VarArr7 = do0.X0;
                do0Var.getClass();
                uk ukVar2 = (uk) ((ListView) do0Var.A0.a(do0.X0[30])).getAdapter();
                if (ukVar2 != null) {
                    xk1.A(arrayList3, "processes");
                    ukVar2.d = arrayList3;
                    ukVar2.b();
                    ukVar2.c();
                    break;
                }
                break;
            case 16:
                View view = (View) obj2;
                to0 to0Var = (to0) obj;
                fc0 fc0Var2 = to0.Z;
                xk1.A(view, "$this_run");
                xk1.A(to0Var, "this$0");
                to0Var.S(new Intent(view.getContext(), (Class<?>) ActivityAppXposedConfig.class));
                break;
            case 17:
                pp0 pp0Var = (pp0) obj2;
                lr0 lr0Var2 = (lr0) obj;
                ex0[] ex0VarArr8 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                xk1.A(lr0Var2, "$next");
                Context M = pp0Var.M();
                String absolutePath = M.getDatabasePath("user_configure.db").getAbsolutePath();
                xk1.z(absolutePath, "targetPath");
                String packageName = M.getPackageName();
                xk1.z(packageName, "context.packageName");
                String t215 = am1.t2(absolutePath, packageName, "com.miui.powerkeeper");
                String str9 = "cp -f " + t215 + " " + absolutePath + " && chmod 777 " + absolutePath + "\ncp -f " + t215 + "-journal " + absolutePath + "-journal && chmod 777 " + absolutePath + "-journal";
                xk1.A(str9, "shell");
                f30 f30Var2 = f30.f142a;
                f30.m(str9);
                z81 z81Var = new z81(M, "user_configure.db");
                z81.b(z81Var.a(), "xo_temp_threshold", "80");
                z81.b(z81Var.a(), "xo_temp_thresholdclr", "68");
                z81.b(z81Var.a(), "allowed_kill_some_back_pro_battery_temp_threshold", "53");
                z81.b(z81Var.a(), "allowed_kill_all_back_pro_battery_temp_threshold", "55");
                z81.b(z81Var.a(), "allowed_show_dialog_temp_threshhold", "53");
                z81.b(z81Var.a(), "allowed_show_benchmark_dialog_temp_threshhold", "50");
                z81.b(z81Var.a(), "exit_foreground_app_enable", "false");
                z81.b(z81Var.a(), "kill_some_back_pro_enable", "false");
                z81.b(z81Var.a(), "kill_all_back_pro_enable", "false");
                z81.b(z81Var.a(), "enable", "false");
                z81.b(z81Var.a(), "allowed_kill_battery_temp_threshhold", "55");
                z81.b(z81Var.a(), "key_thermal_enable", "false");
                z81.b(z81Var.a(), "key_temp_threshold", "60");
                z81.b(z81Var.a(), "key_temp_threshold_xo_thermal", "68");
                z81.b(z81Var.a(), "key_temp_threshold_bl_thermal", "80");
                z81.b(z81Var.a(), "txpower", "false");
                z81.b(z81Var.a(), "thermal_IECtest_config_enable", "false");
                z81.b(z81Var.a(), "thermal_sptm_config_enable", "false");
                String absolutePath2 = M.getDatabasePath("user_configure.db").getAbsolutePath();
                xk1.z(absolutePath2, "targetPath");
                String packageName2 = M.getPackageName();
                xk1.z(packageName2, "context.packageName");
                String t216 = am1.t2(absolutePath2, packageName2, "com.miui.powerkeeper");
                String str10 = "cp -f " + absolutePath2 + " " + t216 + "\nchmod 0660 " + t216 + "\nrestorecon -DFR " + t216 + "\nchown system:system " + t216 + "\nam force-stop com.miui.powerkeeper";
                xk1.A(str10, "shell");
                f30.m(str10);
                vw0 n = ga1.n(pp0Var.M(), "SmartP.db");
                String b = n.b("booster_config");
                if (b.length() > 0) {
                    try {
                        jw0 a2 = vw0.a(n, new jw0(b));
                        if (a2 != null && !xk1.g(a2.r(2), b)) {
                            n.d(a2, "booster_config");
                        }
                    } catch (Throwable th) {
                        xk1.R(th);
                    }
                }
                vw0 n2 = ga1.n(pp0Var.M(), "teg_config.db");
                String b2 = n2.b("booster_config");
                if (b2.length() > 0) {
                    try {
                        jw0 a3 = vw0.a(n2, new jw0(b2));
                        if (a3 != null && !xk1.g(a3.r(2), b2)) {
                            n2.d(a3, "booster_config");
                        }
                    } catch (Throwable th2) {
                        xk1.R(th2);
                    }
                }
                fq fqVar5 = Scene.e;
                nv1.Y("^_^", 0);
                lr0Var2.b();
                break;
            case 18:
                pp0 pp0Var2 = (pp0) obj2;
                Runnable runnable2 = (Runnable) obj;
                ex0[] ex0VarArr9 = pp0.x0;
                xk1.A(pp0Var2, "this$0");
                xk1.A(runnable2, "$onOK");
                pp0Var2.w0.getClass();
                rw b3 = a41.b();
                if (b3 != null && b3.i.length() > 0) {
                    List w2 = am1.w2(b3.i, new String[]{","}, 0, 6);
                    ArrayList arrayList4 = new ArrayList(sq.Y1(w2, 10));
                    Iterator it = w2.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(am1.D2((String) it.next()).toString());
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (((String) next).length() > 0) {
                            arrayList5.add(next);
                        }
                    }
                    Iterator it3 = arrayList5.iterator();
                    while (it3.hasNext()) {
                        String str11 = (String) it3.next();
                        if (mz.k("/data/adb/modules/" + str11)) {
                            mz.Y("/data/adb/modules/" + str11 + "/disable", " ");
                        }
                    }
                }
                mz.j("/data/powercfg.sh");
                mz.j("/data/powercfg.json");
                mz.j("/data/powercfg-base.sh");
                ArrayList arrayList6 = ge0.f180a;
                ge0.a(ne0.u, null);
                try {
                    pp0Var2.e0();
                } catch (Throwable th3) {
                    xk1.R(th3);
                }
                runnable2.run();
                String m3 = pp0Var2.m(R.string.cmd_power_reboot);
                xk1.z(m3, "getString(R.string.cmd_power_reboot)");
                f30 f30Var3 = f30.f142a;
                f30.k(m3);
                break;
            case 19:
                zq0 zq0Var = (zq0) obj2;
                lr0 lr0Var3 = (lr0) obj;
                ex0[] ex0VarArr10 = zq0.v0;
                xk1.A(zq0Var, "this$0");
                xk1.A(lr0Var3, "$ifLogged");
                fq fqVar6 = Scene.e;
                String string16 = nv1.E().getString("user_name", "");
                if (string16 != null && string16.length() != 0) {
                    lr0Var3.b();
                    break;
                } else {
                    new hm1(zq0Var.L(), zq0Var.V(), (n90) zq0Var.r0.a()).v();
                    break;
                }
            case 20:
                w31 w31Var = (w31) obj;
                String str12 = (String) obj2;
                xk1.A(w31Var, "this$0");
                xk1.A(str12, "$logs");
                ((TextView) w31Var.d).setText(str12);
                break;
            case 21:
                gi0 gi0Var = (gi0) obj2;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj;
                uh0 uh0Var = gi0.z;
                xk1.A(gi0Var, "this$0");
                xk1.A(layoutParams, "$params");
                View view2 = gi0Var.o;
                if (view2 != null && view2.isAttachedToWindow()) {
                    int[] iArr = new int[2];
                    view2.getLocationOnScreen(iArr);
                    layoutParams.gravity = 8388659;
                    layoutParams.x = iArr[0];
                    WindowManager windowManager = gi0.A;
                    if (windowManager != null) {
                        windowManager.updateViewLayout(view2, layoutParams);
                        break;
                    }
                }
                break;
            case 22:
                gi0 gi0Var2 = (gi0) obj2;
                ne0 ne0Var = (ne0) obj;
                xk1.A(gi0Var2, "this$0");
                xk1.A(ne0Var, "$eventType");
                uh0 uh0Var2 = gi0.z;
                gi0Var2.d();
                int ordinal = ne0Var.ordinal();
                Context context2 = gi0Var2.f187a;
                if (ordinal != 0 && ordinal != 1) {
                    if (ordinal != 7 && ordinal != 8) {
                        dl1.r(context2, R.string.fps_record_stop_foreground, context2, 0);
                        break;
                    } else {
                        dl1.r(context2, R.string.fps_record_stop_screen, context2, 0);
                        break;
                    }
                } else {
                    dl1.r(context2, R.string.fps_record_stop_power, context2, 0);
                    break;
                }
                break;
            case 23:
                k41 k41Var = (k41) obj2;
                wi0 wi0Var = (wi0) obj;
                uh0 uh0Var3 = wi0.v;
                xk1.A(wi0Var, "this$0");
                if (k41Var != null) {
                    k41 k41Var2 = wi0Var.u;
                    if (k41Var2 == null || k41Var2.f302a != k41Var.f302a) {
                        str = "--%";
                    } else {
                        int i8 = k41Var.j - k41Var2.j;
                        int i9 = (k41Var.k - k41Var2.k) + i8;
                        str = i9 > 0 ? dl1.d((i8 * 100) / i9, "%") : "0%";
                    }
                    wi0Var.u = k41Var;
                    wi0Var.h.setText("POLICY: " + k41Var.b + "\nPRIO: " + k41Var.c + "\nNICE: " + k41Var.d + "\nCPU: " + k41Var.g + "\nCPUS: " + k41Var.h + "\nCPUSET: " + k41Var.i + "\nMIGRATIONS: " + k41Var.e + "\nBUSY_TIME: " + (k41Var.j / 1000) + "s\nIDLE_TIME: " + (k41Var.k / 1000) + "s\nBUSY(NOW): " + str + "\nUPTIME: " + (k41Var.f / 1000) + "s");
                    break;
                }
                break;
            case 24:
                sj0 sj0Var = (sj0) obj2;
                ed1 ed1Var2 = (ed1) obj;
                WindowManager windowManager2 = sj0.n;
                xk1.A(sj0Var, "this$0");
                xk1.A(ed1Var2, "$selectedMode");
                f30.A("custom-cache");
                sj0Var.e.e((String) ed1Var2.c, sj0Var.b(), "manual");
                break;
            case 25:
                bk0 bk0Var = (bk0) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                uh0 uh0Var4 = bk0.g;
                xk1.A(bk0Var, "this$0");
                xk1.A(arrayList7, "$data");
                if (bk0.h != null && (ukVar = bk0Var.d) != null) {
                    ukVar.d = arrayList7;
                    ukVar.b();
                    ukVar.c();
                    break;
                }
                break;
            default:
                gk0 gk0Var = (gk0) obj2;
                StringBuilder sb = (StringBuilder) obj;
                uh0 uh0Var5 = gk0.f;
                xk1.A(gk0Var, "this$0");
                xk1.A(sb, "$textBuilder");
                TextView textView4 = gk0Var.c;
                if (textView4 != null) {
                    textView4.setText((CharSequence) null);
                }
                TextView textView5 = gk0Var.c;
                if (textView5 != null) {
                    textView5.setText(am1.D2(sb));
                    break;
                }
                break;
        }
    }
}
