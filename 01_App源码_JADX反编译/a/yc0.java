package a;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Process;
import android.os.UserManager;
import android.text.Editable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.Scene;
import com.omarea.common.ui.OverScrollListView;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.krscript.model.NodeInfoBase;
import com.omarea.krscript.model.PageMenuOption;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ActivatedStateModel;
import com.omarea.model.ActivationCodeResponse;
import com.omarea.model.AppInfo;
import com.omarea.model.FpsWatchSession;
import com.omarea.sysmbol.PerfOptionsRender;
import com.omarea.ui.BlurView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;
import com.omarea.vtools.activities.ActivityAppConfig2;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import com.omarea.vtools.activities.ActivityAppXposedDetails;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityAutoClick;
import com.omarea.vtools.activities.ActivityCustomCommand;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityStartSplash;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class yc0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yc0(Object obj, Object obj2, Object obj3, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    private final void a() {
        n1 n1Var = (n1) this.d;
        xk1 xk1Var = (xk1) this.e;
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f;
        n1Var.getClass();
        try {
            fl0 D = q30.D(n1Var.b);
            if (D == null) {
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            }
            el0 el0Var = (el0) D.f581a;
            synchronized (el0Var.d) {
                el0Var.f = threadPoolExecutor;
            }
            D.f581a.a(new zc0(xk1Var, threadPoolExecutor));
        } catch (Throwable th) {
            xk1Var.N0(th);
            threadPoolExecutor.shutdown();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShortcutManager shortcutManager;
        Object obj;
        String appName;
        int i;
        String str;
        String obj2;
        String obj3;
        String obj4;
        String obj5;
        String obj6;
        int i2 = this.c;
        int i3 = 2;
        int i4 = 0;
        Object obj7 = this.f;
        Object obj8 = this.e;
        Object obj9 = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a();
                return;
            case 1:
                c2 c2Var = (c2) obj9;
                Intent intent = (Intent) obj8;
                ClickableNode clickableNode = (ClickableNode) obj7;
                xk1.A(c2Var, "this$0");
                xk1.A(clickableNode, "$clickableNode");
                Context M = c2Var.M();
                Drawable J = nv1.J(c2Var.M(), clickableNode, true);
                xk1.x(J);
                xk1.A(intent, "intent");
                if (intent.hasExtra("page")) {
                    Serializable serializableExtra = intent.getSerializableExtra("page");
                    xk1.y(serializableExtra, "null cannot be cast to non-null type com.omarea.krscript.model.PageNode");
                    String valueOf = String.valueOf(System.currentTimeMillis());
                    new w51(M, 0).i((PageNode) serializableExtra, valueOf);
                    intent.putExtra("shortcutId", valueOf);
                    intent.removeExtra("page");
                }
                try {
                    Object systemService = M.getSystemService("shortcut");
                    xk1.y(systemService, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
                    shortcutManager = (ShortcutManager) systemService;
                } catch (Exception e) {
                    Log.e("ActionShortcutManager", e.getMessage());
                }
                if (shortcutManager.isRequestPinShortcutSupported()) {
                    String str2 = "addin_" + clickableNode.getIndex();
                    Intent intent2 = new Intent("android.intent.action.MAIN");
                    Context applicationContext = M.getApplicationContext();
                    ComponentName component = intent.getComponent();
                    xk1.x(component);
                    intent2.setClassName(applicationContext, component.getClassName());
                    intent2.putExtras(intent);
                    intent2.setFlags(1082130432);
                    ShortcutInfo.Builder intent3 = new ShortcutInfo.Builder(M, str2).setIcon(Icon.createWithBitmap(((BitmapDrawable) J).getBitmap())).setShortLabel(clickableNode.getTitle()).setIntent(intent2);
                    ComponentName component2 = intent.getComponent();
                    xk1.x(component2);
                    ShortcutInfo build = intent3.setActivity(component2).build();
                    xk1.z(build, "Builder(context, id)\n   …                 .build()");
                    PendingIntent broadcast = PendingIntent.getBroadcast(M, 0, new Intent(), 201326592);
                    if (shortcutManager.isRequestPinShortcutSupported()) {
                        List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
                        xk1.z(pinnedShortcuts, "shortcutManager.pinnedShortcuts");
                        Iterator<ShortcutInfo> it = pinnedShortcuts.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                shortcutManager.requestPinShortcut(build, broadcast.getIntentSender());
                            } else if (xk1.g(it.next().getId(), str2)) {
                                shortcutManager.updateShortcuts(new z2(build, 0));
                            }
                        }
                    }
                    Toast.makeText(c2Var.f(), R.string.kr_shortcut_create_fail, 0).show();
                    return;
                }
                Toast.makeText(c2Var.f(), c2Var.m(R.string.kr_shortcut_create_success), 0).show();
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                cz0 cz0Var = (cz0) obj9;
                NodeInfoBase nodeInfoBase = (NodeInfoBase) obj8;
                pn pnVar = (pn) obj7;
                xk1.A(cz0Var, "$node");
                xk1.A(nodeInfoBase, "$item");
                xk1.A(pnVar, "this$0");
                cz0Var.d();
                if (nodeInfoBase instanceof RunnableNode) {
                    RunnableNode runnableNode = (RunnableNode) nodeInfoBase;
                    if (runnableNode.getUpdateBlocks() != null) {
                        dz0 dz0Var = (dz0) pnVar.d;
                        String[] updateBlocks = runnableNode.getUpdateBlocks();
                        xk1.x(updateBlocks);
                        dz0Var.g(updateBlocks);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                Context context = (Context) obj8;
                jw0 jw0Var = (jw0) obj7;
                xk1.A((ga1) obj9, "this$0");
                xk1.A(context, "$context");
                try {
                    ga1.w(context, jw0Var);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                vl0 vl0Var = (vl0) obj9;
                TextView textView = (TextView) obj8;
                xx0 xx0Var = (xx0) obj7;
                int i5 = PerfOptionsRender.d;
                xk1.A(vl0Var, "$handler");
                xk1.A(xx0Var, "$allApp$delegate");
                Iterable<String> iterable = (Iterable) vl0Var.getValue();
                ArrayList arrayList = new ArrayList(sq.Y1(iterable, 10));
                for (String str3 : iterable) {
                    Iterator it2 = ((ArrayList) ((ym1) xx0Var).a()).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (xk1.g(((AppInfo) obj).getPackageName(), str3)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    AppInfo appInfo = (AppInfo) obj;
                    if (appInfo != null && (appName = appInfo.getAppName()) != null) {
                        str3 = appName;
                    }
                    arrayList.add(str3);
                }
                textView.post(new ve0(textView, ww.B2(arrayList, "，", null, null, null, 62), 1));
                return;
            case 5:
                al alVar = (al) obj9;
                ff1 ff1Var = (ff1) obj8;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj7;
                xk1.A(alVar, "this$0");
                xk1.A(ff1Var, "$dir");
                xk1.A(linearLayoutManager, "$lm");
                y61 y61Var = (y61) alVar.x.get(ff1Var.c);
                if (y61Var != null) {
                    linearLayoutManager.m1(((Number) y61Var.c).intValue(), ((Number) y61Var.d).intValue());
                    return;
                } else {
                    linearLayoutManager.m1(0, 0);
                    return;
                }
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
            default:
                u80 u80Var = (u80) obj8;
                pp0 pp0Var = (pp0) obj7;
                ex0[] ex0VarArr = pp0.x0;
                xk1.A(u80Var, "$dialog");
                xk1.A(pp0Var, "this$0");
                fq fqVar = Scene.e;
                nv1.P("scene_profile_source", "SOURCE_SCENE_CUSTOM");
                Context context2 = ((View) obj9).getContext();
                xk1.z(context2, "this.context");
                new p00(context2).l();
                try {
                    pp0Var.e0();
                } catch (Throwable th) {
                    xk1.R(th);
                }
                u80Var.a();
                return;
            case 7:
                View view = (View) obj9;
                gq1 gq1Var = (gq1) obj8;
                kv kvVar = (kv) obj7;
                WeakHashMap weakHashMap = lv.f360a;
                xk1.A(view, "$view");
                xk1.A(gq1Var, "$this_handleTooltipTouchEvent");
                WeakHashMap weakHashMap2 = lv.f360a;
                if (weakHashMap2.containsKey(view)) {
                    WeakHashMap weakHashMap3 = lv.c;
                    if (weakHashMap3.get(view) == null) {
                        weakHashMap3.put(view, "longpress");
                        ViewParent parent = view.getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        y61 y61Var2 = (y61) weakHashMap2.get(view);
                        if (y61Var2 != null) {
                            float E = xk1.E(((Number) y61Var2.c).floatValue(), 0.0f, view.getWidth());
                            gq1Var.setTooltipPosition(Float.valueOf(E));
                            lv.c(gq1Var, (Float) y61Var2.d);
                            if (kvVar != null) {
                                kvVar.c(gq1Var, Float.valueOf(E));
                            }
                        }
                        view.performHapticFeedback(0);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ActivityActionPage activityActionPage = (ActivityActionPage) obj9;
                PageMenuOption pageMenuOption = (PageMenuOption) obj8;
                String str4 = (String) obj7;
                xk1.A(activityActionPage, "this$0");
                xk1.A(pageMenuOption, "$menuOption");
                HashMap hashMap = new HashMap();
                hashMap.put("state", pageMenuOption.getKey());
                hashMap.put("menu_id", pageMenuOption.getKey());
                hashMap.put("file", str4);
                hashMap.put("folder", str4);
                ex0[] ex0VarArr2 = ActivityActionPage.o;
                activityActionPage.r(pageMenuOption, hashMap);
                return;
            case 9:
                ListView listView = (ListView) obj9;
                ActivityAppConfig2 activityAppConfig2 = (ActivityAppConfig2) obj8;
                ArrayList arrayList2 = (ArrayList) obj7;
                ex0[] ex0VarArr3 = ActivityAppConfig2.s;
                xk1.A(listView, "$lv");
                xk1.A(activityAppConfig2, "this$0");
                xk1.x(arrayList2);
                String string = activityAppConfig2.t().getString("*", a41.l);
                xk1.x(string);
                listView.setAdapter((ListAdapter) new cl(activityAppConfig2, arrayList2, string));
                ta1 ta1Var = activityAppConfig2.i;
                if (ta1Var != null) {
                    ta1Var.a();
                    return;
                } else {
                    xk1.C1("processBarDialog");
                    throw null;
                }
            case 10:
                StringBuilder sb = (StringBuilder) obj9;
                ActivityAppRetrieve activityAppRetrieve = (ActivityAppRetrieve) obj8;
                ArrayList arrayList3 = (ArrayList) obj7;
                ex0[] ex0VarArr4 = ActivityAppRetrieve.k;
                xk1.A(sb, "$cmds");
                xk1.A(activityAppRetrieve, "this$0");
                xk1.A(arrayList3, "$items");
                String sb2 = sb.toString();
                xk1.z(sb2, "cmds.toString()");
                f30 f30Var = f30.f142a;
                f30.m(sb2);
                try {
                    i = (int) ((UserManager) activityAppRetrieve.getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
                } catch (Exception unused2) {
                    i = 0;
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    String str5 = "pm install-existing --user " + i + " " + ((AppInfo) it3.next()).getPackageName();
                    Log.d("Scene", str5);
                    xk1.A(str5, "shell");
                    f30 f30Var2 = f30.f142a;
                    f30.m(str5);
                }
                ArrayList arrayList4 = new ArrayList();
                PackageManager packageManager = activityAppRetrieve.getPackageManager();
                for (PackageInfo packageInfo : packageManager.getInstalledPackages(8192)) {
                    try {
                        try {
                            packageManager.getApplicationInfo(packageInfo.packageName, 0);
                        } catch (Exception unused3) {
                            arrayList4.add(packageManager.getApplicationInfo(packageInfo.packageName, 8192));
                        }
                    } catch (Exception unused4) {
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    ApplicationInfo applicationInfo = (ApplicationInfo) it4.next();
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj10 : arrayList3) {
                        if (xk1.g(((AppInfo) obj10).getPackageName(), applicationInfo.packageName)) {
                            arrayList6.add(obj10);
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        xk1.z(applicationInfo, "app");
                        arrayList5.add(activityAppRetrieve.q(applicationInfo));
                    }
                }
                activityAppRetrieve.i.post(new w1(activityAppRetrieve, arrayList5, arrayList4, arrayList3, 3));
                return;
            case 11:
                OverScrollListView overScrollListView = (OverScrollListView) obj9;
                ActivityAppXposedConfig activityAppXposedConfig = (ActivityAppXposedConfig) obj8;
                ArrayList arrayList7 = (ArrayList) obj7;
                ex0[] ex0VarArr5 = ActivityAppXposedConfig.o;
                xk1.A(overScrollListView, "$lv");
                xk1.A(activityAppXposedConfig, "this$0");
                xk1.x(arrayList7);
                overScrollListView.setAdapter((ListAdapter) new wx1(activityAppXposedConfig, arrayList7));
                ta1 ta1Var2 = activityAppXposedConfig.g;
                if (ta1Var2 != null) {
                    ta1Var2.a();
                    return;
                } else {
                    xk1.C1("processBarDialog");
                    throw null;
                }
            case 12:
                ActivityAppXposedDetails activityAppXposedDetails = (ActivityAppXposedDetails) obj8;
                ed1 ed1Var = (ed1) obj7;
                ex0[] ex0VarArr6 = ActivityAppXposedDetails.s;
                xk1.A(activityAppXposedDetails, "this$0");
                xk1.A(ed1Var, "$dialog");
                String obj11 = ((EditText) obj9).getText().toString();
                if (obj11.length() == 0) {
                    activityAppXposedDetails.r().b = 0;
                    return;
                }
                try {
                    int parseInt = Integer.parseInt(obj11);
                    if (parseInt < 96 && parseInt != 0) {
                        Toast.makeText(activityAppXposedDetails.getApplicationContext(), activityAppXposedDetails.getString(R.string.xp_dpi_limit), 0).show();
                        return;
                    }
                    activityAppXposedDetails.r().b = parseInt;
                    if (parseInt == 0) {
                        activityAppXposedDetails.p().setText(activityAppXposedDetails.getString(R.string._default));
                    } else {
                        activityAppXposedDetails.p().setText(String.valueOf(parseInt));
                    }
                    u80 u80Var2 = (u80) ed1Var.c;
                    if (u80Var2 != null) {
                        u80Var2.a();
                        return;
                    }
                    return;
                } catch (Exception unused5) {
                    return;
                }
            case 13:
                final dd1 dd1Var = (dd1) obj9;
                final ActivityApplications activityApplications = (ActivityApplications) obj8;
                final ed1 ed1Var2 = (ed1) obj7;
                ex0[] ex0VarArr7 = ActivityApplications.o;
                xk1.A(dd1Var, "$lastInput");
                xk1.A(activityApplications, "this$0");
                xk1.A(ed1Var2, "$appState");
                final long currentTimeMillis = System.currentTimeMillis();
                dd1Var.c = currentTimeMillis;
                fq fqVar2 = Scene.e;
                Scene.g.postDelayed(new Runnable() { // from class: a.z4
                    @Override // java.lang.Runnable
                    public final void run() {
                        ex0[] ex0VarArr8 = ActivityApplications.o;
                        dd1 dd1Var2 = dd1.this;
                        xk1.A(dd1Var2, "$lastInput");
                        ActivityApplications activityApplications2 = activityApplications;
                        xk1.A(activityApplications2, "this$0");
                        ed1 ed1Var3 = ed1Var2;
                        xk1.A(ed1Var3, "$appState");
                        if (dd1Var2.c == currentTimeMillis) {
                            Editable text = activityApplications2.q().getText();
                            xk1.z(text, "apps_search_box.text");
                            activityApplications2.t(text, (en0) ed1Var3.c);
                        }
                    }
                }, 500L);
                return;
            case 14:
                q30.K0(q30.b(za0.b), null, new f5((ActivityApplications) obj9, (List) obj8, (v80) obj7, null), 3);
                return;
            case 15:
                ActivityAutoClick activityAutoClick = (ActivityAutoClick) obj9;
                List list = (List) obj8;
                SharedPreferences sharedPreferences = (SharedPreferences) obj7;
                ex0[] ex0VarArr8 = ActivityAutoClick.m;
                xk1.A(activityAutoClick, "this$0");
                xk1.A(list, "$options");
                ta1 ta1Var3 = activityAutoClick.l;
                if (ta1Var3 == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                ta1Var3.a();
                new p50(activityAutoClick.getThemeMode().f553a, new ArrayList(list), true, new kx(list, 1, sharedPreferences)).W(activityAutoClick.getSupportFragmentManager(), "standby_apps");
                return;
            case 16:
                ActivityCustomCommand activityCustomCommand = (ActivityCustomCommand) obj9;
                String str6 = (String) obj8;
                String str7 = (String) obj7;
                ex0[] ex0VarArr9 = ActivityCustomCommand.j;
                xk1.A(activityCustomCommand, "this$0");
                xk1.A(str6, "$title");
                xk1.A(str7, "$script");
                activityCustomCommand.q(str6, str7, true);
                return;
            case 17:
                String str8 = (String) obj9;
                String str9 = (String) obj8;
                ArrayList<mj1> arrayList8 = (ArrayList) obj7;
                ex0[] ex0VarArr10 = ActivityFpsSession.R0;
                xk1.A(str8, "$chartOptionalKey");
                xk1.A(str9, "$chartOptionalNormal");
                xk1.A(arrayList8, "$optional");
                fq fqVar3 = Scene.e;
                String F = nv1.F(str8, str9);
                xk1.x(F);
                List w2 = am1.w2(F, new String[]{","}, 0, 6);
                for (mj1 mj1Var : arrayList8) {
                    mj1Var.d = ww.v2(w2, mj1Var.c);
                }
                j40 j40Var = za0.f763a;
                q30.K0(q30.b(a11.f10a), null, new h9(arrayList8, null), 3);
                return;
            case 18:
                TextView textView2 = (TextView) obj9;
                CharSequence charSequence = (CharSequence) obj8;
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) obj7;
                ex0[] ex0VarArr11 = ActivityFpsSession.R0;
                xk1.A(textView2, "$this_run");
                xk1.A(charSequence, "$text");
                xk1.A(activityFpsSession, "this$0");
                CharSequence text = textView2.getText();
                if (text != null && text.length() != 0) {
                    textView2.append("\n");
                }
                textView2.append(charSequence);
                ((BlurView) activityFpsSession.i.a(ActivityFpsSession.R0[6])).setVisibility(0);
                return;
            case 19:
                ActivityFpsSession activityFpsSession2 = (ActivityFpsSession) obj9;
                FpsWatchSession fpsWatchSession = (FpsWatchSession) obj8;
                String str10 = (String) obj7;
                xk1.A(activityFpsSession2, "this$0");
                xk1.A(fpsWatchSession, "$item");
                xk1.A(str10, "$fileName");
                ActivityFpsSession.q(activityFpsSession2, new bm0(activityFpsSession2, fpsWatchSession, str10, i3));
                return;
            case 20:
                ActivityThreadsStat activityThreadsStat = (ActivityThreadsStat) obj9;
                List list2 = (List) obj8;
                String str11 = (String) obj7;
                xk1.A(activityThreadsStat, "this$0");
                xk1.A(list2, "$threads");
                xk1.A(str11, "$fileName");
                ActivityThreadsStat.p(activityThreadsStat, new bm0(activityThreadsStat, list2, str11, 3));
                return;
            case 21:
                k50 k50Var = (k50) obj9;
                Point point = (Point) obj8;
                DisplayMetrics displayMetrics = (DisplayMetrics) obj7;
                xk1.A(k50Var, "this$0");
                xk1.A(point, "$point");
                xk1.A(displayMetrics, "$dm");
                k50Var.a(point, displayMetrics, true);
                return;
            case 22:
                EditText editText = (EditText) obj9;
                c70 c70Var = (c70) obj8;
                ed1 ed1Var3 = (ed1) obj7;
                xk1.A(c70Var, "this$0");
                xk1.A(ed1Var3, "$d");
                Editable text2 = editText.getText();
                if (text2 == null || (obj2 = text2.toString()) == null || (str = am1.D2(obj2).toString()) == null) {
                    str = "";
                }
                c70Var.e(true);
                if (!am1.z2(str, "SK") && !am1.z2(str, "PK")) {
                    Pattern compile = Pattern.compile("20[0-9]{26}");
                    xk1.z(compile, "compile(pattern)");
                    if (!compile.matcher(str).matches()) {
                        Pattern compile2 = Pattern.compile("10[0-9]{30}");
                        xk1.z(compile2, "compile(pattern)");
                        if (!compile2.matcher(str).matches()) {
                            Pattern compile3 = Pattern.compile("[0-9A-Z]{17}");
                            xk1.z(compile3, "compile(pattern)");
                            if (!compile3.matcher(str).matches()) {
                                Pattern compile4 = Pattern.compile("H[0-9]{10}[A-Z0-9]{5}");
                                xk1.z(compile4, "compile(pattern)");
                                boolean matches = compile4.matcher(str).matches();
                                Activity activity = c70Var.f70a;
                                if (matches) {
                                    editText.setText((CharSequence) null);
                                    c70Var.e(false);
                                    int i6 = w80.f674a;
                                    nv1.G(activity, "请使用卡密激活", "应从购卡平台的结果页(或订单查询页)获取卡密，通过卡密完成兑换", new v60(c70Var, i4));
                                    return;
                                }
                                Pattern compile5 = Pattern.compile("HS[0-9A-Z]{8}");
                                xk1.z(compile5, "compile(pattern)");
                                if (compile5.matcher(str).matches()) {
                                    editText.setText((CharSequence) null);
                                    c70Var.e(false);
                                    int i7 = w80.f674a;
                                    nv1.G(activity, "请使用卡密激活", "应从购卡平台的结果页(或订单查询页)获取卡密，通过卡密完成兑换。但你输入的是卡号而不是卡密，请输入卡密。", new v60(c70Var, 1));
                                    return;
                                }
                                if (am1.z2(str, "4") && str.length() == 23) {
                                    editText.setText((CharSequence) null);
                                    c70Var.e(false);
                                    fq fqVar4 = Scene.e;
                                    nv1.Y("请输入订单号，而不是商家单号！", 0);
                                    return;
                                }
                                fq fqVar5 = Scene.e;
                                nv1.P("order_id", str);
                                Object obj12 = ed1Var3.c;
                                xk1.x(obj12);
                                q30.K0(q30.b(za0.b), null, new x60(c70Var, str, false, (u80) obj12, null), 3);
                                return;
                            }
                        }
                    }
                }
                fq fqVar6 = Scene.e;
                nv1.P("order_id", str);
                Object obj13 = ed1Var3.c;
                xk1.x(obj13);
                q30.K0(q30.b(za0.b), null, new x60(c70Var, str, false, (u80) obj13, null), 3);
                return;
            case 23:
                c70 c70Var2 = (c70) obj9;
                u80 u80Var3 = (u80) obj8;
                String str12 = (String) obj7;
                xk1.A(c70Var2, "this$0");
                xk1.A(u80Var3, "$dialog");
                xk1.A(str12, "$eCode");
                q30.K0(q30.b(za0.b), null, new x60(c70Var2, str12, true, u80Var3, null), 3);
                return;
            case 24:
                String str13 = (String) obj8;
                w60 w60Var = ((c70) obj9).b;
                String type = ((ActivationCodeResponse) obj7).getType();
                y1 y1Var = (y1) w60Var;
                int i8 = y1Var.c;
                Object obj14 = y1Var.d;
                switch (i8) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(str13, "code");
                        xk1.A(type, "type");
                        j40 j40Var2 = za0.f763a;
                        q30.K0(q30.b(a11.f10a), null, new mg((ActivityStartSplash) obj14, null), 3);
                        return;
                    default:
                        xk1.A(str13, "code");
                        xk1.A(type, "type");
                        zq0 zq0Var = (zq0) obj14;
                        zq0Var.u0.p();
                        ActivatedStateModel activatedStateModel = zq0Var.t0;
                        if (activatedStateModel != null && activatedStateModel.getActivated()) {
                            zq0Var.a0();
                            return;
                        }
                        fq fqVar7 = Scene.e;
                        String m = zq0Var.m(R.string.user_activation_complete);
                        xk1.z(m, "getString(R.string.user_activation_complete)");
                        nv1.Y(m, 0);
                        xm0 d = zq0Var.d();
                        if (d != null) {
                            d.finish();
                            return;
                        }
                        return;
                }
            case 25:
                u80 u80Var4 = (u80) obj9;
                a80 a80Var = (a80) obj8;
                ff1 ff1Var2 = (ff1) obj7;
                xk1.A(u80Var4, "$dialog");
                xk1.A(a80Var, "this$0");
                xk1.A(ff1Var2, "$file");
                u80Var4.a();
                int i9 = w80.f674a;
                q30.K0(q30.b(za0.b), null, new v70(ff1Var2, a80Var, nv1.K(a80Var.f17a, null), null), 3);
                return;
            case 26:
                TextView textView3 = (TextView) obj8;
                hm1 hm1Var = (hm1) obj7;
                xk1.A(hm1Var, "this$0");
                CharSequence text3 = ((TextView) obj9).getText();
                String obj15 = (text3 == null || (obj4 = text3.toString()) == null) ? null : am1.D2(obj4).toString();
                CharSequence text4 = textView3.getText();
                String obj16 = (text4 == null || (obj3 = text4.toString()) == null) ? null : am1.D2(obj3).toString();
                if (obj15 != null && obj15.length() != 0 && obj16 != null && obj16.length() != 0) {
                    ta1.c((ta1) hm1Var.c);
                    q30.K0(q30.b(za0.b), null, new s90(hm1Var, obj15, obj16, null), 3);
                    return;
                } else {
                    fq fqVar8 = Scene.e;
                    String string2 = ((Context) hm1Var.d).getString(R.string.user_please_uid);
                    xk1.z(string2, "context.getString(R.string.user_please_uid)");
                    nv1.Y(string2, 0);
                    return;
                }
            case 27:
                TextView textView4 = (TextView) obj8;
                ql qlVar = (ql) obj7;
                xk1.A(qlVar, "this$0");
                CharSequence text5 = ((TextView) obj9).getText();
                String obj17 = (text5 == null || (obj6 = text5.toString()) == null) ? null : am1.D2(obj6).toString();
                CharSequence text6 = textView4.getText();
                String obj18 = (text6 == null || (obj5 = text6.toString()) == null) ? null : am1.D2(obj5).toString();
                if (obj17 == null || obj17.length() == 0 || obj18 == null || obj18.length() == 0) {
                    fq fqVar9 = Scene.e;
                    String string3 = ((Context) qlVar.d).getString(R.string.user_please_uid);
                    xk1.z(string3, "context.getString(R.string.user_please_uid)");
                    nv1.Y(string3, 0);
                    return;
                }
                ((x90) qlVar.e).a(obj18);
                u80 u80Var5 = (u80) qlVar.f;
                if (u80Var5 != null) {
                    u80Var5.a();
                }
                qlVar.f = null;
                return;
            case 28:
                in0 in0Var = (in0) obj9;
                List list3 = (List) obj8;
                ListView listView2 = (ListView) obj7;
                fc0 fc0Var = in0.f0;
                xk1.A(in0Var, "this$0");
                xk1.A(listView2, "$lv");
                try {
                    Context M2 = in0Var.M();
                    ArrayList arrayList9 = new ArrayList(list3);
                    String str14 = in0Var.e0;
                    f30 f30Var3 = f30.f142a;
                    qi qiVar = new qi(M2, arrayList9, str14, xk1.g(f30.u(), "basic"));
                    WeakReference weakReference = new WeakReference(qiVar);
                    listView2.setAdapter((ListAdapter) qiVar);
                    listView2.setOnItemClickListener(new dn0(in0Var, i4, weakReference));
                    hn0 hn0Var = hn0.e;
                    c5 c5Var = new c5(in0Var, i3, weakReference);
                    zc1 zc1Var = new zc1();
                    zc1 zc1Var2 = new zc1();
                    cd1 cd1Var = new cd1();
                    cd1Var.c = -1;
                    listView2.setOnTouchListener(new xz0(hn0Var, listView2, 0, zc1Var, zc1Var2, cd1Var, c5Var));
                    in0Var.X().setChecked(false);
                    in0Var.V().setVisibility(8);
                    return;
                } catch (Exception unused6) {
                    return;
                }
        }
    }
}
