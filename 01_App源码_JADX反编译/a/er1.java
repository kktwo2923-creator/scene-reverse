package a;

import com.omarea.ui.TreemapView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class er1 extends om1 implements as0 {
    public final /* synthetic */ TreemapView g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ br1 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er1(TreemapView treemapView, ArrayList arrayList, br1 br1Var, int i, boolean z, kz kzVar) {
        super(2, kzVar);
        this.g = treemapView;
        this.h = arrayList;
        this.i = br1Var;
        this.j = i;
        this.k = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new er1(this.g, this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        TreemapView treemapView = this.g;
        treemapView.h = false;
        br1 br1Var = this.i;
        ArrayList arrayList = this.h;
        if (arrayList != null) {
            br1Var.b = 0L;
            br1Var.c = arrayList;
        }
        if (this.j == treemapView.i && this.k && arrayList != null && !arrayList.isEmpty()) {
            treemapView.f.add(br1Var);
            treemapView.i++;
            wr0 onPathChange = treemapView.getOnPathChange();
            if (onPathChange != null) {
                onPathChange.i(treemapView.getCurrentPath());
            }
        }
        treemapView.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        er1 er1Var = (er1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        er1Var.e(ur1Var);
        return ur1Var;
    }
}
