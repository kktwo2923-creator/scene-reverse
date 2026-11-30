package a;

import android.graphics.Color;
import android.webkit.JavascriptInterface;
import com.omarea.vtools.activities.ActivityAddinOnline;

/* loaded from: classes.dex */
public final class p3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityAddinOnline f452a;
    public final /* synthetic */ ActivityAddinOnline b;

    public p3(ActivityAddinOnline activityAddinOnline, ActivityAddinOnline activityAddinOnline2) {
        this.f452a = activityAddinOnline;
        this.b = activityAddinOnline2;
    }

    @JavascriptInterface
    public final boolean setNavigationBarColor(String str) {
        ActivityAddinOnline activityAddinOnline = this.f452a;
        xk1.A(str, "colorStr");
        try {
            int parseColor = Color.parseColor(str);
            ex0[] ex0VarArr = ActivityAddinOnline.g;
            activityAddinOnline.p().post(new o3(activityAddinOnline, parseColor, 1));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public final boolean setStatusBarColor(String str) {
        ActivityAddinOnline activityAddinOnline = this.f452a;
        xk1.A(str, "colorStr");
        int i = 0;
        try {
            int parseColor = Color.parseColor(str);
            ex0[] ex0VarArr = ActivityAddinOnline.g;
            activityAddinOnline.p().post(new o3(activityAddinOnline, parseColor, i));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JavascriptInterface
    public final void showToast(String str) {
        xk1.A(str, "str");
        try {
            ActivityAddinOnline activityAddinOnline = this.f452a;
            ex0[] ex0VarArr = ActivityAddinOnline.g;
            activityAddinOnline.p().post(new vp(this.b, 14, str));
        } catch (Exception unused) {
        }
    }
}
