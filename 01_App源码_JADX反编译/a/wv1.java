package a;

import android.webkit.WebView;
import com.omarea.krscript.model.ShellHandlerBase;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;

/* loaded from: classes.dex */
public final class wv1 extends XC_MethodHook {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f693a;

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f693a) {
            case 1:
                super.afterHookedMethod(methodHookParam);
                XposedHelpers.callMethod(methodHookParam.thisObject, "setLayerType", new Object[]{2, null});
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f693a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                methodHookParam.args[0] = Boolean.TRUE;
                break;
            case 1:
                try {
                    XposedHelpers.callStaticMethod(WebView.class, "setWebContentsDebuggingEnabled", new Object[]{Boolean.TRUE});
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                methodHookParam.args[0] = 2;
                break;
        }
    }
}
