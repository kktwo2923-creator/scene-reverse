package a;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class jm0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ km0 d;

    public /* synthetic */ jm0(km0 km0Var, int i) {
        this.c = i;
        this.d = km0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        km0 km0Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ViewParent parent = km0Var.f.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                km0Var.a();
                View view = km0Var.f;
                if (view.isEnabled() && !view.isLongClickable() && km0Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    km0Var.i = true;
                    break;
                }
                break;
        }
    }
}
