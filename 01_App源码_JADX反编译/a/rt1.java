package a;

import android.content.Context;
import android.content.res.Resources;
import com.omarea.krscript.model.ShellHandlerBase;
import de.robv.android.xposed.XC_MethodHook;

/* loaded from: classes.dex */
public final class rt1 extends XC_MethodHook {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f522a;
    public final /* synthetic */ mz b;

    public /* synthetic */ rt1(mz mzVar, int i) {
        this.f522a = i;
        this.b = mzVar;
    }

    public final void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f522a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                methodHookParam.setResult(4);
                break;
            case 1:
                Object[] objArr = methodHookParam.args;
                if (objArr != null) {
                    Resources resources = ((Context) objArr[0]).getResources();
                    float f = resources.getDisplayMetrics().density;
                    if (!resources.getConfiguration().isLayoutSizeAtLeast(4)) {
                        mz.q = f;
                        break;
                    } else {
                        mz.q = f * 1.5f;
                        break;
                    }
                }
                break;
            case 8:
                methodHookParam.setResult(200);
                break;
            case 9:
                methodHookParam.setResult(100);
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    public final void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f522a;
        mz mzVar = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                mzVar.getClass();
                methodHookParam.setResult(3000);
                break;
            case 3:
                methodHookParam.setResult(5);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                mzVar.getClass();
                float f = mz.q;
                if (f != -1.0f) {
                    methodHookParam.setResult(Integer.valueOf((int) ((f * 3000.0f) + 0.5f)));
                    break;
                } else {
                    methodHookParam.setResult(3000);
                    break;
                }
            case 5:
                mzVar.getClass();
                methodHookParam.setResult(Float.valueOf(0.012f));
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                mzVar.getClass();
                float f2 = mz.q;
                if (f2 != -1.0f) {
                    methodHookParam.setResult(Integer.valueOf((int) ((f2 * 150.0f) + 0.5f)));
                    break;
                } else {
                    methodHookParam.setResult(150);
                    break;
                }
            case 7:
                mzVar.getClass();
                float f3 = mz.q;
                if (f3 != -1.0f) {
                    methodHookParam.setResult(Integer.valueOf((int) ((f3 * 150.0f) + 0.5f)));
                    break;
                } else {
                    methodHookParam.setResult(150);
                    break;
                }
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
        }
    }
}
