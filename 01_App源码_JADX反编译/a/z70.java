package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z70 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ String i;
    public final /* synthetic */ v80 j;
    public final /* synthetic */ a80 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z70(v80 v80Var, a80 a80Var, String str, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.h = arrayList;
        this.i = str;
        this.j = v80Var;
        this.k = a80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        ArrayList arrayList = this.h;
        return new z70(this.j, this.k, this.i, arrayList, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            obj = mz.g.Z(this.h, this.i, null, this);
            if (obj == m00Var) {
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
        boolean booleanValue = ((Boolean) obj).booleanValue();
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        y70 y70Var = new y70(this.j, this.k, booleanValue, null);
        this.g = 2;
        if (q30.L1(y01Var, y70Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((z70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
