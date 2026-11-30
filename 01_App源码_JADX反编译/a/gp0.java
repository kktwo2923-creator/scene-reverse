package a;

import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class gp0 extends om1 implements as0 {
    public final /* synthetic */ pp0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.g = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new gp0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        pp0 pp0Var = this.g;
        xm0 L = pp0Var.L();
        String m = pp0Var.m(R.string.schedule_unsupported);
        xk1.z(m, "getString(R.string.schedule_unsupported)");
        return nv1.H(L, m, null);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((gp0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
