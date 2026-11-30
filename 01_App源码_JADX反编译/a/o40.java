package a;

import android.transition.Transition;

/* loaded from: classes.dex */
public final class o40 extends kn {
    public final Object c;
    public final boolean d;
    public final Object e;

    public o40(kl1 kl1Var, iu iuVar, boolean z, boolean z2) {
        super(kl1Var, iuVar);
        Object obj;
        Object obj2;
        int i = kl1Var.f319a;
        tm0 tm0Var = kl1Var.c;
        if (i == 2) {
            if (z) {
                obj2 = tm0Var.i();
            } else {
                tm0Var.getClass();
                obj2 = null;
            }
            this.c = obj2;
            if (z) {
                tm0Var.getClass();
            } else {
                tm0Var.getClass();
            }
            this.d = true;
        } else {
            if (z) {
                obj = tm0Var.k();
            } else {
                tm0Var.getClass();
                obj = null;
            }
            this.c = obj;
            this.d = true;
        }
        if (!z2) {
            this.e = null;
        } else if (z) {
            this.e = tm0Var.l();
        } else {
            tm0Var.getClass();
            this.e = null;
        }
    }

    public final bq0 h(Object obj) {
        if (obj == null) {
            return null;
        }
        zp0 zp0Var = up0.f624a;
        if (obj instanceof Transition) {
            return zp0Var;
        }
        bq0 bq0Var = up0.b;
        if (bq0Var != null && bq0Var.e(obj)) {
            return bq0Var;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + ((kl1) this.f322a).c + " is not a valid framework Transition or AndroidX Transition");
    }
}
