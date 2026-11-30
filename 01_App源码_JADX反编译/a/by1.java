package a;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.omarea.krscript.model.ShellHandlerBase;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;

/* loaded from: classes.dex */
public final class by1 extends XC_MethodHook {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62a;
    public final /* synthetic */ int b;

    public /* synthetic */ by1(int i, int i2) {
        this.f62a = i2;
        this.b = i;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f62a;
        int i2 = this.b;
        switch (i) {
            case 1:
                XposedHelpers.setIntField(XposedHelpers.getObjectField(methodHookParam.thisObject, "mDisplayInfo"), "logicalDensityDpi", i2);
                DisplayMetrics displayMetrics = (DisplayMetrics) methodHookParam.args[0];
                float f = i2 / 160.0f;
                displayMetrics.scaledDensity = f;
                displayMetrics.densityDpi = i2;
                displayMetrics.density = f;
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                DisplayMetrics displayMetrics2 = (DisplayMetrics) XposedHelpers.getObjectField(methodHookParam.thisObject, "mMetrics");
                if (displayMetrics2 != null) {
                    float f2 = i2 / 160.0f;
                    displayMetrics2.scaledDensity = f2;
                    displayMetrics2.densityDpi = i2;
                    displayMetrics2.density = f2;
                    break;
                }
                break;
            case 3:
                methodHookParam.setResult(Integer.valueOf(i2));
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f62a;
        int i2 = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                super.beforeHookedMethod(methodHookParam);
                Context context = (Context) methodHookParam.args[0];
                if (context != null) {
                    try {
                        Configuration configuration = context.getResources().getConfiguration();
                        configuration.densityDpi = i2;
                        context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
                        float f = i2 / 160.0f;
                        context.getResources().getDisplayMetrics().density = f;
                        context.getResources().getDisplayMetrics().densityDpi = i2;
                        context.getResources().getDisplayMetrics().scaledDensity = f;
                        break;
                    } catch (Exception e) {
                        XposedBridge.log(e);
                        return;
                    }
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                DisplayMetrics displayMetrics = (DisplayMetrics) methodHookParam.getResult();
                if (displayMetrics != null) {
                    float f2 = i2 / 160.0f;
                    displayMetrics.scaledDensity = f2;
                    displayMetrics.densityDpi = i2;
                    displayMetrics.density = f2;
                    break;
                }
                break;
            case 5:
                super.beforeHookedMethod(methodHookParam);
                try {
                    Resources resources = ((Activity) methodHookParam.thisObject).getWindow().getDecorView().getResources();
                    DisplayMetrics displayMetrics2 = resources.getDisplayMetrics();
                    Configuration configuration2 = resources.getConfiguration();
                    configuration2.densityDpi = i2;
                    resources.updateConfiguration(configuration2, displayMetrics2);
                    float f3 = i2 / 160.0f;
                    displayMetrics2.density = f3;
                    displayMetrics2.densityDpi = i2;
                    displayMetrics2.scaledDensity = f3;
                    break;
                } catch (Exception e2) {
                    XposedBridge.log(e2);
                    return;
                }
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
        }
    }
}
