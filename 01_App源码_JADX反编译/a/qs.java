package a;

import android.app.Application;
import com.omarea.Scene;

/* loaded from: classes.dex */
public final class qs extends om1 implements as0 {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs(int i, kz kzVar) {
        super(2, kzVar);
        this.g = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qs(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        Application u = nv1.u();
        int i = this.g;
        synchronized (u) {
            f30 f30Var = f30.f142a;
            f30.M("charge-control", i + "000", null);
            rs.f = false;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        qs qsVar = (qs) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        qsVar.e(ur1Var);
        return ur1Var;
    }
}
