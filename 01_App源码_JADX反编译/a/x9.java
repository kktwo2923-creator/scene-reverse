package a;

import android.graphics.Bitmap;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import com.omarea.Scene;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityFpsSessionCR;
import java.io.ByteArrayOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x9 {

    /* renamed from: a, reason: collision with root package name */
    public final long f704a;
    public final String b;
    public final String c;
    public final long d;
    public final /* synthetic */ ActivityFpsSessionCR e;

    public x9(ActivityFpsSessionCR activityFpsSessionCR, long j, String str, String str2, long j2) {
        this.e = activityFpsSessionCR;
        this.f704a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
    }

    @JavascriptInterface
    public final String getAppName() {
        return this.b;
    }

    @JavascriptInterface
    public final String getAppName(String str) {
        xk1.A(str, "packageName");
        try {
            fq fqVar = Scene.e;
            return new q01(nv1.u(), false, 6).X1(str).f353a;
        } catch (Exception unused) {
            return str;
        }
    }

    @JavascriptInterface
    public final long getBeginTime() {
        return this.d;
    }

    @JavascriptInterface
    public final long getCurrentSessionID() {
        uh0 uh0Var = gi0.z;
        return gi0.C;
    }

    @JavascriptInterface
    public final String getIcon(String str) {
        xk1.A(str, "packageName");
        try {
            fq fqVar = Scene.e;
            q01 q01Var = new q01(nv1.u(), false, 6);
            q01Var.X1(str);
            Bitmap a2 = q01Var.a2(str);
            if (a2 == null) {
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (Exception unused) {
            return "";
        }
    }

    @JavascriptInterface
    public final String getPackageName() {
        String str = this.c;
        return str == null ? "" : str;
    }

    @JavascriptInterface
    public final String getSessionDetail(long j) {
        return this.e.e.c(j);
    }

    @JavascriptInterface
    public final long getSessionId() {
        return this.f704a;
    }

    @JavascriptInterface
    public final String getSessionJson() {
        return getSessionDetail(this.f704a);
    }

    @JavascriptInterface
    public final String getSessionList() {
        JSONArray jSONArray = new JSONArray();
        for (FpsWatchSession fpsWatchSession : this.e.e.T()) {
            JSONObject jSONObject = new JSONObject();
            Long l = fpsWatchSession.sessionId;
            xk1.z(l, "it.sessionId");
            jSONObject.put("id", l.longValue());
            Long l2 = fpsWatchSession.beginTime;
            xk1.z(l2, "it.beginTime");
            jSONObject.put("time", l2.longValue());
            jSONObject.put("packageName", fpsWatchSession.packageName);
            jSONObject.put("remark", fpsWatchSession.sessionDesc);
            jSONObject.put("duration", fpsWatchSession.duration);
            jSONObject.put("fps", fpsWatchSession.avgFPS);
            jSONObject.put("power", fpsWatchSession.avgPower);
            jSONObject.put("mode", fpsWatchSession.mode);
            jSONObject.put("cloudId", fpsWatchSession.cloudId);
            jSONObject.put("modifiedFrom", fpsWatchSession.modifiedFrom);
            jSONArray.put(jSONObject);
        }
        String jSONArray2 = jSONArray.toString();
        xk1.z(jSONArray2, "list.toString()");
        return jSONArray2;
    }

    @JavascriptInterface
    public final boolean isDarkMode() {
        return this.e.getThemeMode().f553a;
    }

    @JavascriptInterface
    public final void showToast(String str) {
        xk1.A(str, "str");
        ex0[] ex0VarArr = ActivityFpsSessionCR.f;
        this.e.p().post(new lx(29, str));
    }
}
