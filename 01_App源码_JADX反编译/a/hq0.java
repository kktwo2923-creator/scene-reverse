package a;

import com.omarea.Scene;
import com.omarea.model.AccountPointsResponse;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class hq0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ zq0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq0(zq0 zq0Var, String str, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = zq0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hq0(this.i, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            fq fqVar = Scene.e;
            AccountPointsResponse accountPointsResponse = (AccountPointsResponse) new ji1(nv1.u()).m(this.h).get(10L, TimeUnit.SECONDS);
            y01 y01Var = a11.f10a;
            gq0 gq0Var = new gq0(this.i, accountPointsResponse, null);
            this.g = 1;
            if (q30.L1(y01Var, gq0Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((hq0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
