package a;

import android.content.Context;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class g2 extends g31 {
    public final /* synthetic */ int m = 0;
    public final /* synthetic */ l2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(l2 l2Var, Context context, cm1 cm1Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, cm1Var, false);
        this.n = l2Var;
        if (!cm1Var.A.f()) {
            View view2 = l2Var.k;
            this.f = view2 == null ? (View) l2Var.j : view2;
        }
        ux0 ux0Var = l2Var.y;
        this.i = ux0Var;
        d31 d31Var = this.j;
        if (d31Var != null) {
            d31Var.e(ux0Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(l2 l2Var, Context context, o21 o21Var, k2 k2Var) {
        super(R.attr.actionOverflowMenuStyle, 0, context, k2Var, o21Var, true);
        this.n = l2Var;
        this.g = 8388613;
        ux0 ux0Var = l2Var.y;
        this.i = ux0Var;
        d31 d31Var = this.j;
        if (d31Var != null) {
            d31Var.e(ux0Var);
        }
    }

    @Override // a.g31
    public final void c() {
        int i = this.m;
        l2 l2Var = this.n;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                l2Var.v = null;
                super.c();
                break;
            default:
                o21 o21Var = l2Var.e;
                if (o21Var != null) {
                    o21Var.c(true);
                }
                l2Var.u = null;
                super.c();
                break;
        }
    }
}
