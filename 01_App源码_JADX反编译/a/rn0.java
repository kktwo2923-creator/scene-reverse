package a;

import com.omarea.Scene;

/* loaded from: classes.dex */
public final class rn0 extends om1 implements wr0 {
    public int g;
    public final /* synthetic */ do0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn0(do0 do0Var, kz kzVar) {
        super(1, kzVar);
        this.h = do0Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            ex0[] ex0VarArr = do0.X0;
            do0 do0Var = this.h;
            do0Var.getClass();
            obj = q30.L1(za0.f763a, new nn0(do0Var, 1, null), this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        fq fqVar = Scene.e;
        nv1.Y((String) obj, 0);
        return ur1.f627a;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        return new rn0(this.h, (kz) obj).e(ur1.f627a);
    }
}
