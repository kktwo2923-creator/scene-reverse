package a;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAddinOnline;

/* loaded from: classes.dex */
public final class n3 extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ta1 f399a;
    public final /* synthetic */ ActivityAddinOnline b;

    public n3(ta1 ta1Var, ActivityAddinOnline activityAddinOnline) {
        this.f399a = ta1Var;
        this.b = activityAddinOnline;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.f399a.a();
        if (webView != null) {
            this.b.setTitle(webView.getTitle());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        String string = this.b.getString(R.string.please_wait);
        xk1.z(string, "getString(R.string.please_wait)");
        this.f399a.b(string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return false;
    }
}
