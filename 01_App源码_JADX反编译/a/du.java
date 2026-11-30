package a;

import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class du extends xk1 {
    public final Typeface E;
    public final of F;
    public boolean G;

    public du(of ofVar, Typeface typeface) {
        this.E = typeface;
        this.F = ofVar;
    }

    @Override // a.xk1
    public final void O0(int i) {
        if (this.G) {
            return;
        }
        tw twVar = (tw) this.F.c;
        if (twVar.j(this.E)) {
            twVar.h(false);
        }
    }

    @Override // a.xk1
    public final void Q0(Typeface typeface, boolean z) {
        if (this.G) {
            return;
        }
        tw twVar = (tw) this.F.c;
        if (twVar.j(typeface)) {
            twVar.h(false);
        }
    }
}
