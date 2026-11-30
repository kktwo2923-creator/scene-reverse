package a;

import android.widget.ListView;
import com.omarea.Scene;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fn0 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ in0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn0(v80 v80Var, in0 in0Var, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = in0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fn0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        fc0 fc0Var = in0.f0;
        in0 in0Var = this.h;
        ListView U = in0Var.U();
        ArrayList T = in0Var.T();
        if (T != null) {
            fq fqVar = Scene.e;
            nv1.M(new yc0(in0Var, T, U, 28));
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        fn0 fn0Var = (fn0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        fn0Var.e(ur1Var);
        return ur1Var;
    }
}
