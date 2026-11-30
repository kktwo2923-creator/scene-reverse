package a;

import android.view.View;

/* loaded from: classes.dex */
public final class qm0 extends q30 {
    public final /* synthetic */ tm0 V;

    public qm0(tm0 tm0Var) {
        this.V = tm0Var;
    }

    @Override // a.q30
    public final View V0(int i) {
        tm0 tm0Var = this.V;
        View view = tm0Var.H;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + tm0Var + " does not have a view");
    }

    @Override // a.q30
    public final boolean W0() {
        return this.V.H != null;
    }
}
