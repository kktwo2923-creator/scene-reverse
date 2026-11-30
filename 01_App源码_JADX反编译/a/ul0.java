package a;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final /* synthetic */ class ul0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View c;
    public final /* synthetic */ im0 d;
    public final /* synthetic */ lr0 e;

    public /* synthetic */ ul0(View view, im0 im0Var, bm0 bm0Var) {
        this.c = view;
        this.d = im0Var;
        this.e = bm0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.c;
        xk1.A(view, "$view");
        im0 im0Var = this.d;
        xk1.A(im0Var, "this$0");
        lr0 lr0Var = this.e;
        xk1.A(lr0Var, "$onKeyboardHide");
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        if (view.getRootView().getHeight() - rect.bottom > 200) {
            im0Var.b = true;
        } else if (im0Var.b && view.hasFocus()) {
            im0Var.b = false;
            lr0Var.b();
        }
    }
}
