package a;

import android.view.View;

/* loaded from: classes.dex */
public final class pj0 extends om1 implements as0 {
    public final /* synthetic */ View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj0(View view, kz kzVar) {
        super(2, kzVar);
        this.g = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pj0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        try {
            this.g.performHapticFeedback(1);
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pj0 pj0Var = (pj0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        pj0Var.e(ur1Var);
        return ur1Var;
    }
}
