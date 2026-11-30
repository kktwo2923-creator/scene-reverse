package com.omarea.vtools.activities;

import a.ex0;
import a.fd1;
import a.gu1;
import a.jw0;
import a.mj1;
import a.nj1;
import a.ou0;
import a.p5;
import a.ql;
import a.qu0;
import a.rj1;
import a.sp;
import a.ta1;
import a.u4;
import a.ui1;
import a.v4;
import a.va1;
import a.ww;
import a.wx1;
import a.xk1;
import a.xx1;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ListAdapter;
import com.omarea.common.ui.OverScrollListView;
import com.omarea.common.ui.SelectView;
import com.omarea.model.AppInfo;
import com.omarea.model.SceneConfigInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityAppXposedConfig extends p5 {
    public static final /* synthetic */ ex0[] o;
    public ta1 g;
    public sp h;
    public ArrayList i;
    public ArrayList j;
    public ql k;
    public View m;
    public boolean n;
    public final gu1 d = xk1.o(this, R.id.config_search_box);
    public final gu1 e = xk1.o(this, R.id.configlist_type);
    public final gu1 f = xk1.o(this, R.id.scene_app_list);
    public final List l = xk1.E0("/data", "/system", "*");

    static {
        va1 va1Var = new va1(ActivityAppXposedConfig.class, "config_search_box", "getConfig_search_box()Landroid/widget/EditText;");
        fd1.f150a.getClass();
        o = new ex0[]{va1Var, new va1(ActivityAppXposedConfig.class, "configlist_type", "getConfiglist_type()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityAppXposedConfig.class, "scene_app_list", "getScene_app_list()Lcom/omarea/common/ui/OverScrollListView;")};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void r(ActivityAppXposedConfig activityAppXposedConfig) {
        if (activityAppXposedConfig.n) {
            return;
        }
        ta1 ta1Var = activityAppXposedConfig.g;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        new Thread(new v4(activityAppXposedConfig, false, 0 == true ? 1 : 0)).start();
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 0 || intent == null || this.j == null) {
            return;
        }
        int i3 = -1;
        if (i2 == -1) {
            try {
                ListAdapter adapter = q().getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.XposedAppsAdapter");
                wx1 wx1Var = (wx1) adapter;
                Bundle extras = intent.getExtras();
                xk1.x(extras);
                String string = extras.getString("app");
                ArrayList arrayList = this.j;
                xk1.x(arrayList);
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ArrayList arrayList2 = this.j;
                    xk1.x(arrayList2);
                    if (xk1.g(((AppInfo) arrayList2.get(i4)).getPackageName(), string)) {
                        i3 = i4;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                ArrayList arrayList3 = wx1Var.f;
                xk1.x(arrayList3);
                Object obj = arrayList3.get(i3);
                xk1.z(obj, "list!![position]");
                s((AppInfo) obj);
                wx1 wx1Var2 = (wx1) q().getAdapter();
                if (wx1Var2 != null) {
                    View view = this.m;
                    xk1.x(view);
                    wx1Var2.a(view, i3);
                }
            } catch (Exception e) {
                Log.e("update-list", e.getMessage());
            }
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_xposed_config);
        setBackArrow();
        int i = 0;
        xk1.z(getContext().getSharedPreferences("global", 0), "context.getSharedPrefere…PF, Context.MODE_PRIVATE)");
        this.k = new ql(this, 17);
        this.g = new ta1(this, null);
        this.h = new sp(this, true);
        xk1.z(getSharedPreferences("global", 0), "getSharedPreferences(Spf…PF, Context.MODE_PRIVATE)");
        q().setOnItemClickListener(new nj1(4, this));
        ((EditText) this.d.a(o[0])).setOnEditorActionListener(new ui1(this, 5));
        SelectView p = p();
        String[] stringArray = getResources().getStringArray(R.array.powercfg_apptype_filter);
        xk1.z(stringArray, "resources.getStringArray….powercfg_apptype_filter)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i2 = 0;
        while (true) {
            List list = this.l;
            if (i >= length) {
                p.setItems(arrayList);
                p().setValue((String) ww.w2(list));
                p().setOnItemSelected(new rj1(3, this));
                return;
            } else {
                String str = stringArray[i];
                xk1.z(str, "label");
                arrayList.add(new mj1(str, (String) list.get(i2)));
                i++;
                i2++;
            }
        }
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        ql qlVar = this.k;
        if (qlVar == null) {
            xk1.C1("xposedExtension");
            throw null;
        }
        qlVar.W();
        ta1 ta1Var = this.g;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        super.onDestroy();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        ql qlVar = this.k;
        if (qlVar == null) {
            xk1.C1("xposedExtension");
            throw null;
        }
        qlVar.c(new u4(this, 0));
        setTitle(getString(R.string.menu_xposed_app));
    }

    public final SelectView p() {
        return (SelectView) this.e.a(o[1]);
    }

    public final OverScrollListView q() {
        return (OverScrollListView) this.f.a(o[2]);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void s(AppInfo appInfo) {
        appInfo.setSelected(false);
        String packageName = appInfo.getPackageName();
        new SceneConfigInfo().packageName = packageName;
        ql qlVar = this.k;
        xx1 xx1Var = null;
        if (qlVar == null) {
            xk1.C1("xposedExtension");
            throw null;
        }
        if (((qu0) qlVar.e) != null) {
            xk1.A(packageName, "packageName");
            xx1 xx1Var2 = new xx1(packageName);
            try {
                qu0 qu0Var = (qu0) qlVar.e;
                xk1.x(qu0Var);
                jw0 jw0Var = new jw0(((ou0) qu0Var).b(xx1Var2.f732a));
                Iterator j = jw0Var.j();
                xk1.z(j, "config.keys()");
                while (j.hasNext()) {
                    String str = (String) j.next();
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -743846049:
                                if (!str.equals("webDebug")) {
                                    break;
                                } else {
                                    xx1Var2.e = jw0Var.b(str);
                                    break;
                                }
                            case 99677:
                                if (!str.equals("dpi")) {
                                    break;
                                } else {
                                    xx1Var2.b = jw0Var.d(str);
                                    break;
                                }
                            case 539018453:
                                if (!str.equals("excludeRecent")) {
                                    break;
                                } else {
                                    xx1Var2.c = jw0Var.b(str);
                                    break;
                                }
                            case 848088603:
                                if (!str.equals("smoothScroll")) {
                                    break;
                                } else {
                                    xx1Var2.d = jw0Var.b(str);
                                    break;
                                }
                        }
                    }
                }
                xx1Var = xx1Var2;
            } catch (Exception unused) {
            }
            if (xx1Var != null) {
                StringBuilder sb = new StringBuilder();
                int i = xx1Var.b;
                if (i > 0) {
                    sb.append("DPI:" + i + "  ");
                }
                if (xx1Var.c) {
                    sb.append(getString(R.string.xp_hide_recent) + "  ");
                }
                if (xx1Var.d) {
                    sb.append(getString(R.string.xp_slow_scroll) + "  ");
                }
                if (xx1Var.e) {
                    sb.append(getString(R.string.xp_web_debug) + "  ");
                }
                appInfo.desc = sb.toString();
            }
        }
    }
}
