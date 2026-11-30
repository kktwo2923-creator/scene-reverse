package com.omarea.vtools.activities;

import a.a41;
import a.b4;
import a.cl;
import a.d4;
import a.ex0;
import a.fd1;
import a.fq;
import a.fv;
import a.gu1;
import a.mj1;
import a.mw;
import a.nj1;
import a.nv1;
import a.p5;
import a.q30;
import a.ql;
import a.sn;
import a.sp;
import a.ta1;
import a.ui1;
import a.va1;
import a.ww;
import a.xk1;
import a.ym1;
import a.z3;
import a.za0;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.SceneConfigInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppConfig2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityAppConfig2 extends p5 {
    public static final /* synthetic */ ex0[] s;
    public ta1 i;
    public sp k;
    public ArrayList l;
    public ArrayList m;
    public final fv n;
    public final List o;
    public final List p;
    public View q;
    public boolean r;
    public final gu1 d = xk1.o(this, R.id.btn_reset);
    public final gu1 e = xk1.o(this, R.id.config_search_box);
    public final gu1 f = xk1.o(this, R.id.configlist_modes);
    public final gu1 g = xk1.o(this, R.id.configlist_type);
    public final gu1 h = xk1.o(this, R.id.scene_app_list);
    public final ym1 j = new ym1(d4.e);

    static {
        va1 va1Var = new va1(ActivityAppConfig2.class, "btn_reset", "getBtn_reset()Landroid/widget/ImageView;");
        fd1.f150a.getClass();
        s = new ex0[]{va1Var, new va1(ActivityAppConfig2.class, "config_search_box", "getConfig_search_box()Landroid/widget/EditText;"), new va1(ActivityAppConfig2.class, "configlist_modes", "getConfiglist_modes()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityAppConfig2.class, "configlist_type", "getConfiglist_type()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityAppConfig2.class, "scene_app_list", "getScene_app_list()Landroid/widget/ListView;")};
    }

    public ActivityAppConfig2() {
        fq fqVar = Scene.e;
        this.n = new fv(nv1.u(), 2);
        this.o = xk1.E0("/data", "/system", "*");
        this.p = xk1.E0("*", a41.i, a41.l, a41.j, a41.k, "", a41.o);
    }

    public static void u(ActivityAppConfig2 activityAppConfig2) {
        if (activityAppConfig2.r) {
            return;
        }
        ta1 ta1Var = activityAppConfig2.i;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        q30.K0(q30.b(za0.b), null, new z3(activityAppConfig2, false, null), 3);
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 0 || intent == null || this.m == null) {
            return;
        }
        int i3 = -1;
        if (i2 == -1) {
            try {
                ListAdapter adapter = s().getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterSceneMode");
                cl clVar = (cl) adapter;
                Bundle extras = intent.getExtras();
                xk1.x(extras);
                String string = extras.getString("app");
                ArrayList arrayList = this.m;
                xk1.x(arrayList);
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ArrayList arrayList2 = this.m;
                    xk1.x(arrayList2);
                    if (xk1.g(((AppInfo) arrayList2.get(i4)).getPackageName(), string)) {
                        i3 = i4;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                ArrayList arrayList3 = clVar.f;
                xk1.x(arrayList3);
                Object obj = arrayList3.get(i3);
                xk1.z(obj, "list!![position]");
                v((AppInfo) obj);
                cl clVar2 = (cl) s().getAdapter();
                if (clVar2 != null) {
                    View view = this.q;
                    xk1.x(view);
                    clVar2.a(view, i3);
                }
            } catch (Exception e) {
                Log.e("update-list", e.getMessage());
            }
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        List list;
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_config2);
        setBackArrow();
        this.i = new ta1(this, null);
        final int i = 0;
        this.k = new sp(this, false);
        if (t().getAll().isEmpty()) {
            new sn(21).x();
        }
        s().setOnItemClickListener(new nj1(2, this));
        fq fqVar = Scene.e;
        final int i2 = 1;
        if (nv1.E().getBoolean("dynamic_control", false)) {
            s().setOnItemLongClickListener(new AdapterView.OnItemLongClickListener(this) { // from class: a.w3
                public final /* synthetic */ ActivityAppConfig2 b;

                {
                    this.b = this;
                }

                @Override // android.widget.AdapterView.OnItemLongClickListener
                public final boolean onItemLongClick(AdapterView adapterView, View view, int i3, long j) {
                    int i4 = i;
                    ActivityAppConfig2 activityAppConfig2 = this.b;
                    switch (i4) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr = ActivityAppConfig2.s;
                            xk1.A(activityAppConfig2, "this$0");
                            Object item = adapterView.getAdapter().getItem(i3);
                            xk1.y(item, "null cannot be cast to non-null type com.omarea.model.AppInfo");
                            AppInfo appInfo = (AppInfo) item;
                            String packageName = appInfo.getPackageName();
                            String string = activityAppConfig2.t().getString(packageName, "");
                            xk1.x(string);
                            ql.O(new ql(activityAppConfig2, string, new a4(activityAppConfig2, appInfo, adapterView, i3, view, packageName)));
                            break;
                        default:
                            ex0[] ex0VarArr2 = ActivityAppConfig2.s;
                            xk1.A(activityAppConfig2, "this$0");
                            int i5 = w80.f674a;
                            String string2 = activityAppConfig2.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppConfig2, string2, null);
                            break;
                    }
                    return true;
                }
            });
        } else {
            s().setOnItemLongClickListener(new AdapterView.OnItemLongClickListener(this) { // from class: a.w3
                public final /* synthetic */ ActivityAppConfig2 b;

                {
                    this.b = this;
                }

                @Override // android.widget.AdapterView.OnItemLongClickListener
                public final boolean onItemLongClick(AdapterView adapterView, View view, int i3, long j) {
                    int i4 = i2;
                    ActivityAppConfig2 activityAppConfig2 = this.b;
                    switch (i4) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr = ActivityAppConfig2.s;
                            xk1.A(activityAppConfig2, "this$0");
                            Object item = adapterView.getAdapter().getItem(i3);
                            xk1.y(item, "null cannot be cast to non-null type com.omarea.model.AppInfo");
                            AppInfo appInfo = (AppInfo) item;
                            String packageName = appInfo.getPackageName();
                            String string = activityAppConfig2.t().getString(packageName, "");
                            xk1.x(string);
                            ql.O(new ql(activityAppConfig2, string, new a4(activityAppConfig2, appInfo, adapterView, i3, view, packageName)));
                            break;
                        default:
                            ex0[] ex0VarArr2 = ActivityAppConfig2.s;
                            xk1.A(activityAppConfig2, "this$0");
                            int i5 = w80.f674a;
                            String string2 = activityAppConfig2.getString(R.string.detail_dynamic_required);
                            xk1.z(string2, "getString(R.string.detail_dynamic_required)");
                            nv1.H(activityAppConfig2, string2, null);
                            break;
                    }
                    return true;
                }
            });
        }
        p().setOnEditorActionListener(new ui1(this, 3));
        SelectView r = r();
        String[] stringArray = getResources().getStringArray(R.array.powercfg_apptype_filter);
        xk1.z(stringArray, "resources.getStringArray….powercfg_apptype_filter)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            list = this.o;
            if (i3 >= length) {
                break;
            }
            String str = stringArray[i3];
            xk1.z(str, "label");
            arrayList.add(new mj1(str, (String) list.get(i4)));
            i3++;
            i4++;
        }
        r.setItems(arrayList);
        r().setValue((String) ww.w2(list));
        r().setOnItemSelected(new b4(this, 0));
        SelectView q = q();
        String[] stringArray2 = getResources().getStringArray(R.array.powercfg_modes_filter);
        xk1.z(stringArray2, "resources.getStringArray…ay.powercfg_modes_filter)");
        ArrayList arrayList2 = new ArrayList(stringArray2.length);
        int length2 = stringArray2.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            List list2 = this.p;
            if (i5 >= length2) {
                q.setItems(arrayList2);
                q().setValue((String) ww.w2(list2));
                q().setOnItemSelected(new b4(this, 1));
                ((ImageView) this.d.a(s[0])).setOnClickListener(new mw(18, this));
                u(this);
                return;
            }
            String str2 = stringArray2[i5];
            xk1.z(str2, "label");
            arrayList2.add(new mj1(str2, (String) list2.get(i6)));
            i5++;
            i6++;
        }
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        ta1 ta1Var = this.i;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        super.onDestroy();
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_app_scene));
    }

    public final EditText p() {
        return (EditText) this.e.a(s[1]);
    }

    public final SelectView q() {
        return (SelectView) this.f.a(s[2]);
    }

    public final SelectView r() {
        return (SelectView) this.g.a(s[3]);
    }

    public final ListView s() {
        return (ListView) this.h.a(s[4]);
    }

    public final SharedPreferences t() {
        Object a2 = this.j.a();
        xk1.z(a2, "<get-spfPowerCfg>(...)");
        return (SharedPreferences) a2;
    }

    public final void v(AppInfo appInfo) {
        appInfo.setSelected(false);
        String packageName = appInfo.getPackageName();
        String string = t().getString(packageName, "");
        xk1.x(string);
        appInfo.stateTags = string;
        SceneConfigInfo d = this.n.d(packageName);
        StringBuilder sb = new StringBuilder();
        if (d.aloneLight) {
            sb.append(getString(R.string.detail_manual_brightness));
        }
        if (d.disNotice) {
            sb.append(getString(R.string.detail_disable_notification));
        }
        if (d.disButton) {
            sb.append(getString(R.string.detail_disable_keys));
        }
        if (d.gpsOn) {
            sb.append(getString(R.string.detail_open_gps));
        }
        if (d.screenOrientation != -1) {
            String u = new ql(this, 19).u(Integer.valueOf(d.screenOrientation));
            if (u.length() > 0) {
                sb.append(u);
                sb.append("  ");
            }
        }
        appInfo.desc = sb.toString();
    }
}
