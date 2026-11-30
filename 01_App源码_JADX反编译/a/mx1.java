package a;

import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class mx1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public /* synthetic */ mx1(View view, int i) {
        this.c = i;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ft0 ft0Var = ft0.c;
        int i = this.c;
        View view = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 1:
                WindowManager windowManager = sj0.n;
                if (Build.VERSION.SDK_INT >= 27) {
                    q30.K0(ft0Var, za0.b, new pj0(view, null), 2);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                WindowManager windowManager2 = sj0.n;
                xk1.A(view, "$view");
                if (Build.VERSION.SDK_INT >= 27) {
                    q30.K0(ft0Var, za0.b, new ej0(view, null), 2);
                    break;
                }
                break;
            default:
                WindowManager windowManager3 = uj0.e;
                xk1.A(view, "$view");
                if (Build.VERSION.SDK_INT >= 27) {
                    q30.K0(ft0Var, za0.b, new tj0(view, null), 2);
                    break;
                }
                break;
        }
    }
}
