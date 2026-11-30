package a;

import android.view.View;

/* loaded from: classes.dex */
public final class lj0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ rs i;
    public final /* synthetic */ View j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj0(boolean z, rs rsVar, View view, kz kzVar) {
        super(2, kzVar);
        this.h = z;
        this.i = rsVar;
        this.j = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new lj0(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            rs rsVar = this.i;
            boolean z = this.h;
            rsVar.getClass();
            if (!(z ? rs.h() : rs.i())) {
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                kj0 kj0Var = new kj0(this.j, z, null);
                this.g = 1;
                if (q30.L1(y01Var, kj0Var, this) == m00Var) {
                    return m00Var;
                }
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
        return ((lj0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
