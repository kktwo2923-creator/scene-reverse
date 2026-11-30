package com.omarea.vtools.activities;

import a.am1;
import a.aw;
import a.dd1;
import a.dl1;
import a.ex0;
import a.f3;
import a.f4;
import a.fd1;
import a.fq;
import a.g3;
import a.gu1;
import a.h4;
import a.j4;
import a.mj1;
import a.nv1;
import a.p5;
import a.q3;
import a.q30;
import a.rj1;
import a.s1;
import a.sp;
import a.sq;
import a.ta1;
import a.uh;
import a.ui1;
import a.va1;
import a.vp;
import a.ww;
import a.xi1;
import a.xk1;
import a.za0;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.model.ActivityCacheInfo;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ActivityAppContents extends p5 {
    public static final /* synthetic */ ex0[] q;
    public final gu1 d = xk1.o(this, R.id.app_list);
    public final gu1 e = xk1.o(this, R.id.apps_search_box);
    public final gu1 f = xk1.o(this, R.id.contents_filter);
    public final gu1 g = xk1.o(this, R.id.contents_show_all);
    public final gu1 h = xk1.o(this, R.id.loading_view);
    public final f4 i = new f4(this, 0);
    public final ArrayList j;
    public String k;
    public boolean l;
    public ta1 m;
    public sp n;
    public ArrayList o;
    public String p;

    static {
        va1 va1Var = new va1(ActivityAppContents.class, "app_list", "getApp_list()Landroid/widget/ListView;");
        fd1.f150a.getClass();
        q = new ex0[]{va1Var, new va1(ActivityAppContents.class, "apps_search_box", "getApps_search_box()Landroid/widget/EditText;"), new va1(ActivityAppContents.class, "contents_filter", "getContents_filter()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityAppContents.class, "contents_show_all", "getContents_show_all()Landroid/widget/CheckBox;"), new va1(ActivityAppContents.class, "loading_view", "getLoading_view()Landroid/widget/LinearLayout;")};
    }

    public ActivityAppContents() {
        ArrayList h = xk1.h("activity", "service", "receiver", "provider");
        this.j = h;
        this.k = (String) ww.w2(h);
        this.l = true;
        this.p = "";
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_contents);
        this.m = new ta1(this, null);
        int i = 1;
        this.n = new sp(this, true);
        setBackArrow();
        ex0[] ex0VarArr = q;
        ((LinearLayout) this.h.a(ex0VarArr[4])).setVisibility(0);
        q30.K0(q30.b(za0.b), null, new h4(this, null), 3);
        int i2 = 2;
        ex0 ex0Var = ex0VarArr[2];
        gu1 gu1Var = this.f;
        SelectView selectView = (SelectView) gu1Var.a(ex0Var);
        String[] stringArray = getResources().getStringArray(R.array.config_contents_filter);
        xk1.z(stringArray, "resources.getStringArray…y.config_contents_filter)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            String str = stringArray[i3];
            xk1.z(str, "label");
            Object obj = this.j.get(i4);
            xk1.z(obj, "types[index]");
            arrayList.add(new mj1(str, (String) obj));
            i3++;
            i4++;
        }
        selectView.setItems(arrayList);
        ((SelectView) gu1Var.a(ex0VarArr[2])).setValue(this.k);
        ((SelectView) gu1Var.a(ex0VarArr[2])).setOnItemSelected(new rj1(i, this));
        this.l = getSharedPreferences("app_contents", 0).getBoolean("show_all", true);
        ex0 ex0Var2 = ex0VarArr[3];
        gu1 gu1Var2 = this.g;
        ((CheckBox) gu1Var2.a(ex0Var2)).setChecked(this.l);
        ((CheckBox) gu1Var2.a(ex0VarArr[3])).setOnCheckedChangeListener(new aw(i2, this));
        q().setOnEditorActionListener(new ui1(this, 4));
        q().addTextChangedListener(new xi1(new vp(new dd1(), 17, this)));
        p().setOnItemLongClickListener(new q3(i2, this));
        r();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_am));
    }

    public final ListView p() {
        return (ListView) this.d.a(q[0]);
    }

    public final EditText q() {
        return (EditText) this.e.a(q[1]);
    }

    public final void r() {
        ta1 ta1Var = this.m;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        q30.K0(q30.b(za0.f763a), null, new j4(this, null), 3);
    }

    public final void s(ArrayList arrayList, ListView listView) {
        ArrayList arrayList2;
        uh uhVar;
        String str;
        Cursor rawQuery;
        ArrayList arrayList3;
        Object obj;
        if (arrayList == null) {
            return;
        }
        String str2 = this.k;
        if (this.l) {
            arrayList2 = arrayList;
        } else {
            rawQuery = new g3(getContext(), 0).getReadableDatabase().rawQuery("select distinct package_name from ".concat(g3.a(str2)), null);
            ArrayList arrayList4 = new ArrayList();
            while (rawQuery.moveToNext()) {
                try {
                    arrayList4.add(rawQuery.getString(0));
                } finally {
                }
            }
            rawQuery.close();
            HashSet hashSet = new HashSet(xk1.G0(sq.Y1(arrayList4, 12)));
            ww.O2(arrayList4, hashSet);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.contains(((AppInfo) obj2).getPackageName())) {
                    arrayList5.add(obj2);
                }
            }
            arrayList2 = new ArrayList(arrayList5);
        }
        if (this.p.length() > 0) {
            if (xk1.g(str2, "activity")) {
                g3 g3Var = new g3(getContext(), 0);
                String str3 = this.p;
                rawQuery = g3Var.getReadableDatabase().rawQuery("select name, package_name, exported, enabled, label from activities where name like ? or package_name like ? or label like ?", new String[]{dl1.i("%", str3, "%"), dl1.i("%", str3, "%"), dl1.i("%", str3, "%")});
                arrayList3 = new ArrayList();
                while (rawQuery.moveToNext()) {
                    try {
                        arrayList3.add(new f3(rawQuery, 0));
                    } finally {
                    }
                }
                rawQuery.close();
            } else {
                g3 g3Var2 = new g3(getContext(), 0);
                String str4 = this.p;
                str2.getClass();
                str2.hashCode();
                switch (str2) {
                    case "provider":
                        str = "providers";
                        break;
                    case "receiver":
                        str = "receivers";
                        break;
                    case "service":
                        str = "services";
                        break;
                    default:
                        str = "activities";
                        break;
                }
                SQLiteDatabase readableDatabase = g3Var2.getReadableDatabase();
                String i = dl1.i("%", str4, "%");
                rawQuery = readableDatabase.rawQuery(dl1.i("select name, package_name, exported, enabled from ", str, " where name like ? or package_name like ?"), new String[]{i, i});
                arrayList3 = new ArrayList();
                while (rawQuery.moveToNext()) {
                    try {
                        arrayList3.add(new f3(rawQuery, 2));
                    } finally {
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList(arrayList3);
            String str5 = this.p;
            Locale locale = Locale.ENGLISH;
            String l = dl1.l(locale, "ENGLISH", str5, locale, "this as java.lang.String).toLowerCase(locale)");
            Context context = getContext();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : arrayList2) {
                AppInfo appInfo = (AppInfo) obj3;
                Iterator it = arrayList6.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (xk1.g(((ActivityCacheInfo) obj).packageName, appInfo.getPackageName())) {
                        }
                    } else {
                        obj = null;
                    }
                }
                if (obj == null) {
                    String appName = appInfo.getAppName();
                    Locale locale2 = Locale.ENGLISH;
                    if (am1.d2(dl1.l(locale2, "ENGLISH", appName, locale2, "this as java.lang.String).toLowerCase(locale)"), l)) {
                    }
                }
                arrayList7.add(obj3);
            }
            uhVar = new uh(context, new ArrayList(arrayList7), this.p);
        } else {
            uhVar = new uh(getContext(), arrayList2, this.p);
        }
        WeakReference weakReference = new WeakReference(uhVar);
        fq fqVar = Scene.e;
        nv1.M(new s1(listView, uhVar, weakReference, this, str2, 1));
    }
}
