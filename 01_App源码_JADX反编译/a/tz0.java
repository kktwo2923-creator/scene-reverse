package a;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class tz0 implements View.OnTouchListener {
    public final /* synthetic */ uz0 c;

    public tz0(uz0 uz0Var) {
        this.c = uz0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        xn xnVar;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        uz0 uz0Var = this.c;
        if (action == 0 && (xnVar = uz0Var.B) != null && xnVar.isShowing() && x >= 0 && x < uz0Var.B.getWidth() && y >= 0 && y < uz0Var.B.getHeight()) {
            uz0Var.x.postDelayed(uz0Var.t, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        uz0Var.x.removeCallbacks(uz0Var.t);
        return false;
    }
}
