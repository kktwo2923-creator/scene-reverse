package a;

import android.app.Activity;
import android.view.View;

/* loaded from: classes.dex */
public final class ea0 extends om1 implements as0 {
    public final /* synthetic */ w31 g;
    public final /* synthetic */ View h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea0(w31 w31Var, View view, kz kzVar) {
        super(2, kzVar);
        this.g = w31Var;
        this.h = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ea0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        Activity activity = (Activity) this.g.d;
        View view = this.h;
        xk1.z(view, "view");
        nv1.m(activity, view, true);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ea0 ea0Var = (ea0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ea0Var.e(ur1Var);
        return ur1Var;
    }
}
