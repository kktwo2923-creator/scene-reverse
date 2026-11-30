package a;

import android.view.View;

/* loaded from: classes.dex */
public final class ap0 extends om1 implements as0 {
    public final /* synthetic */ View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap0(View view, kz kzVar) {
        super(2, kzVar);
        this.g = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ap0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.setVisibility(8);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ap0 ap0Var = (ap0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ap0Var.e(ur1Var);
        return ur1Var;
    }
}
