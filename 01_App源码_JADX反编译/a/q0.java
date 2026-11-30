package a;

import com.omarea.Scene;

/* loaded from: classes.dex */
public final class q0 extends om1 implements as0 {
    public int g;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new q0(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (q30.I(5000L, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        f30 f30Var = f30.f142a;
        if (!xk1.g(f30.u(), "basic")) {
            fq fqVar = Scene.e;
            nv1.Y("daemon层窗口监测和无障碍服务，建议只开启其中一个", 1);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((q0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
