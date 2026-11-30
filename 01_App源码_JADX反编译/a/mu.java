package a;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.PopupWindow;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class mu implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mu(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
            case 1:
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                zd0 zd0Var = (zd0) obj;
                int i2 = zd0.y;
                if (zd0Var.w != null && (accessibilityManager = zd0Var.v) != null) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    if (bt1.b(zd0Var)) {
                        y.a(accessibilityManager, zd0Var.w);
                        break;
                    }
                }
                break;
            case 3:
                xk1.A(view, "v");
                break;
            default:
                xk1.A(view, "v");
                view.getViewTreeObserver().addOnPreDrawListener(((tb1) obj).m);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                pu puVar = (pu) this.d;
                ViewTreeObserver viewTreeObserver = puVar.A;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        puVar.A = view.getViewTreeObserver();
                    }
                    puVar.A.removeGlobalOnLayoutListener(puVar.l);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 1:
                tl1 tl1Var = (tl1) this.d;
                ViewTreeObserver viewTreeObserver2 = tl1Var.r;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        tl1Var.r = view.getViewTreeObserver();
                    }
                    tl1Var.r.removeGlobalOnLayoutListener(tl1Var.l);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                zd0 zd0Var = (zd0) this.d;
                int i = zd0.y;
                z zVar = zd0Var.w;
                if (zVar == null || (accessibilityManager = zd0Var.v) == null) {
                    return;
                }
                y.b(accessibilityManager, zVar);
                return;
            case 3:
                xk1.A(view, "v");
                PopupWindow popupWindow = ((qj1) this.d).k;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    return;
                }
                return;
            default:
                xk1.A(view, "v");
                view.getViewTreeObserver().removeOnPreDrawListener(((tb1) this.d).m);
                tb1 tb1Var = (tb1) this.d;
                tb1Var.l++;
                synchronized (tb1Var.i) {
                    try {
                        sn snVar = tb1Var.j;
                        if (snVar != null) {
                            snVar.E();
                        }
                        tb1Var.j = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
