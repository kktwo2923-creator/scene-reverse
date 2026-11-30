package a;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h9 extends om1 implements as0 {
    public final /* synthetic */ ArrayList g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.g = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new h9(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        for (mj1 mj1Var : this.g) {
            Object obj2 = mj1Var.e;
            xk1.y(obj2, "null cannot be cast to non-null type android.view.View");
            ((View) obj2).setVisibility(mj1Var.d ? 0 : 8);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        h9 h9Var = (h9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        h9Var.e(ur1Var);
        return ur1Var;
    }
}
