package com.omarea.vtools.activities;

import a.dd1;
import a.ex0;
import a.fd1;
import a.g3;
import a.gu1;
import a.nj;
import a.p5;
import a.q3;
import a.sq;
import a.t3;
import a.ui1;
import a.va1;
import a.vp;
import a.xi1;
import a.xk1;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.Editable;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityAppComponents extends p5 {
    public static final /* synthetic */ ex0[] f;
    public final gu1 d = xk1.o(this, R.id.activities);
    public final gu1 e = xk1.o(this, R.id.apps_search_box);

    static {
        va1 va1Var = new va1(ActivityAppComponents.class, "activities", "getActivities()Landroid/widget/ListView;");
        fd1.f150a.getClass();
        f = new ex0[]{va1Var, new va1(ActivityAppComponents.class, "apps_search_box", "getApps_search_box()Landroid/widget/EditText;")};
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String obj;
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_activities);
        setBackArrow();
        q().setOnEditorActionListener(new ui1(this, 2));
        Intent intent = getIntent();
        String str = "";
        String valueOf = (intent == null || !intent.hasExtra("keyword")) ? "" : String.valueOf(getIntent().getStringExtra("keyword"));
        dd1 dd1Var = new dd1();
        if (valueOf.length() > 0) {
            q().setText(valueOf);
        }
        q().addTextChangedListener(new xi1(new vp(dd1Var, 16, this)));
        Intent intent2 = getIntent();
        String packageName = (intent2 == null || !intent2.hasExtra("packageName")) ? getPackageName() : String.valueOf(getIntent().getStringExtra("packageName"));
        Intent intent3 = getIntent();
        String stringExtra = (intent3 == null || !intent3.hasExtra("type")) ? "activity" : getIntent().getStringExtra("type");
        xk1.z(packageName, "packageName");
        ArrayList r = r(packageName, stringExtra);
        ListView p = p();
        Context context = getContext();
        String str2 = stringExtra == null ? "" : stringExtra;
        Editable text = q().getText();
        if (text != null && (obj = text.toString()) != null) {
            str = obj;
        }
        p.setAdapter((ListAdapter) new nj(context, r, str2, str));
        p().setOnItemLongClickListener(new q3(1, this));
        p().setOnItemClickListener(new t3(this, packageName, stringExtra, 0));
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ArrayList r(String str, String str2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1655966961:
                    if (str2.equals("activity")) {
                        Context context = getContext();
                        xk1.A(context, "context");
                        PackageManager packageManager = context.getPackageManager();
                        new g3(context, 0);
                        ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(str, 513).activities;
                        if (activityInfoArr != null) {
                            arrayList = new ArrayList(sq.n2(activityInfoArr));
                            arrayList2 = arrayList;
                            break;
                        } else {
                            arrayList2 = new ArrayList();
                            break;
                        }
                    }
                    break;
                case -987494927:
                    if (str2.equals("provider")) {
                        Context context2 = getContext();
                        xk1.A(context2, "context");
                        PackageManager packageManager2 = context2.getPackageManager();
                        new g3(context2, 0);
                        ProviderInfo[] providerInfoArr = packageManager2.getPackageInfo(str, 520).providers;
                        if (providerInfoArr != null) {
                            arrayList = new ArrayList(sq.n2(providerInfoArr));
                            arrayList2 = arrayList;
                            break;
                        } else {
                            arrayList2 = new ArrayList();
                            break;
                        }
                    }
                    break;
                case -808719889:
                    if (str2.equals("receiver")) {
                        Context context3 = getContext();
                        xk1.A(context3, "context");
                        PackageManager packageManager3 = context3.getPackageManager();
                        new g3(context3, 0);
                        ActivityInfo[] activityInfoArr2 = packageManager3.getPackageInfo(str, 514).receivers;
                        if (activityInfoArr2 != null) {
                            arrayList = new ArrayList(sq.n2(activityInfoArr2));
                            arrayList2 = arrayList;
                            break;
                        } else {
                            arrayList2 = new ArrayList();
                            break;
                        }
                    }
                    break;
                case 1984153269:
                    if (str2.equals("service")) {
                        Context context4 = getContext();
                        xk1.A(context4, "context");
                        PackageManager packageManager4 = context4.getPackageManager();
                        new g3(context4, 0);
                        ServiceInfo[] serviceInfoArr = packageManager4.getPackageInfo(str, 516).services;
                        if (serviceInfoArr != null) {
                            arrayList = new ArrayList(sq.n2(serviceInfoArr));
                            arrayList2 = arrayList;
                            break;
                        } else {
                            arrayList2 = new ArrayList();
                            break;
                        }
                    }
                    break;
            }
            return new ArrayList(arrayList2);
        }
        Context context5 = getContext();
        xk1.A(context5, "context");
        PackageManager packageManager5 = context5.getPackageManager();
        new g3(context5, 0);
        ActivityInfo[] activityInfoArr3 = packageManager5.getPackageInfo(str, 513).activities;
        if (activityInfoArr3 == null) {
            arrayList2 = new ArrayList();
            return new ArrayList(arrayList2);
        }
        arrayList = new ArrayList(sq.n2(activityInfoArr3));
        arrayList2 = arrayList;
        return new ArrayList(arrayList2);
    }
}
