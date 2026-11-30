package a;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class s11 extends LinearLayoutManager {
    public final /* synthetic */ int G;
    public final /* synthetic */ v11 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s11(v11 v11Var, int i, int i2) {
        super(i);
        this.H = v11Var;
        this.G = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void J0(RecyclerView recyclerView, int i) {
        u61 u61Var = new u61(this, recyclerView.getContext(), 2);
        u61Var.f696a = i;
        K0(u61Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void M0(rc1 rc1Var, int[] iArr) {
        int i = this.G;
        v11 v11Var = this.H;
        if (i == 0) {
            iArr[0] = v11Var.d0.getWidth();
            iArr[1] = v11Var.d0.getWidth();
        } else {
            iArr[0] = v11Var.d0.getHeight();
            iArr[1] = v11Var.d0.getHeight();
        }
    }
}
