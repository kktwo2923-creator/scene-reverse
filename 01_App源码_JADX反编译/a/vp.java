package a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.Toast;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.Scene;
import com.omarea.krscript.model.PageMenuOption;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.ui.ScreenTest;
import com.omarea.ui.apps.Games;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;
import com.omarea.vtools.activities.ActivityAddin;
import com.omarea.vtools.activities.ActivityAddinOnline;
import com.omarea.vtools.activities.ActivityAppActivities;
import com.omarea.vtools.activities.ActivityAppComponents;
import com.omarea.vtools.activities.ActivityAppContents;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import com.omarea.vtools.activities.ActivityCommandList;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityFastShare;
import com.omarea.vtools.activities.ActivityFiles;
import com.omarea.vtools.activities.ActivityFpsSessions;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class vp implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vp(Object obj, int i, Object obj2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x053b, code lost:
    
        if (a.nv1.t("monitor_mini", false) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x056d, code lost:
    
        if (a.nv1.t("monitor_fps", false) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0583, code lost:
    
        if (a.nv1.t("monitor_general", false) != false) goto L137;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i = 6;
        char c = 1;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                wp wpVar = (wp) this.d;
                Runnable runnable = (Runnable) this.e;
                wpVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    wpVar.a();
                }
            case 1:
                ((xk1) this.d).P0((Typeface) this.e);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ProfileInstallerInitializer profileInstallerInitializer = (ProfileInstallerInitializer) this.d;
                Context context = (Context) this.e;
                profileInstallerInitializer.getClass();
                (Build.VERSION.SDK_INT >= 28 ? pa1.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new xm(context, c == true ? 1 : 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 3:
                v80 v80Var = (v80) this.d;
                String str = (String) this.e;
                xk1.A(v80Var, "this$0");
                xk1.A(str, "$message");
                v80Var.b.setText(str);
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ne0 ne0Var = (ne0) this.d;
                ni1 ni1Var = (ni1) this.e;
                xk1.A(ne0Var, "$eventType");
                xk1.A(ni1Var, "this$0");
                ne0 ne0Var2 = ne0.k;
                Context context2 = ni1Var.c;
                boolean[] zArr = ni1Var.d;
                if (ne0Var == ne0Var2) {
                    Boolean g = li0.z.g();
                    Boolean bool = Boolean.TRUE;
                    zArr[0] = xk1.g(g, bool);
                    zArr[1] = bk0.g.h();
                    zArr[2] = wi0.v.h();
                    zArr[3] = xk1.g(gi0.z.g(), bool);
                    zArr[4] = xk1.g(rh0.B.j(), bool);
                    zArr[5] = xk1.g(gk0.f.g(), bool);
                    zArr[6] = xk1.g(qh0.c.j(), bool);
                    new li0(context2);
                    li0.a(false);
                    new bk0(context2).a(false);
                    new wi0(context2).b();
                    new gi0(context2).b(false);
                    new rh0(context2);
                    rh0.a(false);
                    new gk0(context2);
                    gk0.b();
                    new qh0(context2);
                    qh0.a(false);
                    return;
                }
                if (ne0Var != ne0.j) {
                    if (ne0Var == ne0.o) {
                        fq fqVar = Scene.e;
                        if (nv1.t("monitor_mini", false)) {
                            new li0(context2).b();
                        }
                        if (nv1.t("monitor_fps", false)) {
                            new gi0(context2).c();
                        }
                        if (nv1.t("monitor_general", false)) {
                            new rh0(context2).b();
                        }
                        if (nv1.t("monitor_general2", false)) {
                            new qh0(context2).b();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!zArr[0]) {
                    fq fqVar2 = Scene.e;
                    break;
                }
                new li0(context2).b();
                zArr[0] = false;
                if (zArr[1]) {
                    new bk0(context2).b();
                    zArr[1] = false;
                }
                if (zArr[2]) {
                    new wi0(context2).c("", 0);
                    zArr[2] = false;
                }
                if (!zArr[3]) {
                    fq fqVar3 = Scene.e;
                    break;
                }
                new gi0(context2).c();
                zArr[3] = false;
                if (!zArr[4]) {
                    fq fqVar4 = Scene.e;
                    break;
                }
                new rh0(context2).b();
                zArr[4] = false;
                if (zArr[5]) {
                    new gk0(context2).c();
                    zArr[5] = false;
                }
                if (!zArr[6]) {
                    fq fqVar5 = Scene.e;
                    if (!nv1.t("monitor_general2", false)) {
                        return;
                    }
                }
                new qh0(context2).b();
                zArr[6] = false;
                return;
            case 5:
                hm1 hm1Var = (hm1) this.d;
                String str2 = (String) this.e;
                xk1.A(hm1Var, "this$0");
                xk1.A(str2, "$content");
                Activity activity = (Activity) hm1Var.c;
                Toast.makeText(activity, activity.getString(R.string.kr_page_sh_invalid) + "\n" + str2, 1).show();
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                w51 w51Var = (w51) this.d;
                String str3 = (String) this.e;
                xk1.A(w51Var, "this$0");
                xk1.A(str3, "$absolutePath");
                int i2 = w80.f674a;
                q30.K0(q30.b(za0.b), null, new cg0(w51Var, nv1.K(w51Var.f673a, null), str3, null), 3);
                return;
            case 7:
                jw0 jw0Var = (jw0) this.d;
                Context context3 = (Context) this.e;
                xk1.A(jw0Var, "$jsonObject");
                xk1.A(context3, "$context");
                String f = dl1.f("http://vtools.oss-cn-beijing.aliyuncs.com/app-release", jw0Var.d("versionCode"), ".apk");
                if (jw0Var.f295a.containsKey("downloadUrl")) {
                    f = jw0Var.h("downloadUrl");
                }
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(f));
                    context3.startActivity(intent);
                    return;
                } catch (Exception unused) {
                    Toast.makeText(context3, "启动下载失败！", 0).show();
                    return;
                }
            case 8:
                ScreenTest screenTest = (ScreenTest) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                int i3 = ScreenTest.A;
                xk1.A(screenTest, "this$0");
                screenTest.x.set(false);
                if (!screenTest.u) {
                    bitmap.recycle();
                    return;
                }
                int ceil = screenTest.getHeight() > 0 ? (int) Math.ceil(screenTest.getHeight() - screenTest.a(screenTest.getHeight())) : -1;
                if (bitmap.getWidth() != screenTest.getWidth() || bitmap.getHeight() != ceil) {
                    screenTest.w = bitmap;
                    return;
                }
                Bitmap bitmap2 = screenTest.v;
                screenTest.v = bitmap;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    screenTest.w = bitmap2;
                }
                screenTest.invalidate();
                return;
            case 9:
                Games.a((Games) this.d, (AppInfo) this.e);
                return;
            case 10:
                al alVar = (al) this.d;
                ff1 ff1Var = (ff1) this.e;
                xk1.A(alVar, "this$0");
                xk1.A(ff1Var, "$file");
                wr0 wr0Var = alVar.k;
                xk1.x(wr0Var);
                wr0Var.i(ff1Var);
                return;
            case 11:
                ActivityActionPage activityActionPage = (ActivityActionPage) this.d;
                String str4 = (String) this.e;
                ex0[] ex0VarArr = ActivityActionPage.o;
                xk1.A(activityActionPage, "this$0");
                xk1.A(str4, "$msg");
                activityActionPage.e.b(str4);
                return;
            case 12:
                PageMenuOption pageMenuOption = (PageMenuOption) this.d;
                ActivityActionPage activityActionPage2 = (ActivityActionPage) this.e;
                ex0[] ex0VarArr2 = ActivityActionPage.o;
                xk1.A(pageMenuOption, "$menuOption");
                xk1.A(activityActionPage2, "this$0");
                if (pageMenuOption.getAutoFinish()) {
                    activityActionPage2.finish();
                    return;
                } else if (pageMenuOption.getReloadPage()) {
                    activityActionPage2.recreate();
                    return;
                } else {
                    pageMenuOption.getUpdateBlocks();
                    return;
                }
            case 13:
                ActivityAddin activityAddin = (ActivityAddin) this.d;
                ActivityAddin activityAddin2 = (ActivityAddin) this.e;
                ex0[] ex0VarArr3 = ActivityAddin.f;
                xk1.A(activityAddin, "$context");
                xk1.A(activityAddin2, "$activity");
                k50 k50Var = new k50(activityAddin);
                Display defaultDisplay = activityAddin2.getWindowManager().getDefaultDisplay();
                xk1.z(defaultDisplay, "activity.windowManager.defaultDisplay");
                k50Var.d(defaultDisplay, activityAddin);
                return;
            case 14:
                ActivityAddinOnline activityAddinOnline = (ActivityAddinOnline) this.d;
                String str5 = (String) this.e;
                xk1.A(activityAddinOnline, "$context");
                xk1.A(str5, "$str");
                Toast.makeText(activityAddinOnline, str5, 1).show();
                return;
            case 15:
                final dd1 dd1Var = (dd1) this.d;
                final ActivityAppActivities activityAppActivities = (ActivityAppActivities) this.e;
                ex0[] ex0VarArr4 = ActivityAppActivities.f;
                xk1.A(dd1Var, "$lastInput");
                xk1.A(activityAppActivities, "this$0");
                final long currentTimeMillis = System.currentTimeMillis();
                dd1Var.c = currentTimeMillis;
                fq fqVar6 = Scene.e;
                final int i4 = 0;
                Scene.g.postDelayed(new Runnable() { // from class: a.r3
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i4;
                        long j = currentTimeMillis;
                        dd1 dd1Var2 = dd1Var;
                        p5 p5Var = activityAppActivities;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ActivityAppActivities activityAppActivities2 = (ActivityAppActivities) p5Var;
                                ex0[] ex0VarArr5 = ActivityAppActivities.f;
                                xk1.A(dd1Var2, "$lastInput");
                                xk1.A(activityAppActivities2, "this$0");
                                if (dd1Var2.c == j) {
                                    Editable text = activityAppActivities2.q().getText();
                                    xk1.z(text, "apps_search_box.text");
                                    activityAppActivities2.r(text);
                                    break;
                                }
                                break;
                            case 1:
                                ActivityAppComponents activityAppComponents = (ActivityAppComponents) p5Var;
                                ex0[] ex0VarArr6 = ActivityAppComponents.f;
                                xk1.A(dd1Var2, "$lastInput");
                                xk1.A(activityAppComponents, "this$0");
                                if (dd1Var2.c == j) {
                                    Editable text2 = activityAppComponents.q().getText();
                                    xk1.z(text2, "apps_search_box.text");
                                    String obj = text2.toString();
                                    ListAdapter adapter = activityAppComponents.p().getAdapter();
                                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterComponents");
                                    nj njVar = (nj) adapter;
                                    xk1.A(obj, "text");
                                    njVar.f = obj;
                                    njVar.h = njVar.a(obj, njVar.d);
                                    njVar.notifyDataSetChanged();
                                    break;
                                }
                                break;
                            default:
                                ActivityAppContents activityAppContents = (ActivityAppContents) p5Var;
                                ex0[] ex0VarArr7 = ActivityAppContents.q;
                                xk1.A(dd1Var2, "$lastInput");
                                xk1.A(activityAppContents, "this$0");
                                if (dd1Var2.c == j) {
                                    String obj2 = activityAppContents.q().getText().toString();
                                    xk1.A(obj2, "value");
                                    if (!xk1.g(activityAppContents.p, obj2)) {
                                        activityAppContents.p = obj2;
                                        activityAppContents.s(activityAppContents.o, activityAppContents.p());
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 500L);
                return;
            case 16:
                final dd1 dd1Var2 = (dd1) this.d;
                final ActivityAppComponents activityAppComponents = (ActivityAppComponents) this.e;
                ex0[] ex0VarArr5 = ActivityAppComponents.f;
                xk1.A(dd1Var2, "$lastInput");
                xk1.A(activityAppComponents, "this$0");
                final long currentTimeMillis2 = System.currentTimeMillis();
                dd1Var2.c = currentTimeMillis2;
                fq fqVar7 = Scene.e;
                final int i5 = 1;
                Scene.g.postDelayed(new Runnable() { // from class: a.r3
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i52 = i5;
                        long j = currentTimeMillis2;
                        dd1 dd1Var22 = dd1Var2;
                        p5 p5Var = activityAppComponents;
                        switch (i52) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ActivityAppActivities activityAppActivities2 = (ActivityAppActivities) p5Var;
                                ex0[] ex0VarArr52 = ActivityAppActivities.f;
                                xk1.A(dd1Var22, "$lastInput");
                                xk1.A(activityAppActivities2, "this$0");
                                if (dd1Var22.c == j) {
                                    Editable text = activityAppActivities2.q().getText();
                                    xk1.z(text, "apps_search_box.text");
                                    activityAppActivities2.r(text);
                                    break;
                                }
                                break;
                            case 1:
                                ActivityAppComponents activityAppComponents2 = (ActivityAppComponents) p5Var;
                                ex0[] ex0VarArr6 = ActivityAppComponents.f;
                                xk1.A(dd1Var22, "$lastInput");
                                xk1.A(activityAppComponents2, "this$0");
                                if (dd1Var22.c == j) {
                                    Editable text2 = activityAppComponents2.q().getText();
                                    xk1.z(text2, "apps_search_box.text");
                                    String obj = text2.toString();
                                    ListAdapter adapter = activityAppComponents2.p().getAdapter();
                                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterComponents");
                                    nj njVar = (nj) adapter;
                                    xk1.A(obj, "text");
                                    njVar.f = obj;
                                    njVar.h = njVar.a(obj, njVar.d);
                                    njVar.notifyDataSetChanged();
                                    break;
                                }
                                break;
                            default:
                                ActivityAppContents activityAppContents = (ActivityAppContents) p5Var;
                                ex0[] ex0VarArr7 = ActivityAppContents.q;
                                xk1.A(dd1Var22, "$lastInput");
                                xk1.A(activityAppContents, "this$0");
                                if (dd1Var22.c == j) {
                                    String obj2 = activityAppContents.q().getText().toString();
                                    xk1.A(obj2, "value");
                                    if (!xk1.g(activityAppContents.p, obj2)) {
                                        activityAppContents.p = obj2;
                                        activityAppContents.s(activityAppContents.o, activityAppContents.p());
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 500L);
                return;
            case 17:
                final dd1 dd1Var3 = (dd1) this.d;
                final ActivityAppContents activityAppContents = (ActivityAppContents) this.e;
                ex0[] ex0VarArr6 = ActivityAppContents.q;
                xk1.A(dd1Var3, "$lastInput");
                xk1.A(activityAppContents, "this$0");
                final long currentTimeMillis3 = System.currentTimeMillis();
                dd1Var3.c = currentTimeMillis3;
                fq fqVar8 = Scene.e;
                final int i6 = 2;
                Scene.g.postDelayed(new Runnable() { // from class: a.r3
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i52 = i6;
                        long j = currentTimeMillis3;
                        dd1 dd1Var22 = dd1Var3;
                        p5 p5Var = activityAppContents;
                        switch (i52) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ActivityAppActivities activityAppActivities2 = (ActivityAppActivities) p5Var;
                                ex0[] ex0VarArr52 = ActivityAppActivities.f;
                                xk1.A(dd1Var22, "$lastInput");
                                xk1.A(activityAppActivities2, "this$0");
                                if (dd1Var22.c == j) {
                                    Editable text = activityAppActivities2.q().getText();
                                    xk1.z(text, "apps_search_box.text");
                                    activityAppActivities2.r(text);
                                    break;
                                }
                                break;
                            case 1:
                                ActivityAppComponents activityAppComponents2 = (ActivityAppComponents) p5Var;
                                ex0[] ex0VarArr62 = ActivityAppComponents.f;
                                xk1.A(dd1Var22, "$lastInput");
                                xk1.A(activityAppComponents2, "this$0");
                                if (dd1Var22.c == j) {
                                    Editable text2 = activityAppComponents2.q().getText();
                                    xk1.z(text2, "apps_search_box.text");
                                    String obj = text2.toString();
                                    ListAdapter adapter = activityAppComponents2.p().getAdapter();
                                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterComponents");
                                    nj njVar = (nj) adapter;
                                    xk1.A(obj, "text");
                                    njVar.f = obj;
                                    njVar.h = njVar.a(obj, njVar.d);
                                    njVar.notifyDataSetChanged();
                                    break;
                                }
                                break;
                            default:
                                ActivityAppContents activityAppContents2 = (ActivityAppContents) p5Var;
                                ex0[] ex0VarArr7 = ActivityAppContents.q;
                                xk1.A(dd1Var22, "$lastInput");
                                xk1.A(activityAppContents2, "this$0");
                                if (dd1Var22.c == j) {
                                    String obj2 = activityAppContents2.q().getText().toString();
                                    xk1.A(obj2, "value");
                                    if (!xk1.g(activityAppContents2.p, obj2)) {
                                        activityAppContents2.p = obj2;
                                        activityAppContents2.s(activityAppContents2.o, activityAppContents2.p());
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 500L);
                return;
            case 18:
                ArrayList arrayList = (ArrayList) this.d;
                ActivityAppRetrieve activityAppRetrieve = (ActivityAppRetrieve) this.e;
                ex0[] ex0VarArr7 = ActivityAppRetrieve.k;
                xk1.A(arrayList, "$items");
                xk1.A(activityAppRetrieve, "this$0");
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AppInfo appInfo = (AppInfo) it.next();
                    sb.append("pm unhide " + appInfo.getPackageName() + "\n");
                    dl1.u("pm enable ", appInfo.getPackageName(), "\n", sb);
                    if (Build.VERSION.SDK_INT >= 28) {
                        sb.append(dl1.j("pm unsuspend ", appInfo.getPackageName(), "\nsu 1000 -c 'pm unsuspend ", appInfo.getPackageName(), "' 2>/dev/null\n"));
                    }
                }
                f30 f30Var = f30.f142a;
                if (!xk1.g(f30.u(), "basic")) {
                    ta1 ta1Var = activityAppRetrieve.g;
                    if (ta1Var == null) {
                        xk1.C1("progressBarDialog");
                        throw null;
                    }
                    String string = activityAppRetrieve.getString(R.string.please_wait);
                    xk1.z(string, "getString(R.string.please_wait)");
                    ta1Var.b(string);
                    new Thread(new yc0(sb, activityAppRetrieve, arrayList, 10)).start();
                    return;
                }
                int i7 = w80.f674a;
                String string2 = activityAppRetrieve.getString(R.string.apps_retrieve_adb_require);
                xk1.z(string2, "getString(R.string.apps_retrieve_adb_require)");
                nv1.G(activityAppRetrieve, string2, activityAppRetrieve.getString(R.string.apps_retrieve_adb_require_desc) + "\n\n" + ((Object) sb), null);
                return;
            case 19:
                View view = (View) this.d;
                p5 p5Var = (p5) this.e;
                int i8 = p5.c;
                xk1.A(view, "$mainView");
                xk1.A(p5Var, "this$0");
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i9 = 0; i9 < childCount; i9++) {
                        View childAt = viewGroup.getChildAt(i9);
                        xk1.z(childAt, "mainView.getChildAt(i)");
                        p5Var.m(childAt);
                    }
                }
                WeakHashMap weakHashMap = qt1.f501a;
                ct1.c(view);
                return;
            case 20:
                ActivityCommandList activityCommandList = (ActivityCommandList) this.d;
                h30 h30Var = (h30) this.e;
                ex0[] ex0VarArr8 = ActivityCommandList.f;
                xk1.A(activityCommandList, "this$0");
                xk1.A(h30Var, "$item");
                RunnableNode runnableNode = new RunnableNode("");
                runnableNode.setTitle("TEST-EXECUTOR");
                runnableNode.setDesc("COMMAND >> " + runnableNode.getTitle());
                mz mzVar = l90.A0;
                nt ntVar = new nt(i);
                nt ntVar2 = new nt(7);
                String str6 = "'" + h30Var.d + "'";
                mzVar.getClass();
                l90 h = mz.h(runnableNode, ntVar, ntVar2, str6, null, false);
                h.W(activityCommandList.getSupportFragmentManager(), "");
                h.V(false);
                return;
            case 21:
                ActivityCpuControl activityCpuControl = (ActivityCpuControl) this.d;
                String[] strArr = (String[]) this.e;
                activityCpuControl.G.getClass();
                rt.b(strArr);
                return;
            case 22:
                ActivityFastShare activityFastShare = (ActivityFastShare) this.d;
                y51 y51Var = (y51) this.e;
                activityFastShare.O = false;
                q30.K0(q30.b(za0.b), null, new s7(y51Var, null), 3);
                return;
            case 23:
                ActivityFastShare.s((ActivityFastShare) this.d, (vf0) this.e);
                return;
            case 24:
                ActivityFiles activityFiles = (ActivityFiles) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ex0[] ex0VarArr9 = ActivityFiles.C;
                xk1.A(activityFiles, "this$0");
                int i10 = w80.f674a;
                q30.K0(q30.b(za0.b), null, new t8(arrayList2, nv1.K(activityFiles, null), activityFiles, null), 3);
                return;
            case 25:
                ActivityFiles activityFiles2 = (ActivityFiles) this.d;
                y61 y61Var = (y61) this.e;
                ex0[] ex0VarArr10 = ActivityFiles.C;
                xk1.A(activityFiles2, "this$0");
                xk1.A(y61Var, "$saved");
                androidx.recyclerview.widget.a layoutManager = activityFiles2.z().getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.m1(((Number) y61Var.c).intValue(), ((Number) y61Var.d).intValue());
                    return;
                }
                return;
            case 26:
                ActivityFpsSessions activityFpsSessions = (ActivityFpsSessions) this.d;
                AppInfo appInfo2 = (AppInfo) this.e;
                ex0[] ex0VarArr11 = ActivityFpsSessions.t;
                xk1.A(activityFpsSessions, "this$0");
                xk1.A(appInfo2, "$item");
                ta1 ta1Var2 = new ta1(activityFpsSessions, null);
                ta1.c(ta1Var2);
                q30.K0(q30.b(za0.b), null, new da(appInfo2, activityFpsSessions, ta1Var2, null), 3);
                return;
            case 27:
                ActivityFreezeApps.shortcutsLostDialog$lambda$9((ActivityFreezeApps) this.d, (ArrayList) this.e);
                return;
            case 28:
                ActivityFreezeApps.showOptions$lambda$14$lambda$13((ActivityFreezeApps) this.d, (AppInfo) this.e);
                return;
            default:
                ((ActivityFreezeApps) this.d).addFreezeApps((List) this.e);
                return;
        }
    }
}
