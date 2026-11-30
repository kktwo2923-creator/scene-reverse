package a;

import android.os.Bundle;
import androidx.savedstate.Recreator;
import java.util.Map;

/* loaded from: classes.dex */
public final class dg1 {

    /* renamed from: a, reason: collision with root package name */
    public final eg1 f106a;
    public final cg1 b = new cg1();
    public boolean c;

    public dg1(eg1 eg1Var) {
        this.f106a = eg1Var;
    }

    public final void a() {
        eg1 eg1Var = this.f106a;
        fy0 lifecycle = eg1Var.getLifecycle();
        if (((androidx.lifecycle.a) lifecycle).d != ey0.d) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.a(new Recreator(eg1Var));
        final cg1 cg1Var = this.b;
        cg1Var.getClass();
        if (!(!cg1Var.b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        lifecycle.a(new jy0() { // from class: a.zf1
            @Override // a.jy0
            public final void c(ly0 ly0Var, dy0 dy0Var) {
                cg1 cg1Var2 = cg1.this;
                xk1.A(cg1Var2, "this$0");
                if (dy0Var == dy0.ON_START) {
                    cg1Var2.f = true;
                } else if (dy0Var == dy0.ON_STOP) {
                    cg1Var2.f = false;
                }
            }
        });
        cg1Var.b = true;
        this.c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.c) {
            a();
        }
        androidx.lifecycle.a aVar = (androidx.lifecycle.a) this.f106a.getLifecycle();
        if (!(!(aVar.d.compareTo(ey0.f) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + aVar.d).toString());
        }
        cg1 cg1Var = this.b;
        if (!cg1Var.b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!cg1Var.d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        cg1Var.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        cg1Var.d = true;
    }

    public final void c(Bundle bundle) {
        xk1.A(bundle, "outBundle");
        cg1 cg1Var = this.b;
        cg1Var.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = cg1Var.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        sf1 sf1Var = cg1Var.f76a;
        sf1Var.getClass();
        pf1 pf1Var = new pf1(sf1Var);
        sf1Var.e.put(pf1Var, Boolean.FALSE);
        while (pf1Var.hasNext()) {
            Map.Entry entry = (Map.Entry) pf1Var.next();
            bundle2.putBundle((String) entry.getKey(), ((bg1) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
