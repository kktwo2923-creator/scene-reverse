package a;

import android.view.View;
import android.widget.PopupWindow;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class fv1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int c;

    public /* synthetic */ fv1(int i) {
        this.c = i;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = qt1.f501a;
                ct1.c(view);
                break;
            case 1:
                xk1.A(view, "v");
                break;
            default:
                xk1.A(view, "v");
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            case 1:
                xk1.A(view, "v");
                PopupWindow popupWindow = (PopupWindow) jq1.f289a.get(view);
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    break;
                }
                break;
            default:
                xk1.A(view, "v");
                if (qh0.f == view) {
                    qh0.f = null;
                    qh0.d = null;
                    qh0.e = Boolean.FALSE;
                    break;
                }
                break;
        }
    }
}
