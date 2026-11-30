package a;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public abstract class ou1 extends pz {

    /* renamed from: a, reason: collision with root package name */
    public pu1 f448a;
    public int b = 0;

    public ou1() {
    }

    public ou1(int i) {
    }

    @Override // a.pz
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        t(coordinatorLayout, view, i);
        if (this.f448a == null) {
            this.f448a = new pu1(view);
        }
        pu1 pu1Var = this.f448a;
        View view2 = pu1Var.f474a;
        pu1Var.b = view2.getTop();
        pu1Var.c = view2.getLeft();
        this.f448a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        pu1 pu1Var2 = this.f448a;
        if (pu1Var2.d != i2) {
            pu1Var2.d = i2;
            pu1Var2.a();
        }
        this.b = 0;
        return true;
    }

    public final int s() {
        pu1 pu1Var = this.f448a;
        if (pu1Var != null) {
            return pu1Var.d;
        }
        return 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.r(view, i);
    }
}
