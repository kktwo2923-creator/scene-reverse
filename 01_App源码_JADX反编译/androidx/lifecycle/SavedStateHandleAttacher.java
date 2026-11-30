package androidx.lifecycle;

import a.dy0;
import a.jy0;
import a.ly0;
import a.xf1;

/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements jy0 {
    public final xf1 c;

    public SavedStateHandleAttacher(xf1 xf1Var) {
        this.c = xf1Var;
    }

    @Override // a.jy0
    public final void c(ly0 ly0Var, dy0 dy0Var) {
        if (dy0Var == dy0.ON_CREATE) {
            ly0Var.getLifecycle().b(this);
            this.c.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + dy0Var).toString());
        }
    }
}
