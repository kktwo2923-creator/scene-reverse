package a;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class co1 implements fo1, z51 {
    @Override // a.z51
    public final lx1 u(View view, lx1 lx1Var) {
        int i = p5.c;
        xk1.A(view, "v");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), lx1Var.f364a.f(8).d);
        int i2 = Build.VERSION.SDK_INT;
        cx1 bx1Var = i2 >= 30 ? new bx1(lx1Var) : i2 >= 29 ? new ax1(lx1Var) : new yw1(lx1Var);
        bx1Var.c(8, lv0.e);
        return bx1Var.b();
    }
}
