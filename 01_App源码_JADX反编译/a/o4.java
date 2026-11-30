package a;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.TextView;
import com.omarea.vtools.activities.ActivityAppDetails;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class o4 implements g60 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f431a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ActivityAppDetails c;

    public o4(SharedPreferences sharedPreferences, View view, ActivityAppDetails activityAppDetails) {
        this.f431a = sharedPreferences;
        this.b = view;
        this.c = activityAppDetails;
    }

    @Override // a.g60
    public final void a(String str) {
        SharedPreferences.Editor edit = this.f431a.edit();
        ActivityAppDetails activityAppDetails = this.c;
        ((str == null || str.length() == 0) ? edit.remove(activityAppDetails.N) : edit.putString(activityAppDetails.N, str)).apply();
        View view = this.b;
        xk1.y(view, "null cannot be cast to non-null type android.widget.TextView");
        ql qlVar = a41.c;
        ((TextView) view).setText(ga1.o(str));
        activityAppDetails.R = -1;
        String str2 = activityAppDetails.N;
        String str3 = str;
        if (((Boolean) activityAppDetails.X.a()).booleanValue()) {
            ArrayList arrayList = ge0.f180a;
            ne0 ne0Var = ne0.v;
            HashMap hashMap = new HashMap();
            hashMap.put("app", str2);
            if (str3 != null) {
                hashMap.put("mode", str3);
            }
            ge0.a(ne0Var, hashMap);
        }
    }
}
