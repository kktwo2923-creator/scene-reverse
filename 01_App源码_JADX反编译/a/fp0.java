package a;

import android.content.Context;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class fp0 extends om1 implements as0 {
    public final /* synthetic */ pp0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp0(pp0 pp0Var, kz kzVar) {
        super(2, kzVar);
        this.g = pp0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fp0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        pp0 pp0Var = this.g;
        Context M = pp0Var.M();
        String m = pp0Var.m(R.string.source_reboot);
        xk1.z(m, "getString(R.string.source_reboot)");
        return nv1.j(M, m, "", new xo0(pp0Var, 5), null);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((fp0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
