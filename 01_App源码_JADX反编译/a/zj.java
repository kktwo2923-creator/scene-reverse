package a;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.omarea.Scene;
import com.omarea.common.ui.InputView;
import com.omarea.common.ui.SeekBar;
import com.omarea.krscript.model.PageMenuOption;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.ui.BatteryRealtimeStatus;
import com.omarea.ui.files.BreadcrumbView;
import com.omarea.ui.fps.CpuInstructionsView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;
import com.omarea.vtools.activities.ActivityAppDetails;
import com.omarea.vtools.activities.ActivityAutoClick;
import com.omarea.vtools.activities.ActivityFastShare;
import com.omarea.vtools.activities.ActivityFileSelector;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityModuleDetail;
import com.omarea.vtools.activities.ActivityModuleUpload;
import com.omarea.vtools.activities.ActivityModules;
import com.omarea.vtools.activities.ActivityOtherSettings;
import com.omarea.vtools.activities.ActivityPerfBench;
import com.omarea.vtools.activities.ActivityPerfOptions;
import com.omarea.vtools.activities.ActivityPowerBench;
import com.omarea.vtools.activities.ActivityProcess;
import com.omarea.vtools.activities.ActivitySwap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class zj implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zj(Object obj, int i, Object obj2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:177:0x0618, code lost:
    
        if (a.xk1.g(r4, r3) != false) goto L166;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Runnable runnable;
        wr0 wr0Var;
        ViewGroup viewGroup;
        wr0 wr0Var2;
        wr0 wr0Var3;
        View findViewById;
        int i = 3;
        int i2 = 1;
        int i3 = 0;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                dk dkVar = (dk) this.d;
                mj1 mj1Var = (mj1) this.e;
                xk1.A(dkVar, "this$0");
                xk1.A(mj1Var, "$item");
                wr0 wr0Var4 = dkVar.k;
                xk1.x(wr0Var4);
                if (((Boolean) wr0Var4.i(mj1Var)).booleanValue()) {
                    dkVar.d.remove(mj1Var);
                    dkVar.h.remove(mj1Var);
                    dkVar.notifyDataSetChanged();
                    return;
                }
                return;
            case 1:
                p50 p50Var = (p50) this.d;
                AbsListView absListView = (AbsListView) this.e;
                int i4 = p50.t0;
                xk1.A(p50Var, "this$0");
                xk1.z(absListView, "absListView");
                Adapter adapter = absListView.getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.common.ui.AdapterAppChooser");
                ArrayList a2 = ((ai) adapter).a();
                m50 m50Var = p50Var.q0;
                if (m50Var != null) {
                    m50Var.b(a2);
                }
                p50Var.T(false, false);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a90 a90Var = (a90) this.d;
                View view2 = (View) this.e;
                int i5 = a90.y0;
                xk1.A(a90Var, "this$0");
                xk1.z(view2, "absListView");
                a90Var.X(view2);
                return;
            case 3:
                d90 d90Var = (d90) this.d;
                View view3 = (View) this.e;
                xk1.A(d90Var, "this$0");
                xk1.z(view3, "absListView");
                ListAdapter f0 = xk1.f0(view3);
                xk1.y(f0, "null cannot be cast to non-null type com.omarea.common.ui.AdapterItemChooser2");
                ck ckVar = (ck) f0;
                ArrayList arrayList = ckVar.i;
                boolean[] a3 = ckVar.a();
                b90 b90Var = d90Var.l;
                if (b90Var != null) {
                    b90Var.a(arrayList, a3);
                }
                u80 u80Var = d90Var.i;
                if (u80Var != null) {
                    u80Var.a();
                    return;
                }
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                f90 f90Var = (f90) this.d;
                View view4 = (View) this.e;
                int i6 = f90.u0;
                xk1.A(f90Var, "this$0");
                xk1.z(view4, "absListView");
                ListAdapter f02 = xk1.f0(view4);
                xk1.y(f02, "null cannot be cast to non-null type com.omarea.common.ui.AdapterItemChooser2");
                ck ckVar2 = (ck) f02;
                ArrayList arrayList2 = ckVar2.i;
                boolean[] a4 = ckVar2.a();
                e90 e90Var = f90Var.r0;
                if (e90Var != null) {
                    e90Var.a(arrayList2, a4);
                }
                f90Var.T(false, false);
                return;
            case 5:
                l90 l90Var = (l90) this.d;
                ed1 ed1Var = (ed1) this.e;
                mz mzVar = l90.A0;
                xk1.A(l90Var, "this$0");
                xk1.A(ed1Var, "$forceStopRunnable");
                if (l90Var.t0 && (runnable = (Runnable) ed1Var.c) != null) {
                    runnable.run();
                }
                try {
                    l90Var.T(false, false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                jl jlVar = (jl) this.d;
                kl klVar = (kl) this.e;
                xk1.A(jlVar, "$holder");
                xk1.A(klVar, "this$0");
                int d = jlVar.d();
                if (d == -1 || (wr0Var = klVar.h) == null) {
                    return;
                }
                Object obj = klVar.g.get(d);
                xk1.z(obj, "list[pos]");
                wr0Var.i(obj);
                return;
            case 7:
                wr0 wr0Var5 = (wr0) this.d;
                zc1 zc1Var = (zc1) this.e;
                ex0[] ex0VarArr = BatteryRealtimeStatus.p;
                xk1.A(wr0Var5, "$setKeepOn");
                xk1.A(zc1Var, "$keepOn");
                wr0Var5.i(Boolean.valueOf(!zc1Var.c));
                view.setKeepScreenOn(zc1Var.c);
                return;
            case 8:
                wj wjVar = (wj) this.d;
                rj rjVar = (rj) this.e;
                int i7 = rj.x;
                xk1.A(wjVar, "this$0");
                xk1.A(rjVar, "this$1");
                int d2 = rjVar.d();
                if (d2 == -1) {
                    return;
                }
                boolean z = wjVar.l;
                if (z && d2 == 0) {
                    if (z) {
                        File file = wjVar.h;
                        xk1.x(file);
                        File parentFile = file.getParentFile();
                        xk1.x(parentFile);
                        wjVar.q(parentFile);
                        return;
                    }
                    return;
                }
                File p = wjVar.p(d2);
                xk1.y(p, "null cannot be cast to non-null type java.io.File");
                if (!p.isDirectory()) {
                    int i8 = w80.f674a;
                    Context context = rjVar.f642a.getContext();
                    xk1.z(context, "holder.itemView.context");
                    String string = rjVar.f642a.getContext().getString(wjVar.o ? R.string.folder_select : R.string.file_select);
                    xk1.z(string, "holder.itemView.context.…lse R.string.file_select)");
                    String absolutePath = p.getAbsolutePath();
                    xk1.z(absolutePath, "file.absolutePath");
                    nv1.j(context, string, absolutePath, new pj(p, rjVar, wjVar, i3), new nt(i));
                    return;
                }
                if (!p.exists()) {
                    Toast.makeText(rjVar.f642a.getContext(), rjVar.f642a.getContext().getString(R.string.file_not_found), 0).show();
                    return;
                }
                File[] listFiles = p.listFiles();
                if (listFiles != null && listFiles.length > 0) {
                    wjVar.q(p);
                    return;
                }
                View view5 = rjVar.f642a;
                String string2 = view5.getContext().getString(R.string.file_dir_empty);
                int[] iArr = yk1.B;
                ViewGroup viewGroup2 = null;
                while (true) {
                    if (view5 instanceof CoordinatorLayout) {
                        viewGroup = (ViewGroup) view5;
                    } else {
                        if (view5 instanceof FrameLayout) {
                            if (view5.getId() == 16908290) {
                                viewGroup = (ViewGroup) view5;
                            } else {
                                viewGroup2 = (ViewGroup) view5;
                            }
                        }
                        Object parent = view5.getParent();
                        view5 = parent instanceof View ? (View) parent : null;
                        if (view5 == null) {
                            viewGroup = viewGroup2;
                        }
                    }
                }
                if (viewGroup == null) {
                    throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
                }
                Context context2 = viewGroup.getContext();
                LayoutInflater from = LayoutInflater.from(context2);
                TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(yk1.B);
                int resourceId = obtainStyledAttributes.getResourceId(0, -1);
                int resourceId2 = obtainStyledAttributes.getResourceId(1, -1);
                obtainStyledAttributes.recycle();
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) from.inflate((resourceId == -1 || resourceId2 == -1) ? R.layout.design_layout_snackbar_include : R.layout.mtrl_layout_snackbar_include, viewGroup, false);
                yk1 yk1Var = new yk1(context2, viewGroup, snackbarContentLayout, snackbarContentLayout);
                ((SnackbarContentLayout) yk1Var.i.getChildAt(0)).getMessageView().setText(string2);
                yk1Var.k = -1;
                bl1 b = bl1.b();
                int i9 = yk1Var.k;
                if (i9 == -2) {
                    i9 = -2;
                } else if (Build.VERSION.SDK_INT >= 29) {
                    i9 = yk1Var.A.getRecommendedTimeoutMillis(i9, 3);
                }
                xr xrVar = yk1Var.t;
                synchronized (b.f52a) {
                    try {
                        if (b.c(xrVar)) {
                            al1 al1Var = b.c;
                            al1Var.b = i9;
                            b.b.removeCallbacksAndMessages(al1Var);
                            b.f(b.c);
                            return;
                        }
                        al1 al1Var2 = b.d;
                        if (al1Var2 == null || xrVar == null || al1Var2.f25a.get() != xrVar) {
                            b.d = new al1(i9, xrVar);
                        } else {
                            b.d.b = i9;
                        }
                        al1 al1Var3 = b.c;
                        if (al1Var3 == null || !b.a(al1Var3, 4)) {
                            b.c = null;
                            b.g();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 9:
                al alVar = (al) this.d;
                wk wkVar = (wk) this.e;
                int i10 = wk.y;
                xk1.A(alVar, "this$0");
                xk1.A(wkVar, "this$1");
                int d3 = wkVar.d();
                if (d3 == -1) {
                    return;
                }
                if (alVar.t && d3 == 0) {
                    alVar.t();
                    return;
                }
                ff1 s = alVar.s(d3);
                String str = s.f;
                if (str != null && str.length() != 0) {
                    s = nv1.s(str);
                }
                if (alVar.A) {
                    boolean z2 = !alVar.B.contains(s.c);
                    alVar.x(d3, z2);
                    wkVar.x.setChecked(z2);
                    return;
                }
                boolean z3 = s.e;
                View view6 = wkVar.f642a;
                if (!z3) {
                    Toast.makeText(view6.getContext(), view6.getContext().getString(R.string.file_not_found), 0).show();
                    return;
                }
                if (s.f154a) {
                    String str2 = alVar.s(d3).f;
                    if (str2 == null || str2.length() == 0 || (wr0Var2 = alVar.s) == null) {
                        alVar.u(s);
                        return;
                    } else {
                        wr0Var2.i(s);
                        return;
                    }
                }
                if (alVar.q) {
                    if (!am1.e2(s.b, ".sh", false)) {
                        String str3 = s.b;
                        String B2 = am1.B2(str3, '.', "");
                        if (B2.length() != 0) {
                            break;
                        }
                    }
                    as0 as0Var = alVar.l;
                    if (as0Var != null) {
                        xk1.z(view6, "holder.itemView");
                        as0Var.g(s, view6);
                        return;
                    }
                    wr0 wr0Var6 = alVar.j;
                    xk1.x(wr0Var6);
                    wr0Var6.i(s);
                    return;
                }
                return;
            case 10:
                BreadcrumbView breadcrumbView = (BreadcrumbView) this.d;
                String str4 = (String) this.e;
                int i11 = BreadcrumbView.e;
                xk1.A(breadcrumbView, "this$0");
                xk1.A(str4, "$path");
                wr0 wr0Var7 = breadcrumbView.c;
                if (wr0Var7 != null) {
                    wr0Var7.i(str4);
                    return;
                }
                return;
            case 11:
                si siVar = (si) this.d;
                zi ziVar = (zi) this.e;
                int i12 = si.y;
                xk1.A(siVar, "this$0");
                xk1.A(ziVar, "this$1");
                int d4 = siVar.d();
                if (d4 == -1) {
                    return;
                }
                Object obj2 = ziVar.o.get(d4);
                wi wiVar = obj2 instanceof wi ? (wi) obj2 : null;
                if (wiVar == null || wiVar.f || !wiVar.g) {
                    return;
                }
                if (wiVar.f677a) {
                    boolean z4 = !ziVar.m;
                    ziVar.m = z4;
                    fq fqVar = Scene.e;
                    nv1.O("pu_group_games_collapsed", z4);
                } else {
                    boolean z5 = !ziVar.n;
                    ziVar.n = z5;
                    fq fqVar2 = Scene.e;
                    nv1.O("pu_group_apps_collapsed", z5);
                }
                ziVar.s();
                ziVar.f();
                return;
            case 12:
                ok okVar = (ok) this.d;
                qk qkVar = (qk) this.e;
                int i13 = ok.B;
                xk1.A(okVar, "this$0");
                xk1.A(qkVar, "this$1");
                int d5 = okVar.d();
                if (d5 == -1 || (wr0Var3 = qkVar.k) == null) {
                    return;
                }
                ArrayList arrayList3 = qkVar.p;
                if (arrayList3 == null) {
                    xk1.C1("list");
                    throw null;
                }
                Object obj3 = arrayList3.get(d5);
                xk1.z(obj3, "list[position]");
                wr0Var3.i(obj3);
                return;
            case 13:
                ActivityActionPage activityActionPage = (ActivityActionPage) this.d;
                PageMenuOption pageMenuOption = (PageMenuOption) this.e;
                ex0[] ex0VarArr2 = ActivityActionPage.o;
                xk1.A(activityActionPage, "this$0");
                xk1.A(pageMenuOption, "$menuOption");
                activityActionPage.s(pageMenuOption);
                return;
            case 14:
                ActivityAppDetails activityAppDetails = (ActivityAppDetails) this.d;
                TextView textView = (TextView) this.e;
                ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                xk1.A(activityAppDetails, "this$0");
                xk1.A(textView, "$this_run");
                ze0 ze0Var = activityAppDetails.V;
                ze0Var.getClass();
                Integer[] d6 = ze0.d();
                ArrayList arrayList4 = new ArrayList();
                for (int i14 = 0; i14 < 14; i14++) {
                    Integer num = d6[i14];
                    if (num.intValue() <= activityAppDetails.T.d()) {
                        arrayList4.add(num);
                    }
                }
                ArrayList c = ze0Var.c(activityAppDetails.N);
                boolean z6 = activityAppDetails.getThemeMode().f553a;
                ArrayList arrayList5 = new ArrayList(sq.Y1(arrayList4, 10));
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    mj1 mj1Var2 = new mj1(String.valueOf(intValue), String.valueOf(intValue));
                    mj1Var2.d = c.contains(Integer.valueOf(intValue));
                    arrayList5.add(mj1Var2);
                }
                a90 a90Var2 = new a90(z6, arrayList5, true, new q4(activityAppDetails, textView, i3), 7);
                a90Var2.w0 = 8;
                View view7 = a90Var2.H;
                if (view7 != null && (findViewById = view7.findViewById(R.id.search_bar)) != null) {
                    Integer num2 = a90Var2.w0;
                    findViewById.setVisibility(num2 != null ? num2.intValue() : findViewById.getVisibility());
                }
                a90Var2.t0 = "匹配帧率档位";
                a90Var2.Z();
                a90Var2.u0 = "指定FAS允许使用目标帧率档位。如果你不知道这代表什么，请保持默认不要修改！";
                a90Var2.Y();
                a90Var2.W(activityAppDetails.getSupportFragmentManager(), "FAS-TARGET-FPS-LEVELS");
                return;
            case 15:
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                String str5 = (String) this.e;
                ex0[] ex0VarArr4 = ActivityAutoClick.m;
                xk1.A(sharedPreferences, "$spf");
                xk1.A(str5, "$prop");
                SharedPreferences.Editor edit = sharedPreferences.edit();
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                edit.putBoolean(str5, ((CompoundButton) view).isChecked()).apply();
                ArrayList arrayList6 = ge0.f180a;
                ge0.a(ne0.q, null);
                return;
            case 16:
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) this.d;
                lr0 lr0Var = (lr0) this.e;
                ex0[] ex0VarArr5 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                xk1.A(lr0Var, "$applyCpuInstructionsTitle");
                CpuInstructionsView v = activityFpsSession.v();
                y00 y00Var = v.h;
                y00 y00Var2 = y00.c;
                if (y00Var == y00Var2) {
                    y00Var2 = y00.d;
                }
                v.setDisplayMode(y00Var2);
                lr0Var.b();
                return;
            case 17:
                ActivityFpsSession activityFpsSession2 = (ActivityFpsSession) this.d;
                String str6 = (String) this.e;
                ex0[] ex0VarArr6 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession2, "this$0");
                Object systemService = activityFpsSession2.getContext().getSystemService("clipboard");
                xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setText(str6);
                fq fqVar3 = Scene.e;
                nv1.Y("OK", 0);
                return;
            case 18:
                MagiskModuleUnofficial magiskModuleUnofficial = (MagiskModuleUnofficial) this.d;
                Context context3 = (Context) this.e;
                ex0[] ex0VarArr7 = ActivityModuleDetail.t;
                xk1.A(magiskModuleUnofficial, "$module");
                xk1.A(context3, "$context");
                if (!am1.z2(magiskModuleUnofficial.getDownloadUrl(), "http")) {
                    Toast.makeText(context3, "Scene无法识别下载地址", 0).show();
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(magiskModuleUnofficial.getDownloadUrl()));
                context3.startActivity(intent);
                return;
            case 19:
                ActivityModuleUpload activityModuleUpload = (ActivityModuleUpload) this.d;
                MagiskModuleUnofficial magiskModuleUnofficial2 = (MagiskModuleUnofficial) this.e;
                ex0[] ex0VarArr8 = ActivityModuleUpload.q;
                xk1.A(activityModuleUpload, "this$0");
                xk1.A(magiskModuleUnofficial2, "$module");
                int i15 = w80.f674a;
                String string3 = activityModuleUpload.getString(R.string.module_delete);
                xk1.z(string3, "getString(R.string.module_delete)");
                String string4 = activityModuleUpload.getString(R.string.module_delete_desc);
                xk1.z(string4, "getString(R.string.module_delete_desc)");
                nv1.a0(activityModuleUpload, string3, string4, new zb(magiskModuleUnofficial2, 2, activityModuleUpload), null, 16);
                return;
            case 20:
                Context context4 = (Context) this.d;
                ActivityModules activityModules = (ActivityModules) this.e;
                ex0[] ex0VarArr9 = ActivityModules.o;
                xk1.A(context4, "$context");
                xk1.A(activityModules, "this$0");
                activityModules.startActivityForResult(new Intent(context4, (Class<?>) ActivityModuleUpload.class), 0);
                return;
            case 21:
                Switch r0 = (Switch) this.d;
                ActivityOtherSettings activityOtherSettings = (ActivityOtherSettings) this.e;
                ex0[] ex0VarArr10 = ActivityOtherSettings.t;
                xk1.A(r0, "$this_run");
                xk1.A(activityOtherSettings, "this$0");
                if (r0.isChecked()) {
                    ActivityFileSelector.m.getClass();
                    Intent intent2 = new Intent(activityOtherSettings, (Class<?>) ActivityFileSelector.class);
                    intent2.putExtra("extension", am1.t2("xml", ".", ""));
                    intent2.putExtra("mode", 0);
                    activityOtherSettings.startActivityForResult(intent2, 9999);
                    r0.setChecked(false);
                    return;
                }
                ym1 ym1Var = fe1.d;
                fe1 z7 = mz.z();
                z7.getClass();
                File file2 = new File((String) z7.f152a.a());
                if (file2.exists()) {
                    file2.delete();
                }
                Activity activity = Scene.i;
                if (activity != null) {
                    activity.finishAffinity();
                }
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            case 22:
                ActivityPerfBench activityPerfBench = (ActivityPerfBench) this.d;
                ed1 ed1Var2 = (ed1) this.e;
                ex0[] ex0VarArr11 = ActivityPerfBench.z;
                xk1.A(activityPerfBench, "this$0");
                xk1.A(ed1Var2, "$cpus");
                ex0[] ex0VarArr12 = ActivityPerfBench.z;
                long progress = 1000 * ((SeekBar) activityPerfBench.f.a(ex0VarArr12[4])).getProgress();
                rd rdVar = new rd(activityPerfBench, progress, ed1Var2);
                xw0 xw0Var = new xw0();
                rdVar.i(xw0Var);
                String jw0Var = xw0Var.toString();
                xk1.z(jw0Var, "fun onViewCreated() {\n  …progress)\n        }\n    }");
                sl1 sl1Var = activityPerfBench.x;
                if (sl1Var != null) {
                    q30.k(sl1Var);
                }
                if (view != null) {
                    view.setVisibility(8);
                }
                ((Button) activityPerfBench.k.a(ex0VarArr12[9])).setVisibility(0);
                activityPerfBench.x = q30.K0(q30.b(za0.b), null, new qd(jw0Var, progress, activityPerfBench, null), 3);
                return;
            case 23:
                ActivityPowerBench activityPowerBench = (ActivityPowerBench) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ex0[] ex0VarArr13 = ActivityPowerBench.U;
                xk1.A(activityPowerBench, "this$0");
                xk1.A(arrayList7, "$options");
                new a90(activityPowerBench.getThemeMode().f553a, arrayList7, true, new ae(activityPowerBench, i2), 4).W(activityPowerBench.getSupportFragmentManager(), "cpu-bench-cores");
                return;
            case 24:
                ActivityProcess activityProcess = (ActivityProcess) this.d;
                Context context5 = (Context) this.e;
                ex0[] ex0VarArr14 = ActivityProcess.x;
                xk1.A(activityProcess, "this$0");
                xk1.A(context5, "$context");
                if (!activityProcess.u().isChecked()) {
                    new bk0(context5).a(true);
                    return;
                } else {
                    new bk0(context5).c.getClass();
                    new bk0(context5).b();
                    return;
                }
            case 25:
                ActivitySwap activitySwap = (ActivitySwap) this.d;
                ActivitySwap activitySwap2 = (ActivitySwap) this.e;
                ex0[] ex0VarArr15 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                xk1.A(activitySwap2, "$context");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                boolean isChecked = ((CompoundButton) view).isChecked();
                SharedPreferences sharedPreferences2 = activitySwap.O;
                if (sharedPreferences2 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                sharedPreferences2.edit().putBoolean("auto_lmk", isChecked).apply();
                if (!isChecked) {
                    Toast.makeText(activitySwap2, activitySwap.getString(R.string.swap_lmk_restart), 0).show();
                    return;
                }
                Object systemService2 = activitySwap2.getSystemService("activity");
                xk1.y(systemService2, "null cannot be cast to non-null type android.app.ActivityManager");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) systemService2).getMemoryInfo(memoryInfo);
                up1 up1Var = new up1(1);
                up1Var.a(memoryInfo.totalMem);
                TextView textView2 = (TextView) activitySwap.F.a(ActivitySwap.X[30]);
                lx0 lx0Var = lx0.f363a;
                textView2.setText(lx0.d(up1Var.b));
                return;
            case 26:
                u80 u80Var2 = (u80) this.d;
                ActivitySwap activitySwap3 = (ActivitySwap) this.e;
                ex0[] ex0VarArr16 = ActivitySwap.X;
                xk1.A(u80Var2, "$dialog");
                xk1.A(activitySwap3, "this$0");
                u80Var2.a();
                try {
                    Intent intent3 = new Intent();
                    intent3.setAction("android.intent.action.VIEW");
                    intent3.setData(Uri.parse(activitySwap3.getString(R.string.config_swap_module_url)));
                    activitySwap3.getContext().startActivity(intent3);
                    activitySwap3.finish();
                } catch (Exception unused2) {
                    Toast.makeText(activitySwap3.getContext(), activitySwap3.getString(R.string.download_failed), 0).show();
                }
                activitySwap3.finish();
                return;
            case 27:
                InputView inputView = (InputView) this.d;
                u80 u80Var3 = (u80) this.e;
                xk1.A(u80Var3, "$dialog");
                String obj4 = am1.D2(inputView.getText().toString()).toString();
                fq fqVar4 = Scene.e;
                nv1.P("custom_fps_render", obj4);
                u80Var3.a();
                return;
            case 28:
                View view8 = (View) this.d;
                pn pnVar = (pn) this.e;
                xk1.A(pnVar, "this$0");
                fc0 fc0Var = ActivityPerfOptions.f;
                Context context6 = view8.getContext();
                xk1.z(context6, "context");
                String str7 = (String) pnVar.d;
                String string5 = view8.getContext().getString(R.string.schedule_limiter);
                xk1.z(string5, "context.getString(R.string.schedule_limiter)");
                fc0Var.getClass();
                fc0.r(context6, R.raw.perf_limiter, str7, string5);
                return;
            default:
                View view9 = (View) this.d;
                oa0 oa0Var = (oa0) this.e;
                xk1.A(oa0Var, "this$0");
                Context context7 = view9.getContext();
                Intent intent4 = new Intent(view9.getContext(), (Class<?>) ActivityFastShare.class);
                intent4.putExtra("packageName", oa0Var.e.getPackageName());
                context7.startActivity(intent4);
                return;
        }
    }
}
