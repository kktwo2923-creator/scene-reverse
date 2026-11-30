package androidx.lifecycle;

import a.cg1;
import a.dy0;
import a.fy0;
import a.jy0;
import a.ly0;

/* loaded from: classes.dex */
public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements jy0 {
    public final /* synthetic */ fy0 c;
    public final /* synthetic */ cg1 d;

    public LegacySavedStateHandleController$tryToAddRecreator$1(fy0 fy0Var, cg1 cg1Var) {
        this.c = fy0Var;
        this.d = cg1Var;
    }

    @Override // a.jy0
    public final void c(ly0 ly0Var, dy0 dy0Var) {
        if (dy0Var == dy0.ON_START) {
            this.c.b(this);
            this.d.d();
        }
    }
}
