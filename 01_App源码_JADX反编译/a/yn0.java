package a;

import com.omarea.Scene;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class yn0 extends om1 implements as0 {
    public final /* synthetic */ do0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn0(do0 do0Var, kz kzVar) {
        super(2, kzVar);
        this.g = do0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new yn0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        do0 do0Var = this.g;
        ArrayList g = do0Var.S0.g();
        fq fqVar = Scene.e;
        nv1.M(new zb(do0Var, 15, g));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        yn0 yn0Var = (yn0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        yn0Var.e(ur1Var);
        return ur1Var;
    }
}
