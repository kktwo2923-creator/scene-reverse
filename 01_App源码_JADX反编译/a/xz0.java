package a;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.CheckBox;
import android.widget.ListView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final /* synthetic */ class xz0 implements View.OnTouchListener {
    public final /* synthetic */ lr0 c;
    public final /* synthetic */ ListView d;
    public final /* synthetic */ int e;
    public final /* synthetic */ zc1 f;
    public final /* synthetic */ int g = R.id.select_state;
    public final /* synthetic */ zc1 h;
    public final /* synthetic */ cd1 i;
    public final /* synthetic */ as0 j;

    public /* synthetic */ xz0(lr0 lr0Var, ListView listView, int i, zc1 zc1Var, zc1 zc1Var2, cd1 cd1Var, as0 as0Var) {
        this.c = lr0Var;
        this.d = listView;
        this.e = i;
        this.f = zc1Var;
        this.h = zc1Var2;
        this.i = cd1Var;
        this.j = as0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.e;
        int i2 = this.g;
        lr0 lr0Var = this.c;
        xk1.A(lr0Var, "$enabled");
        ListView listView = this.d;
        xk1.A(listView, "$listView");
        zc1 zc1Var = this.f;
        xk1.A(zc1Var, "$dragging");
        zc1 zc1Var2 = this.h;
        xk1.A(zc1Var2, "$dragTargetState");
        cd1 cd1Var = this.i;
        xk1.A(cd1Var, "$lastAdapterPosition");
        as0 as0Var = this.j;
        xk1.A(as0Var, "$onChecked");
        if (!((Boolean) lr0Var.b()).booleanValue()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return false;
                    }
                } else {
                    if (!zc1Var.c) {
                        return false;
                    }
                    int pointToPosition = listView.pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
                    if (pointToPosition != -1) {
                        q30.e(i, cd1Var, listView, i2, zc1Var2, as0Var, pointToPosition);
                    }
                }
            }
            if (!zc1Var.c) {
                return false;
            }
            zc1Var.c = false;
            cd1Var.c = -1;
        } else {
            int pointToPosition2 = listView.pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (pointToPosition2 == -1 || pointToPosition2 < i) {
                zc1Var.c = false;
                return false;
            }
            int firstVisiblePosition = pointToPosition2 - listView.getFirstVisiblePosition();
            if (firstVisiblePosition < 0 || firstVisiblePosition >= listView.getChildCount()) {
                zc1Var.c = false;
                return false;
            }
            View childAt = listView.getChildAt(firstVisiblePosition);
            CheckBox checkBox = childAt != null ? (CheckBox) childAt.findViewById(i2) : null;
            if (checkBox == null || checkBox.getVisibility() != 0) {
                zc1Var.c = false;
                return false;
            }
            float left = checkBox.getLeft() + childAt.getLeft();
            float right = checkBox.getRight() + childAt.getLeft();
            float x = motionEvent.getX();
            if (left > x || x > right) {
                zc1Var.c = false;
                return false;
            }
            zc1Var.c = true;
            zc1Var2.c = !checkBox.isChecked();
            cd1Var.c = -1;
            q30.e(i, cd1Var, listView, i2, zc1Var2, as0Var, pointToPosition2);
            ViewParent parent = listView.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        return true;
    }
}
