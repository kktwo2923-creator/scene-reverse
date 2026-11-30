package a;

import android.app.Dialog;
import android.view.View;

/* loaded from: classes.dex */
public final class j80 extends q30 {
    public final /* synthetic */ q30 V;
    public final /* synthetic */ k80 W;

    public j80(k80 k80Var, qm0 qm0Var) {
        this.W = k80Var;
        this.V = qm0Var;
    }

    @Override // a.q30
    public final View V0(int i) {
        q30 q30Var = this.V;
        if (q30Var.W0()) {
            return q30Var.V0(i);
        }
        Dialog dialog = this.W.h0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // a.q30
    public final boolean W0() {
        return this.V.W0() || this.W.l0;
    }
}
