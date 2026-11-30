package androidx.activity;

import a.a61;
import a.dy0;
import a.e61;
import a.eu;
import a.fy0;
import a.jy0;
import a.kt;
import a.ly0;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements jy0, eu {
    public final fy0 c;
    public final a61 d;
    public e61 e;
    public final /* synthetic */ a f;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(a aVar, fy0 fy0Var, a61 a61Var) {
        this.f = aVar;
        this.c = fy0Var;
        this.d = a61Var;
        fy0Var.a(this);
    }

    @Override // a.jy0
    public final void c(ly0 ly0Var, dy0 dy0Var) {
        if (dy0Var != dy0.ON_START) {
            if (dy0Var != dy0.ON_STOP) {
                if (dy0Var == dy0.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                e61 e61Var = this.e;
                if (e61Var != null) {
                    e61Var.cancel();
                    return;
                }
                return;
            }
        }
        a aVar = this.f;
        ArrayDeque arrayDeque = aVar.b;
        a61 a61Var = this.d;
        arrayDeque.add(a61Var);
        e61 e61Var2 = new e61(aVar, a61Var);
        a61Var.b.add(e61Var2);
        if (kt.a()) {
            aVar.c();
            a61Var.c = aVar.c;
        }
        this.e = e61Var2;
    }

    @Override // a.eu
    public final void cancel() {
        this.c.b(this);
        this.d.b.remove(this);
        e61 e61Var = this.e;
        if (e61Var != null) {
            e61Var.cancel();
            this.e = null;
        }
    }
}
