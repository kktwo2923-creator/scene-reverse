package a;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import com.omarea.common.ui.OverScrollView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final /* synthetic */ class ac0 implements View.OnTouchListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ac0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        PopupWindow popupWindow;
        int i = this.c;
        boolean z = true;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                cc0 cc0Var = (cc0) obj;
                cc0Var.getClass();
                if (motionEvent.getAction() == 1) {
                    long currentTimeMillis = System.currentTimeMillis() - cc0Var.o;
                    if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                        cc0Var.m = false;
                    }
                    cc0Var.u();
                    cc0Var.m = true;
                    cc0Var.o = System.currentTimeMillis();
                    break;
                }
                break;
            case 1:
                qj1 qj1Var = (qj1) obj;
                xk1.A(qj1Var, "this$0");
                if (qj1Var.f491a.isEnabled()) {
                    if (motionEvent.getAction() != 0 || (((popupWindow = qj1Var.k) == null || !popupWindow.isShowing()) && motionEvent.getEventTime() - qj1Var.m >= 200)) {
                        z = false;
                    } else {
                        PopupWindow popupWindow2 = qj1Var.k;
                        if (popupWindow2 != null) {
                            popupWindow2.dismiss();
                        }
                    }
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                do0 do0Var = (do0) obj;
                ex0[] ex0VarArr = do0.X0;
                xk1.A(do0Var, "this$0");
                int action = motionEvent.getAction();
                gu1 gu1Var = do0Var.D0;
                if (action != 1) {
                    ((OverScrollView) gu1Var.a(do0.X0[33])).requestDisallowInterceptTouchEvent(true);
                    break;
                } else {
                    ((OverScrollView) gu1Var.a(do0.X0[33])).requestDisallowInterceptTouchEvent(false);
                    break;
                }
            default:
                xj0 xj0Var = (xj0) obj;
                xk1.A(xj0Var, "this$0");
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                Rect rect = new Rect();
                xj0Var.b.findViewById(R.id.view_main).getGlobalVisibleRect(rect);
                if (!rect.contains(x, y)) {
                    xj0Var.a();
                    break;
                }
                break;
        }
        return false;
    }
}
