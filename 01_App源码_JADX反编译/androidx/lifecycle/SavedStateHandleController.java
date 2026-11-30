package androidx.lifecycle;

import a.cg1;
import a.dy0;
import a.fy0;
import a.jy0;
import a.ly0;
import a.uf1;
import a.xk1;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements jy0 {
    public final String c;
    public final uf1 d;
    public boolean e;

    public SavedStateHandleController(String str, uf1 uf1Var) {
        this.c = str;
        this.d = uf1Var;
    }

    public final void b(fy0 fy0Var, cg1 cg1Var) {
        xk1.A(cg1Var, "registry");
        xk1.A(fy0Var, "lifecycle");
        if (!(!this.e)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.e = true;
        fy0Var.a(this);
        cg1Var.c(this.c, this.d.e);
    }

    @Override // a.jy0
    public final void c(ly0 ly0Var, dy0 dy0Var) {
        if (dy0Var == dy0.ON_DESTROY) {
            this.e = false;
            ly0Var.getLifecycle().b(this);
        }
    }
}
