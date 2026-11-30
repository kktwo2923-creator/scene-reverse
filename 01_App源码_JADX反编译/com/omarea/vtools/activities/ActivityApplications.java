package com.omarea.vtools.activities;

import a.c5;
import a.cn1;
import a.dd1;
import a.dl1;
import a.ed1;
import a.en0;
import a.ex0;
import a.ez;
import a.f4;
import a.fd1;
import a.fq;
import a.gu1;
import a.gz;
import a.i5;
import a.in0;
import a.mj1;
import a.mn1;
import a.mw;
import a.nv1;
import a.oo0;
import a.p5;
import a.q30;
import a.sn;
import a.tm0;
import a.va1;
import a.w80;
import a.wk1;
import a.xi1;
import a.xk1;
import a.y4;
import a.yc0;
import a.za0;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.provider.DocumentsContract;
import android.text.Editable;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityApplications extends p5 {
    public static final /* synthetic */ ex0[] o;
    public in0 k;
    public in0 l;
    public in0 m;
    public final gu1 d = xk1.o(this, R.id.apps_btn_more);
    public final gu1 e = xk1.o(this, R.id.apps_search_box);
    public final gu1 f = xk1.o(this, R.id.tab_content);
    public final gu1 g = xk1.o(this, R.id.tab_list);
    public final gu1 h = xk1.o(this, R.id.apps_filter);
    public final sn i = new sn(16);
    public final f4 j = new f4(this, 1);
    public final String n = "/sdcard/Android/media/backups";

    static {
        va1 va1Var = new va1(ActivityApplications.class, "apps_btn_more", "getApps_btn_more()Landroid/widget/ImageView;");
        fd1.f150a.getClass();
        o = new ex0[]{va1Var, new va1(ActivityApplications.class, "apps_search_box", "getApps_search_box()Landroid/widget/EditText;"), new va1(ActivityApplications.class, "tab_content", "getTab_content()Landroidx/viewpager/widget/ViewPager;"), new va1(ActivityApplications.class, "tab_list", "getTab_list()Lcom/google/android/material/tabs/TabLayout;"), new va1(ActivityApplications.class, "apps_filter", "getApps_filter()Lcom/omarea/common/ui/SelectView;")};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 8000) {
            if (i2 == -1) {
                s();
                return;
            }
            return;
        }
        if (intent == null || intent.getData() == null) {
            return;
        }
        Uri data = intent.getData();
        sn snVar = this.i;
        snVar.getClass();
        boolean i3 = q30.i(this, DocumentsContract.buildDocumentUriUsingTree(data, DocumentsContract.getTreeDocumentId(data)));
        String str = this.n;
        if (i3) {
            PreferenceManager.getDefaultSharedPreferences(this).edit().putString(str, data.toString()).apply();
            return;
        }
        Log.e((String) snVar.d, "no write permission: " + str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x00a9, code lost:
    
        if (r4 != false) goto L10;
     */
    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        boolean isExternalStorageManager;
        super.onCreate(bundle);
        setContentView(R.layout.activity_applictions);
        setBackArrow();
        ex0[] ex0VarArr = o;
        int i = 0;
        ((ImageView) this.d.a(ex0VarArr[0])).setOnClickListener(new mw(19, this));
        this.k = p(0, 1);
        this.l = p(1, 2);
        this.m = p(2, 3);
        TabLayout tabLayout = (TabLayout) this.g.a(ex0VarArr[3]);
        ViewPager r = r();
        oo0 supportFragmentManager = getSupportFragmentManager();
        xk1.z(supportFragmentManager, "supportFragmentManager");
        cn1 cn1Var = new cn1(tabLayout, r, this, supportFragmentManager, R.layout.list_item_tab);
        String string = getString(R.string.apps_tab_installed);
        xk1.z(string, "getString(R.string.apps_tab_installed)");
        Context context = getContext();
        Object obj = gz.f201a;
        Drawable b = ez.b(context, R.drawable.tab_app);
        xk1.x(b);
        in0 in0Var = this.k;
        if (in0Var == null) {
            xk1.C1("fragmentAppUser");
            throw null;
        }
        cn1Var.a(string, b, in0Var);
        String string2 = getString(R.string.apps_tab_system);
        xk1.z(string2, "getString(R.string.apps_tab_system)");
        Drawable b2 = ez.b(getContext(), R.drawable.tab_security);
        xk1.x(b2);
        in0 in0Var2 = this.l;
        if (in0Var2 == null) {
            xk1.C1("fragmentAppSystem");
            throw null;
        }
        cn1Var.a(string2, b2, in0Var2);
        if (Build.VERSION.SDK_INT >= 30) {
            isExternalStorageManager = Environment.isExternalStorageManager();
        }
        String string3 = getString(R.string.apps_tab_backups);
        xk1.z(string3, "getString(R.string.apps_tab_backups)");
        Drawable b3 = ez.b(getContext(), R.drawable.tab_package);
        xk1.x(b3);
        in0 in0Var3 = this.m;
        if (in0Var3 == null) {
            xk1.C1("fragmentAppBackup");
            throw null;
        }
        cn1Var.a(string3, b3, in0Var3);
        r().setAdapter(cn1Var.g);
        r().setOffscreenPageLimit(4);
        ((TabLayout) this.g.a(ex0VarArr[3])).a(new mn1(2, this));
        ed1 ed1Var = new ed1();
        ed1Var.c = en0.c;
        q().setOnEditorActionListener(new y4(this, i, ed1Var));
        q().addTextChangedListener(new xi1(new yc0(new dd1(), this, ed1Var, 13)));
        SelectView selectView = (SelectView) this.h.a(ex0VarArr[4]);
        String[] stringArray = getResources().getStringArray(R.array.apps_filter);
        xk1.z(stringArray, "resources.getStringArray(R.array.apps_filter)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            String str = stringArray[i2];
            xk1.z(str, "label");
            in0.f0.getClass();
            arrayList.add(new mj1(str, in0.h0[i3].name()));
            i2++;
            i3++;
        }
        selectView.setItems(arrayList);
        ex0[] ex0VarArr2 = o;
        ((SelectView) this.h.a(ex0VarArr2[4])).setValue(((en0) ed1Var.c).name());
        ((SelectView) this.h.a(ex0VarArr2[4])).setOnItemSelected(new c5(ed1Var, i, this));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        xk1.A(menuItem, "item");
        if (menuItem.getItemId() == R.id.action_retrieve) {
            startActivityForResult(new Intent(getContext(), (Class<?>) ActivityAppRetrieve.class), 101);
            return true;
        }
        if (menuItem.getItemId() == R.id.action_batch_uninstall) {
            int i = w80.f674a;
            q30.K0(q30.b(za0.b), null, new i5(nv1.K(this, null), this, this, null), 3);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_applictions));
    }

    public final in0 p(int i, int i2) {
        tm0 x = getSupportFragmentManager().x("android:switcher:" + r().getId() + ":" + i);
        in0 in0Var = x instanceof in0 ? (in0) x : null;
        if (in0Var != null) {
            return in0Var;
        }
        in0.f0.getClass();
        wk1.g(i2, "appType");
        in0 in0Var2 = new in0();
        Bundle bundle = new Bundle();
        bundle.putString("appType", dl1.B(i2));
        in0Var2.Q(bundle);
        return in0Var2;
    }

    public final EditText q() {
        return (EditText) this.e.a(o[1]);
    }

    public final ViewPager r() {
        return (ViewPager) this.f.a(o[2]);
    }

    public final void s() {
        in0 in0Var;
        in0 in0Var2;
        try {
            in0Var2 = this.k;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (in0Var2 == null) {
            xk1.C1("fragmentAppUser");
            throw null;
        }
        in0Var2.Y();
        try {
            in0Var = this.l;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (in0Var == null) {
            xk1.C1("fragmentAppSystem");
            throw null;
        }
        in0Var.Y();
        try {
            in0 in0Var3 = this.m;
            if (in0Var3 != null) {
                in0Var3.Y();
            } else {
                xk1.C1("fragmentAppBackup");
                throw null;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final void t(Editable editable, en0 en0Var) {
        ArrayList T;
        ArrayList T2;
        ArrayList T3;
        String obj = editable.toString();
        in0 in0Var = this.k;
        if (in0Var == null) {
            xk1.C1("fragmentAppUser");
            throw null;
        }
        in0Var.Z(obj);
        in0 in0Var2 = this.k;
        if (in0Var2 == null) {
            xk1.C1("fragmentAppUser");
            throw null;
        }
        xk1.A(en0Var, "value");
        int i = 28;
        if (in0Var2.d0 != en0Var) {
            in0Var2.d0 = en0Var;
            View view = in0Var2.H;
            ListView listView = view != null ? (ListView) view.findViewById(R.id.app_list) : null;
            if (listView != null && (T3 = in0Var2.T()) != null) {
                fq fqVar = Scene.e;
                nv1.M(new yc0(in0Var2, T3, listView, i));
            }
        }
        in0 in0Var3 = this.l;
        if (in0Var3 == null) {
            xk1.C1("fragmentAppSystem");
            throw null;
        }
        in0Var3.Z(obj);
        in0 in0Var4 = this.l;
        if (in0Var4 == null) {
            xk1.C1("fragmentAppSystem");
            throw null;
        }
        if (in0Var4.d0 != en0Var) {
            in0Var4.d0 = en0Var;
            View view2 = in0Var4.H;
            ListView listView2 = view2 != null ? (ListView) view2.findViewById(R.id.app_list) : null;
            if (listView2 != null && (T2 = in0Var4.T()) != null) {
                fq fqVar2 = Scene.e;
                nv1.M(new yc0(in0Var4, T2, listView2, i));
            }
        }
        in0 in0Var5 = this.m;
        if (in0Var5 == null) {
            xk1.C1("fragmentAppBackup");
            throw null;
        }
        in0Var5.Z(obj);
        in0 in0Var6 = this.m;
        if (in0Var6 == null) {
            xk1.C1("fragmentAppBackup");
            throw null;
        }
        if (in0Var6.d0 != en0Var) {
            in0Var6.d0 = en0Var;
            View view3 = in0Var6.H;
            ListView listView3 = view3 != null ? (ListView) view3.findViewById(R.id.app_list) : null;
            if (listView3 == null || (T = in0Var6.T()) == null) {
                return;
            }
            fq fqVar3 = Scene.e;
            nv1.M(new yc0(in0Var6, T, listView3, i));
        }
    }
}
