package a;

import com.omarea.ui.TreemapView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fr1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ wr0 h;
    public final /* synthetic */ br1 i;
    public final /* synthetic */ TreemapView j;
    public final /* synthetic */ int k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(wr0 wr0Var, br1 br1Var, TreemapView treemapView, int i, boolean z, kz kzVar) {
        super(2, kzVar);
        this.h = wr0Var;
        this.i = br1Var;
        this.j = treemapView;
        this.k = i;
        this.l = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fr1(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ArrayList arrayList;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            try {
                arrayList = (ArrayList) this.h.i(this.i);
            } catch (Exception unused) {
                arrayList = null;
            }
            ArrayList arrayList2 = arrayList;
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            er1 er1Var = new er1(this.j, arrayList2, this.i, this.k, this.l, null);
            this.g = 1;
            if (q30.L1(y01Var, er1Var, this) == m00Var) {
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
        return ((fr1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
