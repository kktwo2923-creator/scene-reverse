package a;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.Editable;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.FpsWatchSession;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.model.ProcessInfo;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.ui.procs.ProcessGroupView;
import com.omarea.vtools.AccessibilitySceneMode;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFiles;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityMiuiThermal;
import com.omarea.vtools.activities.ActivityModuleUpload;
import com.omarea.vtools.activities.ActivityPerfBench;
import com.omarea.vtools.activities.ActivitySwap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class vh implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vh(Object obj, Object obj2, Object obj3, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        Object obj;
        boolean z3;
        Object obj2;
        String obj3;
        ProcessInfo processInfo;
        wr0 onProcessClick;
        String r;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.c;
        String str = "";
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (i6) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ai aiVar = (ai) obj6;
                wh whVar = (wh) obj5;
                xh xhVar = (xh) obj4;
                xk1.A(aiVar, "this$0");
                xk1.A(whVar, "$item");
                xk1.A(xhVar, "$viewHolder");
                boolean z4 = aiVar.e;
                if (z4 || whVar.getSelected()) {
                    z = false;
                    z2 = true;
                    if (z4) {
                        whVar.setSelected(!whVar.getSelected());
                        CompoundButton compoundButton = xhVar.d;
                        if (compoundButton != null) {
                            compoundButton.setChecked(whVar.getSelected());
                        }
                    }
                } else {
                    Iterator it = aiVar.d.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (((wh) next).getSelected()) {
                                obj = next;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    wh whVar2 = (wh) obj;
                    z = false;
                    if (whVar2 != null) {
                        whVar2.setSelected(false);
                    }
                    z2 = true;
                    whVar.setSelected(true);
                    aiVar.notifyDataSetChanged();
                }
                n50 n50Var = aiVar.f;
                if (n50Var != null) {
                    n50Var.f402a.setChecked(aiVar.a().size() == n50Var.b.o0.size() ? z2 : z);
                    return;
                }
                return;
            case 1:
                dk dkVar = (dk) obj6;
                mj1 mj1Var = (mj1) obj5;
                pn pnVar = (pn) obj4;
                int i7 = dk.l;
                xk1.A(dkVar, "this$0");
                xk1.A(mj1Var, "$item");
                xk1.A(pnVar, "$viewHolder");
                if (dkVar.e) {
                    boolean z5 = !mj1Var.d;
                    mj1Var.d = z5;
                    CompoundButton compoundButton2 = (CompoundButton) pnVar.d;
                    if (compoundButton2 != null) {
                        compoundButton2.setChecked(z5);
                    }
                } else {
                    if (mj1Var.d) {
                        z3 = false;
                    } else {
                        Iterator it2 = dkVar.d.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (((mj1) next2).d) {
                                    obj2 = next2;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        mj1 mj1Var2 = (mj1) obj2;
                        if (mj1Var2 != null) {
                            mj1Var2.d = false;
                        }
                        mj1Var.d = true;
                        dkVar.notifyDataSetChanged();
                        z3 = true;
                    }
                    dkVar.j.i(mj1Var);
                    if (!z3) {
                        return;
                    }
                }
                y80 y80Var = dkVar.f;
                if (y80Var != null) {
                    y80Var.f739a.setChecked(dkVar.a().size() == y80Var.b.o0.size());
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ck ckVar = (ck) obj6;
                mj1 mj1Var3 = (mj1) obj5;
                bk bkVar = (bk) obj4;
                int i8 = ck.k;
                xk1.A(ckVar, "this$0");
                xk1.A(mj1Var3, "$item");
                xk1.A(bkVar, "$viewHolder");
                ArrayList arrayList = ckVar.i;
                boolean contains = arrayList.contains(mj1Var3);
                boolean z6 = ckVar.e;
                if (contains) {
                    if (z6) {
                        arrayList.remove(mj1Var3);
                        CompoundButton compoundButton3 = (CompoundButton) bkVar.d;
                        if (compoundButton3 != null) {
                            compoundButton3.setChecked(false);
                        }
                    }
                } else if (z6) {
                    arrayList.add(mj1Var3);
                    CompoundButton compoundButton4 = (CompoundButton) bkVar.d;
                    if (compoundButton4 != null) {
                        compoundButton4.setChecked(true);
                    }
                } else {
                    arrayList.clear();
                    arrayList.add(mj1Var3);
                    ckVar.notifyDataSetChanged();
                }
                if (z6) {
                    return;
                }
                ckVar.j.i(mj1Var3);
                return;
            case 3:
                wr0 wr0Var = (wr0) obj6;
                u80 u80Var = (u80) obj4;
                xk1.A(wr0Var, "$onConfirm");
                xk1.A(u80Var, "$dialog");
                Editable text = ((EditText) obj5).getText();
                if (text != null && (obj3 = text.toString()) != null) {
                    str = obj3;
                }
                if (((Boolean) wr0Var.i(str)).booleanValue()) {
                    u80Var.a();
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ql qlVar = (ql) obj6;
                TextView textView = (TextView) obj5;
                EditText editText = (EditText) obj4;
                xk1.A(qlVar, "this$0");
                i71 i71Var = (i71) qlVar.f;
                if (i71Var != null) {
                    ((y1) i71Var).c(new k71(textView, qlVar, editText));
                    return;
                }
                return;
            case 5:
                o71 o71Var = (o71) obj6;
                TextView textView2 = (TextView) obj5;
                TextView textView3 = (TextView) obj4;
                xk1.A(o71Var, "this$0");
                xk1.z(textView2, "valueView");
                xk1.z(textView3, "textView");
                boolean z7 = o71Var.c;
                ArrayList arrayList2 = o71Var.d;
                ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
                int i9 = 0;
                for (Object obj7 : arrayList2) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    mj1 mj1Var4 = new mj1();
                    mj1Var4.f378a = ((mj1) obj7).f378a;
                    mj1Var4.d = i9 == o71Var.e;
                    arrayList3.add(mj1Var4);
                    i9 = i10;
                }
                new a90(z7, new ArrayList(arrayList3), false, new a2(o71Var, textView2, textView3, 1), 7).W(o71Var.b.getSupportFragmentManager(), "params-single-select");
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                vi viVar = (vi) obj6;
                final zi ziVar = (zi) obj5;
                View view2 = (View) obj4;
                int i11 = vi.C;
                xk1.A(viVar, "this$0");
                xk1.A(ziVar, "this$1");
                xk1.A(view2, "$view");
                int d = viVar.d();
                if (d == -1) {
                    return;
                }
                Object obj8 = ziVar.o.get(d);
                xi xiVar = obj8 instanceof xi ? (xi) obj8 : null;
                if (xiVar == null) {
                    return;
                }
                final String str2 = xiVar.f713a.packageName;
                if (ziVar.l) {
                    xk1.z(str2, "app");
                    if (str2.length() == 0 || xk1.g(str2, "Others")) {
                        return;
                    }
                    final boolean q = ziVar.q(str2);
                    Context context = ziVar.f;
                    t81 t81Var = new t81(context, view2, 8388613);
                    t81Var.b.a(0, 0, 0, context.getString(q ? R.string.power_not_a_game : R.string.power_is_a_game));
                    t81Var.d = new s81() { // from class: a.ri
                        @Override // a.s81
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            zi ziVar2 = ziVar;
                            xk1.A(ziVar2, "this$0");
                            String str3 = str2;
                            xk1.A(str3, "$packageName");
                            boolean z8 = !q;
                            bk bkVar2 = ziVar2.q;
                            bkVar2.getClass();
                            ((SharedPreferences) bkVar2.d).edit().putBoolean(str3, z8).apply();
                            ziVar2.r.put(str3, Boolean.valueOf(z8));
                            ziVar2.s();
                            ziVar2.f();
                            return true;
                        }
                    };
                    t81Var.b();
                    xk1.C(t81Var);
                    return;
                }
                return;
            case 7:
                s91 s91Var = (s91) obj6;
                ProcessGroupView processGroupView = (ProcessGroupView) obj5;
                u91 u91Var = (u91) obj4;
                xk1.A(s91Var, "$holder");
                xk1.A(processGroupView, "this$0");
                xk1.A(u91Var, "this$1");
                int d2 = s91Var.d();
                if (d2 != -1) {
                    String str3 = ((q91) u91Var.f.get(d2)).b;
                    HashSet hashSet = processGroupView.j.length() == 0 ? processGroupView.f : processGroupView.g;
                    if (!hashSet.add(str3)) {
                        hashSet.remove(str3);
                    }
                    processGroupView.e.p(xk1.a0(processGroupView.i, processGroupView.j(), processGroupView.j));
                    return;
                }
                return;
            case 8:
                t91 t91Var = (t91) obj6;
                u91 u91Var2 = (u91) obj5;
                ProcessGroupView processGroupView2 = (ProcessGroupView) obj4;
                xk1.A(t91Var, "$holder");
                xk1.A(u91Var2, "this$0");
                xk1.A(processGroupView2, "this$1");
                int d3 = t91Var.d();
                if (d3 == -1 || (processInfo = ((q91) u91Var2.f.get(d3)).e) == null || (onProcessClick = processGroupView2.getOnProcessClick()) == null) {
                    return;
                }
                onProcessClick.i(processInfo);
                return;
            case 9:
                ActivityFiles activityFiles = (ActivityFiles) obj6;
                ff1 ff1Var = (ff1) obj5;
                wr0 wr0Var2 = (wr0) obj4;
                ex0[] ex0VarArr = ActivityFiles.C;
                xk1.A(activityFiles, "this$0");
                al v = activityFiles.v();
                if (v != null && (r = v.r()) != null) {
                    str = r;
                }
                String str4 = ff1Var.c;
                xk1.A(str4, "path");
                if (!new File(str4).exists()) {
                    f30 f30Var = f30.f142a;
                    String M = f30.M("path-basic-info", str4, 10000L);
                    if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                        fq fqVar = Scene.e;
                        String string = activityFiles.getString(R.string.fs_source_missing);
                        xk1.z(string, "getString(R.string.fs_source_missing)");
                        nv1.Y(string, 0);
                        activityFiles.E(null, false, null);
                        return;
                    }
                }
                if (wr0Var2 != null) {
                    wr0Var2.i(str);
                    return;
                }
                return;
            case 10:
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) obj6;
                FpsWatchSession fpsWatchSession = (FpsWatchSession) obj5;
                String str5 = (String) obj4;
                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                xk1.A(fpsWatchSession, "$item");
                xk1.A(str5, "$dateTime");
                xk1.z(view, "view");
                xk1.y1(activityFpsSession, view, R.menu.menu_fps_export, new af1(fpsWatchSession, activityFpsSession, str5));
                return;
            case 11:
                u80 u80Var2 = (u80) obj5;
                ActivityMiuiThermal activityMiuiThermal = (ActivityMiuiThermal) obj4;
                ex0[] ex0VarArr3 = ActivityMiuiThermal.j;
                xk1.A(u80Var2, "$dialog");
                xk1.A(activityMiuiThermal, "this$0");
                boolean z8 = ((SwitchOptionItemView) ((View) obj6).findViewById(R.id.save_thermal)).i;
                u80Var2.a();
                byte[] q2 = activityMiuiThermal.q();
                String f = wk1.f(activityMiuiThermal.getFilesDir().getPath(), File.separator, "thermal-temp.conf");
                String h = dl1.h("/data/vendor/thermal/config/", new File(activityMiuiThermal.g).getName());
                xk1.R1(new File(f), q2);
                if (mz.k("/data/vendor/thermal/config")) {
                    String str6 = "cp '" + f + "' '" + h + "'\nchown root:system '" + h + "'\nchmod 0771 '" + h + "'\nrestorecon -DFR " + h;
                    xk1.A(str6, "cmd");
                    f30 f30Var2 = f30.f142a;
                    String l = f30.l(2000L, str6);
                    new File(f).delete();
                    if (xk1.g(l, "error")) {
                        Toast.makeText(activityMiuiThermal, activityMiuiThermal.getString(R.string.miui_thermal_apply_fail), 1).show();
                    } else {
                        lx0 lx0Var = lx0.f363a;
                        if (xk1.g(am1.D2(lx0.d("/data/vendor/thermal/decrypt.txt")).toString(), activityMiuiThermal.p())) {
                            Toast.makeText(activityMiuiThermal, activityMiuiThermal.getString(R.string.miui_thermal_apply_ok), 1).show();
                        } else if (mz.p(h)) {
                            Toast.makeText(activityMiuiThermal, activityMiuiThermal.getString(R.string.miui_thermal_apply_waring), 1).show();
                        } else {
                            Toast.makeText(activityMiuiThermal, activityMiuiThermal.getString(R.string.miui_thermal_apply_fail), 1).show();
                        }
                    }
                } else {
                    Toast.makeText(activityMiuiThermal, activityMiuiThermal.getString(R.string.miui_thermal_dir_destroyed), 1).show();
                }
                if (z8) {
                    activityMiuiThermal.s();
                    return;
                }
                return;
            case 12:
                MagiskModuleUnofficial magiskModuleUnofficial = (MagiskModuleUnofficial) obj6;
                Context context2 = (Context) obj5;
                ActivityModuleUpload activityModuleUpload = (ActivityModuleUpload) obj4;
                ex0[] ex0VarArr4 = ActivityModuleUpload.q;
                xk1.A(magiskModuleUnofficial, "$module");
                xk1.A(context2, "$context");
                xk1.A(activityModuleUpload, "this$0");
                if (magiskModuleUnofficial.getId().length() == 0) {
                    Toast.makeText(context2, activityModuleUpload.getString(R.string.module_id_required), 0).show();
                    return;
                }
                String versionName = magiskModuleUnofficial.getVersionName();
                if (versionName == null || versionName.length() == 0) {
                    magiskModuleUnofficial.setVersionName("1.0.0");
                }
                String versionCode = magiskModuleUnofficial.getVersionCode();
                if (versionCode == null || versionCode.length() == 0) {
                    magiskModuleUnofficial.setVersionCode("1");
                }
                String name = magiskModuleUnofficial.getName();
                if (name == null || name.length() == 0) {
                    magiskModuleUnofficial.setName(magiskModuleUnofficial.getId());
                }
                if (magiskModuleUnofficial.getDownloadUrl().length() == 0) {
                    Toast.makeText(context2, activityModuleUpload.getString(R.string.module_download_url_required), 0).show();
                    return;
                }
                magiskModuleUnofficial.setUid(activityModuleUpload.o);
                if (activityModuleUpload.p == null) {
                    activityModuleUpload.p = new ta1(activityModuleUpload, null);
                }
                ta1 ta1Var = activityModuleUpload.p;
                if (ta1Var != null) {
                    ta1.c(ta1Var);
                }
                q30.K0(q30.b(za0.b), null, new sc(magiskModuleUnofficial, activityModuleUpload, null), 3);
                return;
            case 13:
                ActivityPerfBench activityPerfBench = (ActivityPerfBench) obj6;
                ArrayList arrayList4 = (ArrayList) obj5;
                ed1 ed1Var = (ed1) obj4;
                ex0[] ex0VarArr5 = ActivityPerfBench.z;
                xk1.A(activityPerfBench, "this$0");
                xk1.A(arrayList4, "$options");
                xk1.A(ed1Var, "$cpus");
                a90 a90Var = new a90(activityPerfBench.getThemeMode().f553a, arrayList4, true, new q4(activityPerfBench, ed1Var, 3), 999);
                a90Var.t0 = "选择CPU核心";
                a90Var.Z();
                a90Var.W(activityPerfBench.getSupportFragmentManager(), "cpu-bench-cores");
                return;
            case 14:
                ActivitySwap activitySwap = (ActivitySwap) obj6;
                String[] strArr = (String[]) obj5;
                ed1 ed1Var2 = (ed1) obj4;
                ex0[] ex0VarArr6 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                xk1.A(strArr, "$compAlgorithmOptions");
                xk1.A(ed1Var2, "$currentAlgorithm");
                d90 U = nv1.U(activitySwap.getContext(), strArr, sq.f2(strArr, ed1Var2.c), new ef1(strArr, 10, view));
                String string2 = U.f101a.getString(R.string.swap_zram_comp_options);
                xk1.z(string2, "context.getString(resId)");
                U.j = string2;
                U.e();
                U.c();
                return;
            case 15:
                u80 u80Var3 = (u80) obj6;
                ActivitySwap activitySwap2 = (ActivitySwap) obj4;
                ex0[] ex0VarArr7 = ActivitySwap.X;
                xk1.A(u80Var3, "$dialog");
                xk1.A(activitySwap2, "this$0");
                u80Var3.a();
                boolean z9 = ((SwitchOptionItemView) obj5).i;
                ta1 ta1Var2 = activitySwap2.N;
                if (ta1Var2 == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                String string3 = activitySwap2.getString(R.string.swap_on_close);
                xk1.z(string3, "getString(R.string.swap_on_close)");
                ta1Var2.b(string3);
                new Thread(new v4(activitySwap2, z9, 1)).start();
                return;
            case 16:
                u80 u80Var4 = (u80) obj6;
                e50 e50Var = (e50) obj5;
                int i12 = e50.g;
                xk1.A(u80Var4, "$dialog");
                xk1.A(e50Var, "this$0");
                u80Var4.a();
                String string4 = ((View) obj4).getContext().getString(R.string.scene_dex2at_compact);
                xk1.z(string4, "context.getString(R.string.scene_dex2at_compact)");
                e50Var.e(string4);
                return;
            case 17:
                u80 u80Var5 = (u80) obj6;
                e60 e60Var = (e60) obj5;
                xk1.A(u80Var5, "$dialog");
                xk1.A(e60Var, "this$0");
                u80Var5.a();
                boolean isChecked = ((CompoundButton) obj4).isChecked();
                Activity activity = e60Var.f127a;
                UserManager userManager = (UserManager) activity.getSystemService("user");
                UserHandle myUserHandle = Process.myUserHandle();
                if (userManager == null) {
                    Toast.makeText(activity, activity.getString(R.string.apps_userid_none), 0).show();
                    return;
                }
                long serialNumberForUser = userManager.getSerialNumberForUser(myUserHandle);
                StringBuilder sb = new StringBuilder();
                Iterator it3 = e60Var.b.iterator();
                while (it3.hasNext()) {
                    AppInfo appInfo = (AppInfo) it3.next();
                    String str7 = appInfo.getPackageName().toString();
                    dl1.u("echo '[clear ", appInfo.getAppName(), "]'\n", sb);
                    if (isChecked) {
                        sb.append("pm clear --user " + serialNumberForUser + " " + str7 + "\n");
                    } else {
                        dl1.u("pm clear ", str7, "\n", sb);
                    }
                }
                sb.append("echo '[operation completed]'\n");
                e60Var.l(sb);
                return;
            case 18:
                u80 u80Var6 = (u80) obj6;
                pb1 pb1Var = (pb1) obj5;
                ql qlVar2 = (ql) obj4;
                xk1.A(u80Var6, "$dialog");
                xk1.A(pb1Var, "$group");
                xk1.A(qlVar2, "this$0");
                u80Var6.a();
                SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) pb1Var.b();
                Integer num = (Integer) (switchOptionItemView != null ? switchOptionItemView.getTag() : null);
                if (num != null) {
                    ((n4) qlVar2.f).a(qlVar2.u(num), num.intValue());
                    return;
                } else {
                    ((n4) qlVar2.f).a(qlVar2.u(-1), -1);
                    return;
                }
            case 19:
                ff1 ff1Var2 = (ff1) obj5;
                a80 a80Var = (a80) obj4;
                xk1.A(ff1Var2, "$file");
                xk1.A(a80Var, "this$0");
                boolean isChecked2 = ((CompoundButton) obj6).isChecked();
                pm pmVar = a80Var.f17a;
                if (!isChecked2) {
                    ym1 ym1Var = zk0.f770a;
                    String str8 = ff1Var2.c;
                    xk1.A(str8, "path");
                    zk0.b().edit().remove(str8).apply();
                    fq fqVar2 = Scene.e;
                    dl1.o(pmVar, R.string.fs_fav_removed, "activity.getString(R.string.fs_fav_removed)", 0);
                    return;
                }
                ym1 ym1Var2 = zk0.f770a;
                String str9 = ff1Var2.b;
                String str10 = ff1Var2.c;
                xk1.A(str9, "name");
                xk1.A(str10, "path");
                zk0.b().edit().putString(str10, str9).apply();
                fq fqVar3 = Scene.e;
                dl1.o(pmVar, R.string.fs_fav_added, "activity.getString(R.string.fs_fav_added)", 0);
                return;
            case 20:
                ed1 ed1Var3 = (ed1) obj6;
                u80 u80Var7 = (u80) obj5;
                wr0 wr0Var3 = (wr0) obj4;
                if (ed1Var3.c != null) {
                    u80Var7.a();
                    Object obj9 = ed1Var3.c;
                    xk1.x(obj9);
                    wr0Var3.i(obj9);
                    return;
                }
                return;
            case 21:
                pp0 pp0Var = (pp0) obj6;
                u80 u80Var8 = (u80) obj4;
                ex0[] ex0VarArr8 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                xk1.A(u80Var8, "$dialog");
                fq fqVar4 = Scene.e;
                nv1.d(new dp0(pp0Var, null));
                pp0Var.U(new yc0((View) obj5, u80Var8, pp0Var, 29));
                return;
            case 22:
                gi0 gi0Var = (gi0) obj6;
                Context context3 = (Context) obj5;
                ed1 ed1Var4 = (ed1) obj4;
                uh0 uh0Var = gi0.z;
                xk1.A(gi0Var, "this$0");
                xk1.A(context3, "$context");
                xk1.A(ed1Var4, "$resetDuration");
                FrameLayout frameLayout = gi0Var.q;
                if (frameLayout != null) {
                    frameLayout.performHapticFeedback(1);
                }
                FrameLayout frameLayout2 = gi0Var.q;
                if (frameLayout2 != null) {
                    frameLayout2.setEnabled(false);
                }
                if (gi0Var.c > 0) {
                    gi0Var.d();
                    Toast.makeText(gi0Var.f187a, context3.getString(R.string.fps_record_stoped), 0).show();
                    return;
                }
                gi0Var.k = new ArrayList();
                fq fqVar5 = Scene.e;
                nv1.d(new yh0(true, null));
                ym1 ym1Var3 = jt0.c;
                double f2 = jt0.f();
                if (f2 >= 3.0d && f2 < 9.2d) {
                    q30.K0(q30.b(za0.b), null, new bi0(context3, view, gi0Var, null, ed1Var4), 3);
                    return;
                }
                fq fqVar6 = Scene.e;
                String string5 = context3.getString(R.string.fps_voltage_error);
                xk1.z(string5, "context.getString(R.string.fps_voltage_error)");
                nv1.Y(string5, 0);
                return;
            case 23:
                Context context4 = (Context) obj6;
                Runnable runnable = (Runnable) obj5;
                rs rsVar = (rs) obj4;
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                CompoundButton compoundButton5 = (CompoundButton) view;
                boolean isChecked3 = compoundButton5.isChecked();
                f30 f30Var3 = f30.f142a;
                if (xk1.g(f30.u(), "root")) {
                    q30.K0(q30.b(za0.b), null, new lj0(isChecked3, rsVar, view, null), 3);
                    runnable.run();
                    return;
                }
                compoundButton5.setChecked(false);
                fq fqVar7 = Scene.e;
                String string6 = context4.getString(R.string.error_root);
                xk1.z(string6, "context.getString(R.string.error_root)");
                nv1.Y(string6, 0);
                return;
            case 24:
                CompoundButton compoundButton6 = (CompoundButton) obj6;
                Runnable runnable2 = (Runnable) obj4;
                WindowManager windowManager = uj0.e;
                xk1.A((mz) obj5, "$perfBoost");
                xk1.A(runnable2, "$hapticFeedback");
                if (!compoundButton6.isChecked()) {
                    if (!mz.I()) {
                        if (mz.H()) {
                            xa1.X1();
                            if (mz.E()) {
                                f30 f30Var4 = f30.f142a;
                                f30.m("settings put system bench_mark_mode  0");
                            }
                            mz.o = false;
                        }
                        fq fqVar8 = Scene.e;
                        String string7 = compoundButton6.getContext().getString(R.string.device_unsupport);
                        xk1.z(string7, "context.getString(R.string.device_unsupport)");
                        nv1.Y(string7, 0);
                        compoundButton6.setChecked(!compoundButton6.isChecked());
                        return;
                    }
                    u01.X1();
                    u01.a2(50331648, 0);
                    u01.a2(33571072, 1);
                    if (mz.E()) {
                        f30 f30Var5 = f30.f142a;
                        f30.m("settings put system bench_mark_mode  0");
                    }
                    mz.o = false;
                    runnable2.run();
                    return;
                }
                Context context5 = compoundButton6.getContext();
                xk1.z(context5, "context");
                boolean g = xk1.g(new bk(context5).c(jt0.j), Boolean.TRUE);
                new rt();
                ArrayList d4 = rt.d();
                if (!mz.I()) {
                    if (mz.H()) {
                        xa1.X1();
                        Iterator it4 = d4.iterator();
                        int i13 = 0;
                        while (it4.hasNext()) {
                            int i14 = i13 + 1;
                            String[] strArr2 = (String[]) it4.next();
                            xk1.z(strArr2, "cluster");
                            Object d22 = sq.d2(strArr2);
                            xk1.z(d22, "cluster.first()");
                            int h2 = rt.h(Integer.parseInt((String) d22));
                            if (i13 == 0) {
                                i2 = 1082147072;
                            } else if (i13 == 1) {
                                i2 = 1082146816;
                            } else {
                                if (i13 == 2) {
                                    i = 1082147328;
                                    xa1.Z1(i, h2 / 1000);
                                }
                                if (g) {
                                    xa1.Y1(i13, h2);
                                } else {
                                    xa1.Y1(i13, 1000000);
                                }
                                i13 = i14;
                            }
                            i = i2;
                            xa1.Z1(i, h2 / 1000);
                            if (g) {
                            }
                            i13 = i14;
                        }
                        mz.o = true;
                        if (mz.E()) {
                            f30 f30Var6 = f30.f142a;
                            f30.m("settings put system bench_mark_mode  1");
                        }
                    }
                    fq fqVar82 = Scene.e;
                    String string72 = compoundButton6.getContext().getString(R.string.device_unsupport);
                    xk1.z(string72, "context.getString(R.string.device_unsupport)");
                    nv1.Y(string72, 0);
                    compoundButton6.setChecked(!compoundButton6.isChecked());
                    return;
                }
                u01.X1();
                try {
                    IBinder u0 = xk1.u0(u01.F);
                    if (u0 != null) {
                        for (int i15 = 0; i15 < 256; i15++) {
                            Parcel obtain = Parcel.obtain();
                            Parcel obtain2 = Parcel.obtain();
                            obtain.writeInterfaceToken(u01.E);
                            obtain.writeInt(i15);
                            u0.transact(5, obtain, obtain2, 0);
                            obtain2.readException();
                            obtain2.readInt();
                            obtain2.recycle();
                            obtain.recycle();
                        }
                    }
                } catch (Exception unused) {
                }
                File file = new File("/vendor/etc/thermal");
                Pattern compile = Pattern.compile("thermal_policy_[0-9]{2}.conf");
                xk1.z(compile, "compile(pattern)");
                if (file.canRead()) {
                    long j = 2147483647L;
                    int i16 = 0;
                    for (String str11 : file.list()) {
                        xk1.A(str11, "input");
                        if (compile.matcher(str11).matches()) {
                            int parseInt = Integer.parseInt(str11.substring(str11.lastIndexOf("_") + 1, str11.lastIndexOf(".")));
                            long length = new File("/vendor/etc/thermal/".concat(str11)).length();
                            if (length < j) {
                                i16 = parseInt;
                                j = length;
                            }
                        }
                    }
                    i3 = i16;
                } else {
                    i3 = 0;
                }
                if (i3 > 0) {
                    u01.a2(50331648, i3);
                }
                u01.a2(54542336, 1);
                u01.a2(54560000, 0);
                if (g) {
                    u01.a2(33571072, 0);
                    u01.a2(33931264, 0);
                } else {
                    u01.a2(33931264, 1);
                }
                Iterator it5 = d4.iterator();
                int i17 = 0;
                while (it5.hasNext()) {
                    int i18 = i17 + 1;
                    String[] strArr3 = (String[]) it5.next();
                    xk1.z(strArr3, "cluster");
                    Object d23 = sq.d2(strArr3);
                    xk1.z(d23, "cluster.first()");
                    int h3 = rt.h(Integer.parseInt((String) d23));
                    if (i17 == 0) {
                        i4 = 4210688;
                    } else if (i17 == 1) {
                        i4 = 4210944;
                    } else {
                        if (i17 == 2) {
                            i4 = 4211200;
                        }
                        if (g) {
                            u01.Z1(i17, h3);
                        } else {
                            u01.Z1(i17, 1000000);
                        }
                        i17 = i18;
                    }
                    u01.a2(i4, h3);
                    if (g) {
                    }
                    i17 = i18;
                }
                if (mz.E()) {
                    f30 f30Var7 = f30.f142a;
                    f30.m("settings put system bench_mark_mode  1");
                }
                mz.o = true;
                runnable2.run();
                return;
            default:
                xj0 xj0Var = (xj0) obj6;
                String str12 = (String) obj5;
                String str13 = (String) obj4;
                xk1.A(xj0Var, "this$0");
                xk1.A(str12, "$app");
                xk1.A(str13, "$permission");
                Context context6 = xj0Var.f715a;
                xk1.A(context6, "context");
                jw0 jw0Var = new jw0(xk1.s0(context6, R.raw.static_ops_map));
                context6.getPackageManager();
                String permissionToOp = AppOpsManager.permissionToOp(str13);
                String h4 = permissionToOp == null ? jw0Var.f295a.containsKey(str13) ? jw0Var.h(str13) : null : permissionToOp;
                if (h4 != null) {
                    Locale locale = Locale.getDefault();
                    xk1.z(locale, "getDefault()");
                    String lowerCase = "ALLOW".toLowerCase(locale);
                    xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String t2 = am1.t2(h4, "android:", "");
                    Locale locale2 = Locale.ENGLISH;
                    xk1.z(locale2, "ENGLISH");
                    String upperCase = t2.toUpperCase(locale2);
                    xk1.z(upperCase, "this as java.lang.String).toUpperCase(locale)");
                    try {
                        i5 = (int) ((UserManager) context6.getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
                    } catch (Exception unused2) {
                        i5 = 0;
                    }
                    String str14 = "pm grant --user " + i5 + " " + str12 + " " + str13 + "\nappops set --user " + i5 + " " + str12 + " " + upperCase + " " + lowerCase;
                    xk1.A(str14, "cmd");
                    f30 f30Var8 = f30.f142a;
                    f30.l(2000L, str14);
                }
                xj0Var.a();
                if (context6 instanceof AccessibilitySceneMode) {
                    ((AccessibilitySceneMode) context6).performGlobalAction(1);
                    return;
                }
                return;
        }
    }
}
