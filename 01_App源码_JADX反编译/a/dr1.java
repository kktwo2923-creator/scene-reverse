package a;

import com.omarea.ui.TreemapView;

/* loaded from: classes.dex */
public final class dr1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ wr0 h;
    public final /* synthetic */ br1 i;
    public final /* synthetic */ TreemapView j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr1(wr0 wr0Var, br1 br1Var, TreemapView treemapView, kz kzVar) {
        super(2, kzVar);
        this.h = wr0Var;
        this.i = br1Var;
        this.j = treemapView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new dr1(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        zq1 zq1Var;
        br1 br1Var = this.i;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            try {
                zq1Var = (zq1) this.h.i(br1Var);
            } catch (Exception unused) {
                zq1Var = null;
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            cr1 cr1Var = new cr1(this.j, br1Var, zq1Var, null);
            this.g = 1;
            if (q30.L1(y01Var, cr1Var, this) == m00Var) {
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
        return ((dr1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
