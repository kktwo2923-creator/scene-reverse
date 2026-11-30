package a;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class s80 implements View.OnTouchListener {
    public final /* synthetic */ View c;
    public final /* synthetic */ u80 d;

    public s80(u80 u80Var, View view) {
        this.c = view;
        this.d = u80Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getAction() != 1) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Rect rect = new Rect();
        this.c.getGlobalVisibleRect(rect);
        if (!rect.contains(x, y)) {
            u80 u80Var = this.d;
            if (u80Var.d) {
                u80Var.a();
            }
        }
        return true;
    }
}
