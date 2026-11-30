package a;

import com.omarea.krscript.model.ShellHandlerBase;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;

/* loaded from: classes.dex */
public final class ue1 extends XC_MethodHook {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f614a;

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f614a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                XposedHelpers.callMethod(methodHookParam.thisObject, "setItemViewCacheSize", new Object[]{0});
                break;
            case 1:
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                XposedHelpers.setObjectField(methodHookParam.thisObject, "mHardwareAccelerated", Boolean.FALSE);
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f614a) {
            case 1:
                methodHookParam.args[0] = 0;
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
            case 3:
                methodHookParam.args[3] = Boolean.FALSE;
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                methodHookParam.args[0] = Integer.valueOf(((Integer) methodHookParam.args[0]).intValue() & (-16777217));
                break;
        }
    }
}
