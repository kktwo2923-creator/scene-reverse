package a;

import android.view.View;

/* loaded from: classes.dex */
public final class ai0 extends om1 implements as0 {
    public final /* synthetic */ gi0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai0(gi0 gi0Var, kz kzVar) {
        super(2, kzVar);
        this.g = gi0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ai0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        View view = this.g.r;
        if (view != null) {
            view.setVisibility(8);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ai0 ai0Var = (ai0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ai0Var.e(ur1Var);
        return ur1Var;
    }
}
