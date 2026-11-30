package com.omarea.vtools.activities;

import a.am1;
import a.ex0;
import a.fd1;
import a.gu1;
import a.ho0;
import a.j71;
import a.n3;
import a.nv1;
import a.p3;
import a.p5;
import a.ql;
import a.qt1;
import a.rx1;
import a.ta1;
import a.u2;
import a.va1;
import a.xk1;
import a.y1;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ActivityAddinOnline extends p5 {
    public static final /* synthetic */ ex0[] g;
    public j71 e;
    public final gu1 d = xk1.o(this, R.id.vtools_online);
    public final int f = 65400;

    static {
        va1 va1Var = new va1(ActivityAddinOnline.class, "vtools_online", "getVtools_online()Landroid/webkit/WebView;");
        fd1.f150a.getClass();
        g = new ex0[]{va1Var};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String str;
        if (i == this.f) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            j71 j71Var = this.e;
            if (j71Var != null) {
                if (data != null) {
                    try {
                        str = nv1.C(this, data);
                    } catch (Exception unused) {
                        str = null;
                    }
                    j71 j71Var2 = this.e;
                    if (j71Var2 != null) {
                        j71Var2.a(str);
                    }
                } else {
                    j71Var.a(null);
                }
            }
            this.e = null;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        setContentView(R.layout.activity_addin_online);
        int i = 2;
        getOnBackPressedDispatcher().a(this, new ho0(this, i));
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(-1);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        rx1 h = qt1.h(getWindow().getDecorView());
        int i2 = 1;
        if (h != null) {
            h.b(true);
            h.a(true);
        }
        if (getIntent().getExtras() != null && (extras = getIntent().getExtras()) != null && extras.containsKey("url")) {
            WebView p = p();
            String string = extras.getString("url");
            xk1.x(string);
            p.loadUrl(string);
        }
        ta1 ta1Var = new ta1(this, null);
        p().setWebChromeClient(new u2(this, i2));
        p().setWebViewClient(new n3(ta1Var, this));
        p().getSettings().setJavaScriptEnabled(true);
        p().getSettings().setLoadWithOverviewMode(true);
        p().getSettings().setUseWideViewPort(true);
        String url = p().getUrl();
        if (url != null && (am1.z2(url, "https://vtools.oss-cn-beijing.aliyuncs.com/") || am1.z2(url, "https://vtools.omarea.com/"))) {
            new ql(p(), new y1(i, this)).D(this, false);
        }
        p().addJavascriptInterface(new p3(this, this), "SceneUI");
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        p().clearCache(true);
        p().removeAllViews();
        p().destroy();
        super.onDestroy();
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        getDelegate().f();
    }

    public final WebView p() {
        return (WebView) this.d.a(g[0]);
    }
}
