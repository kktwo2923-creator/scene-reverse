package a;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActionPageOnline;
import com.omarea.vtools.activities.ActivityAddinOnline;

/* loaded from: classes.dex */
public final class u2 extends WebChromeClient {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f604a;
    public final /* synthetic */ p5 b;

    public /* synthetic */ u2(p5 p5Var, int i) {
        this.f604a = i;
        this.b = p5Var;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        int i = this.f604a;
        final int i2 = 0;
        p5 p5Var = this.b;
        final int i3 = 1;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int i4 = w80.f674a;
                u80 b = nv1.b(new AlertDialog.Builder((ActionPageOnline) p5Var).setMessage(str2).setPositiveButton(R.string.btn_confirm, new f71(1)).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a.t2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        int i5 = i2;
                        JsResult jsResult2 = jsResult;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            default:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                        }
                    }
                }).create());
                if (b != null) {
                    b.b(false);
                    break;
                }
                break;
            default:
                int i5 = w80.f674a;
                u80 b2 = nv1.b(new AlertDialog.Builder((ActivityAddinOnline) p5Var).setMessage(str2).setPositiveButton(R.string.btn_confirm, new f71(2)).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: a.t2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        int i52 = i3;
                        JsResult jsResult2 = jsResult;
                        switch (i52) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            default:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                        }
                    }
                }).create());
                if (b2 != null) {
                    b2.b(false);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        int i = this.f604a;
        final int i2 = 0;
        p5 p5Var = this.b;
        final int i3 = 1;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int i4 = w80.f674a;
                u80 b = nv1.b(new AlertDialog.Builder((ActionPageOnline) p5Var).setMessage(str2).setPositiveButton(R.string.btn_confirm, new DialogInterface.OnClickListener() { // from class: a.s2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        int i6 = i2;
                        JsResult jsResult2 = jsResult;
                        switch (i6) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            case 1:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            default:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                        }
                    }
                }).setNeutralButton(R.string.btn_cancel, new DialogInterface.OnClickListener() { // from class: a.s2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        int i6 = i3;
                        JsResult jsResult2 = jsResult;
                        switch (i6) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            case 1:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            default:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                        }
                    }
                }).create());
                if (b != null) {
                    b.b(false);
                    break;
                }
                break;
            default:
                int i5 = w80.f674a;
                AlertDialog.Builder message = new AlertDialog.Builder((ActivityAddinOnline) p5Var).setMessage(str2);
                final int i6 = 2;
                final int i7 = 3;
                u80 b2 = nv1.b(message.setPositiveButton(R.string.btn_confirm, new DialogInterface.OnClickListener() { // from class: a.s2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i52) {
                        int i62 = i6;
                        JsResult jsResult2 = jsResult;
                        switch (i62) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            case 1:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            default:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                        }
                    }
                }).setNeutralButton(R.string.btn_cancel, new DialogInterface.OnClickListener() { // from class: a.s2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i52) {
                        int i62 = i7;
                        JsResult jsResult2 = jsResult;
                        switch (i62) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            case 1:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (jsResult2 != null) {
                                    jsResult2.confirm();
                                    break;
                                }
                                break;
                            default:
                                if (jsResult2 != null) {
                                    jsResult2.cancel();
                                    break;
                                }
                                break;
                        }
                    }
                }).create());
                if (b2 != null) {
                    b2.b(false);
                    break;
                }
                break;
        }
        return true;
    }
}
