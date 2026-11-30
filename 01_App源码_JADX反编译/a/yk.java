package a;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class yk extends om1 implements as0 {
    public final /* synthetic */ al g;
    public final /* synthetic */ ff1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(ff1 ff1Var, al alVar, kz kzVar) {
        super(2, kzVar);
        this.g = alVar;
        this.h = ff1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new yk(this.h, this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        al alVar = this.g;
        alVar.f();
        ta1 ta1Var = alVar.o;
        xk1.x(ta1Var);
        ta1Var.a();
        wr0 wr0Var = alVar.r;
        ff1 ff1Var = this.h;
        if (wr0Var != null) {
            wr0Var.i(ff1Var);
        }
        RecyclerView recyclerView = alVar.w;
        if (recyclerView != null) {
            androidx.recyclerview.widget.a layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                recyclerView.post(new yc0(alVar, ff1Var, linearLayoutManager, 5));
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        yk ykVar = (yk) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ykVar.e(ur1Var);
        return ur1Var;
    }
}
