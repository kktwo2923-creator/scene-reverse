package a;

import java.util.List;

/* loaded from: classes.dex */
public final class n70 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ a80 h;
    public final /* synthetic */ List i;
    public final /* synthetic */ String j;
    public final /* synthetic */ ed1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n70(a80 a80Var, List list, String str, ed1 ed1Var, kz kzVar) {
        super(2, kzVar);
        this.h = a80Var;
        this.i = list;
        this.j = str;
        this.k = ed1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new n70(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Object a2;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            a2 = a80.a(this.h, this.i, this.j, this);
            if (a2 == m00Var) {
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
            a2 = obj;
        }
        f70 f70Var = (f70) a2;
        zc1 zc1Var = new zc1();
        a80 a80Var = this.h;
        String str = this.j;
        ed1 ed1Var = this.k;
        m70 m70Var = new m70(f70Var, zc1Var, a80Var, str, ed1Var);
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        k70 k70Var = new k70(f70Var, ed1Var, a80Var, m70Var, zc1Var, null);
        this.g = 2;
        if (q30.L1(y01Var, k70Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((n70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
