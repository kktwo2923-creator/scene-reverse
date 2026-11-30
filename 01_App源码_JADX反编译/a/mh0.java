package a;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* loaded from: classes.dex */
public final class mh0 implements View.OnTouchListener {
    public boolean c;
    public float d;
    public float e;
    public float f;
    public float g;
    public final Rect h = new Rect();
    public final /* synthetic */ WindowManager.LayoutParams i;
    public final /* synthetic */ SharedPreferences j;

    public mh0(WindowManager.LayoutParams layoutParams, SharedPreferences sharedPreferences) {
        this.i = layoutParams;
        this.j = sharedPreferences;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            Rect rect = this.h;
            if (action != 0) {
                WindowManager.LayoutParams layoutParams = this.i;
                if (action == 1) {
                    this.c = false;
                    if (Math.abs(motionEvent.getRawX() - this.f) > 15.0f || Math.abs(motionEvent.getRawY() - this.g) > 15.0f) {
                        this.j.edit().putInt("basic_x", layoutParams.x).putInt("basic_y", layoutParams.y).apply();
                        return true;
                    }
                } else if (action != 2) {
                    if (action == 3 || action == 4) {
                        this.c = false;
                    }
                } else if (this.c) {
                    layoutParams.x = (int) ((motionEvent.getRawX() - this.d) - rect.left);
                    layoutParams.y = (int) ((motionEvent.getRawY() - this.e) - rect.top);
                    WindowManager windowManager = rh0.C;
                    xk1.x(windowManager);
                    windowManager.updateViewLayout(view, layoutParams);
                }
            } else {
                if (view != null) {
                    view.getWindowVisibleDisplayFrame(rect);
                }
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = motionEvent.getRawX();
                this.g = motionEvent.getRawY();
                this.c = true;
            }
        }
        return false;
    }
}
