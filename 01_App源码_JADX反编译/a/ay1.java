package a;

import com.omarea.krscript.model.ShellHandlerBase;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;

/* loaded from: classes.dex */
public final class ay1 extends XC_MethodHook {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ ay1(boolean z, int i) {
        this.f37a = i;
        this.b = z;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f37a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                super.afterHookedMethod(methodHookParam);
                try {
                    if (((Boolean) methodHookParam.args[0]).booleanValue()) {
                        XposedHelpers.callMethod(methodHookParam.thisObject, "setForeground", new Object[]{Boolean.FALSE});
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                if (this.b) {
                    XposedHelpers.callMethod(methodHookParam.thisObject, "stopForeground", new Object[]{Boolean.TRUE});
                    break;
                }
                break;
        }
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f37a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (this.b) {
                    methodHookParam.args[0] = Boolean.FALSE;
                }
                super.afterHookedMethod(methodHookParam);
                break;
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
        }
    }
}
