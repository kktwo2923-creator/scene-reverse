package a;

import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class qn0 extends om1 implements wr0 {
    public final /* synthetic */ do0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn0(do0 do0Var, kz kzVar) {
        super(1, kzVar);
        this.g = do0Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = do0.X0;
        this.g.getClass();
        f30 f30Var = f30.f142a;
        f30.m("sync\necho 3 > /proc/sys/vm/drop_caches\necho 1 > /proc/sys/vm/compact_memory");
        fq fqVar = Scene.e;
        nv1.X(R.string.home_cache_cleared, 0);
        return ur1.f627a;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        qn0 qn0Var = new qn0(this.g, (kz) obj);
        ur1 ur1Var = ur1.f627a;
        qn0Var.e(ur1Var);
        return ur1Var;
    }
}
