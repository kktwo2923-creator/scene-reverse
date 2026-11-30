package com.omarea.vtools.activities;

import a.dd1;
import a.ex0;
import a.fd1;
import a.g3;
import a.gu1;
import a.nj1;
import a.p5;
import a.q3;
import a.sh;
import a.sq;
import a.ui1;
import a.va1;
import a.vp;
import a.xi1;
import a.xk1;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.Editable;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityAppActivities extends p5 {
    public static final /* synthetic */ ex0[] f;
    public final gu1 d = xk1.o(this, R.id.activities);
    public final gu1 e = xk1.o(this, R.id.apps_search_box);

    static {
        va1 va1Var = new va1(ActivityAppActivities.class, "activities", "getActivities()Landroid/widget/ListView;");
        fd1.f150a.getClass();
        f = new ex0[]{va1Var, new va1(ActivityAppActivities.class, "apps_search_box", "getApps_search_box()Landroid/widget/EditText;")};
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        ComponentName component;
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_activities);
        setBackArrow();
        q().setOnEditorActionListener(new ui1(this, 1));
        Intent intent = getIntent();
        String valueOf = (intent == null || !intent.hasExtra("keyword")) ? "" : String.valueOf(getIntent().getStringExtra("keyword"));
        dd1 dd1Var = new dd1();
        if (valueOf.length() > 0) {
            q().setText(valueOf);
        }
        q().addTextChangedListener(new xi1(new vp(dd1Var, 15, this)));
        Intent intent2 = getIntent();
        String packageName = (intent2 == null || !intent2.hasExtra("packageName")) ? getPackageName() : String.valueOf(getIntent().getStringExtra("packageName"));
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(packageName);
        String className = (launchIntentForPackage == null || (component = launchIntentForPackage.getComponent()) == null) ? null : component.getClassName();
        Context context = getContext();
        xk1.A(context, "context");
        PackageManager packageManager = context.getPackageManager();
        int i = 0;
        new g3(context, 0);
        xk1.z(packageName, "packageName");
        ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(packageName, 513).activities;
        ArrayList arrayList = activityInfoArr == null ? new ArrayList() : new ArrayList(sq.n2(activityInfoArr));
        ListView p = p();
        Context context2 = getContext();
        Editable text = q().getText();
        if (text == null || (str = text.toString()) == null) {
            str = "";
        }
        sh shVar = new sh(context2, arrayList, str, className != null ? className : "");
        if (className != null) {
            shVar.f = className;
            shVar.g = shVar.a(shVar.e, shVar.d);
            shVar.notifyDataSetChanged();
        }
        p.setAdapter((ListAdapter) shVar);
        p().setOnItemLongClickListener(new q3(i, this));
        p().setOnItemClickListener(new nj1(1, this));
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        Intent intent = getIntent();
        setTitle((intent == null || !intent.hasExtra("appName")) ? "" : getIntent().getStringExtra("appName"));
    }

    public final ListView p() {
        return (ListView) this.d.a(f[0]);
    }

    public final EditText q() {
        return (EditText) this.e.a(f[1]);
    }

    public final void r(Editable editable) {
        String obj = editable.toString();
        ListAdapter adapter = p().getAdapter();
        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterActivities");
        sh shVar = (sh) adapter;
        xk1.A(obj, "text");
        shVar.e = obj;
        shVar.g = shVar.a(obj, shVar.d);
        shVar.notifyDataSetChanged();
    }
}
