package a;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class tz implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tz(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((CoordinatorLayout) obj).q(0);
                break;
            default:
                qk0 qk0Var = (qk0) obj;
                float rotation = qk0Var.s.getRotation();
                if (qk0Var.o != rotation) {
                    qk0Var.o = rotation;
                    qk0Var.p();
                    break;
                }
                break;
        }
        return true;
    }
}
