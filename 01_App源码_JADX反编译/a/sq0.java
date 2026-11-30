package a;

import com.omarea.Scene;
import com.omarea.model.AccountPointsResponse;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class sq0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ zq0 i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq0(String str, zq0 zq0Var, String str2, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = zq0Var;
        this.j = str2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new sq0(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        zq0 zq0Var = this.i;
        try {
        } catch (Exception unused) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            rq0 rq0Var = new rq0(zq0Var, this.j, null);
            this.g = 2;
            if (q30.L1(y01Var, rq0Var, this) == m00Var) {
                return m00Var;
            }
        }
        if (i == 0) {
            xk1.B1(obj);
            fq fqVar = Scene.e;
            AccountPointsResponse accountPointsResponse = (AccountPointsResponse) new ji1(nv1.u()).m(this.h).get(10L, TimeUnit.SECONDS);
            y01 y01Var2 = a11.f10a;
            qq0 qq0Var = new qq0(zq0Var, accountPointsResponse, null);
            this.g = 1;
            if (q30.L1(y01Var2, qq0Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((sq0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
