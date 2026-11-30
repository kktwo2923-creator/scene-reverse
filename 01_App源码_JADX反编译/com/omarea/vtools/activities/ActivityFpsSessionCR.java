package com.omarea.vtools.activities;

import a.ex0;
import a.fd1;
import a.fq;
import a.gu1;
import a.h81;
import a.nv1;
import a.p5;
import a.va1;
import a.x9;
import a.xk1;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ActivityFpsSessionCR extends p5 {
    public static final /* synthetic */ ex0[] f;
    public final gu1 d = xk1.o(this, R.id.session_detail);
    public final h81 e;

    static {
        va1 va1Var = new va1(ActivityFpsSessionCR.class, "session_detail", "getSession_detail()Landroid/webkit/WebView;");
        fd1.f150a.getClass();
        f = new ex0[]{va1Var};
    }

    public ActivityFpsSessionCR() {
        fq fqVar = Scene.e;
        this.e = new h81(nv1.u());
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String stringExtra;
        super.onCreate(bundle);
        setContentView(R.layout.activity_fps_session_cr);
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("sessionId", 0L) : 0L;
        Intent intent2 = getIntent();
        String str2 = (intent2 == null || (stringExtra = intent2.getStringExtra("appName")) == null) ? "" : stringExtra;
        Intent intent3 = getIntent();
        String str3 = null;
        String stringExtra2 = intent3 != null ? intent3.getStringExtra("packageName") : null;
        Intent intent4 = getIntent();
        long longExtra2 = intent4 != null ? intent4.getLongExtra("beginTime", 0L) : 0L;
        Intent intent5 = getIntent();
        if (intent5 == null || (str = intent5.getStringExtra("url")) == null) {
            fq fqVar = Scene.e;
            String string = nv1.E().getString("custom_fps_render", "");
            if (string != null && string.length() > 0) {
                str3 = string;
            }
            str = str3 == null ? "file:///android_asset/fps.html" : str3;
        }
        WebView p = p();
        p.getSettings().setJavaScriptEnabled(true);
        p.getSettings().setDomStorageEnabled(true);
        p.addJavascriptInterface(new x9(this, longExtra, str2, stringExtra2, longExtra2), "SessionBridge");
        p.loadUrl(str);
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        p().removeAllViews();
        p().destroy();
        super.onDestroy();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        getDelegate().f();
    }

    public final WebView p() {
        return (WebView) this.d.a(f[0]);
    }
}
