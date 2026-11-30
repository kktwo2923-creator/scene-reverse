package a;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActionPageOnline;

/* loaded from: classes.dex */
public final class v2 extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f631a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v2(int i, Object obj) {
        this.f631a = i;
        this.b = obj;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        switch (this.f631a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                super.onPageFinished(webView, str);
                ActionPageOnline actionPageOnline = (ActionPageOnline) this.b;
                actionPageOnline.l.a();
                if (webView != null) {
                    actionPageOnline.setTitle(webView.getTitle());
                    break;
                }
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f631a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                super.onPageStarted(webView, str, bitmap);
                ActionPageOnline actionPageOnline = (ActionPageOnline) this.b;
                ta1 ta1Var = actionPageOnline.l;
                String string = actionPageOnline.getString(R.string.please_wait);
                xk1.z(string, "getString(R.string.please_wait)");
                ta1Var.b(string);
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f631a) {
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        String scheme;
        String str;
        Uri url2;
        int i = this.f631a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (webResourceRequest != null) {
                    try {
                        url = webResourceRequest.getUrl();
                    } catch (Exception unused) {
                        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                    }
                } else {
                    url = null;
                }
                if (url != null && ((scheme = url.getScheme()) == null || !am1.z2(scheme, "http"))) {
                    ((ActionPageOnline) obj).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url.toString())));
                    break;
                }
                break;
            default:
                if (webResourceRequest == null || (url2 = webResourceRequest.getUrl()) == null || (str = url2.toString()) == null) {
                    str = "";
                }
                if (!am1.z2(str, "https://www.paypal.")) {
                    if (!am1.z2(str, "mailto:")) {
                        break;
                    } else {
                        ((w31) obj).c(str);
                        break;
                    }
                } else {
                    ((w31) obj).c(str);
                    break;
                }
                break;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }
}
