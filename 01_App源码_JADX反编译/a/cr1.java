package a;

import com.omarea.ui.TreemapView;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class cr1 extends om1 implements as0 {
    public final /* synthetic */ TreemapView g;
    public final /* synthetic */ br1 h;
    public final /* synthetic */ zq1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr1(TreemapView treemapView, br1 br1Var, zq1 zq1Var, kz kzVar) {
        super(2, kzVar);
        this.g = treemapView;
        this.h = br1Var;
        this.i = zq1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new cr1(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        TreemapView treemapView = this.g;
        HashSet hashSet = treemapView.G;
        br1 br1Var = this.h;
        hashSet.remove(br1Var);
        zq1 zq1Var = this.i;
        if (zq1Var != null) {
            treemapView.E.put(br1Var, zq1Var);
        } else {
            treemapView.F.add(br1Var);
        }
        treemapView.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        cr1 cr1Var = (cr1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        cr1Var.e(ur1Var);
        return ur1Var;
    }
}
