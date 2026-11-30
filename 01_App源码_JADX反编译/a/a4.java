package a;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import com.omarea.model.AppInfo;
import com.omarea.vtools.activities.ActivityAppConfig2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class a4 implements g60 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityAppConfig2 f13a;
    public final /* synthetic */ AppInfo b;
    public final /* synthetic */ AdapterView c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;
    public final /* synthetic */ String f;

    public a4(ActivityAppConfig2 activityAppConfig2, AppInfo appInfo, AdapterView adapterView, int i, View view, String str) {
        this.f13a = activityAppConfig2;
        this.b = appInfo;
        this.c = adapterView;
        this.d = i;
        this.e = view;
        this.f = str;
    }

    @Override // a.g60
    public final void a(String str) {
        ex0[] ex0VarArr = ActivityAppConfig2.s;
        ActivityAppConfig2 activityAppConfig2 = this.f13a;
        SharedPreferences.Editor edit = activityAppConfig2.t().edit();
        String str2 = this.f;
        ((str == null || str.length() == 0) ? edit.remove(str2) : edit.putString(str2, str)).apply();
        activityAppConfig2.v(this.b);
        Adapter adapter = this.c.getAdapter();
        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterSceneMode");
        View view = this.e;
        xk1.z(view, "view");
        ((cl) adapter).a(view, this.d);
        ArrayList arrayList = ge0.f180a;
        ne0 ne0Var = ne0.v;
        HashMap hashMap = new HashMap();
        hashMap.put("app", str2);
        hashMap.put("mode", str);
        ge0.a(ne0Var, hashMap);
    }
}
