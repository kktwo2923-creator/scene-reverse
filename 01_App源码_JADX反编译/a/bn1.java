package a;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;

/* loaded from: classes.dex */
public final class bn1 extends t61 {
    public final oo0 c;
    public gr d = null;
    public tm0 e = null;
    public boolean f;
    public final /* synthetic */ cn1 g;

    public bn1(cn1 cn1Var, oo0 oo0Var) {
        this.g = cn1Var;
        this.c = oo0Var;
    }

    @Override // a.t61
    public final void a(ViewGroup viewGroup, Object obj) {
        tm0 tm0Var = (tm0) obj;
        if (this.d == null) {
            oo0 oo0Var = this.c;
            oo0Var.getClass();
            this.d = new gr(oo0Var);
        }
        gr grVar = this.d;
        grVar.getClass();
        oo0 oo0Var2 = tm0Var.u;
        if (oo0Var2 != null && oo0Var2 != grVar.p) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + tm0Var.toString() + " is already attached to a FragmentManager.");
        }
        grVar.b(new sp0(6, tm0Var));
        if (tm0Var.equals(this.e)) {
            this.e = null;
        }
    }

    @Override // a.t61
    public final void b() {
        gr grVar = this.d;
        if (grVar != null) {
            if (!this.f) {
                try {
                    this.f = true;
                    if (grVar.g) {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                    oo0 oo0Var = grVar.p;
                    if (oo0Var.q != null && !oo0Var.D) {
                        oo0Var.t(true);
                        grVar.a(oo0Var.F, oo0Var.G);
                        oo0Var.b = true;
                        try {
                            oo0Var.L(oo0Var.F, oo0Var.G);
                            oo0Var.d();
                            oo0Var.V();
                            oo0Var.q();
                            oo0Var.c.b.values().removeAll(Collections.singleton(null));
                        } catch (Throwable th) {
                            oo0Var.d();
                            throw th;
                        }
                    }
                } finally {
                    this.f = false;
                }
            }
            this.d = null;
        }
    }

    @Override // a.t61
    public final int c() {
        return this.g.d.size();
    }

    @Override // a.t61
    public final CharSequence d() {
        return "";
    }

    @Override // a.t61
    public final Object e(ViewGroup viewGroup, int i) {
        gr grVar = this.d;
        oo0 oo0Var = this.c;
        if (grVar == null) {
            oo0Var.getClass();
            this.d = new gr(oo0Var);
        }
        long j = i;
        tm0 x = oo0Var.x("android:switcher:" + viewGroup.getId() + ":" + j);
        if (x != null) {
            gr grVar2 = this.d;
            grVar2.getClass();
            grVar2.b(new sp0(7, x));
        } else {
            Object obj = this.g.d.get(i);
            xk1.z(obj, "fragments.get(position)");
            x = (tm0) obj;
            this.d.e(viewGroup.getId(), x, "android:switcher:" + viewGroup.getId() + ":" + j, 1);
        }
        if (x != this.e) {
            if (x.E) {
                x.E = false;
            }
            x.R(false);
        }
        return x;
    }

    @Override // a.t61
    public final boolean f(View view, Object obj) {
        return ((tm0) obj).H == view;
    }

    @Override // a.t61
    public final /* bridge */ /* synthetic */ void g() {
    }

    @Override // a.t61
    public final /* bridge */ /* synthetic */ void h() {
    }

    @Override // a.t61
    public final void i(Object obj) {
        tm0 tm0Var = (tm0) obj;
        tm0 tm0Var2 = this.e;
        if (tm0Var != tm0Var2) {
            if (tm0Var2 != null) {
                if (tm0Var2.E) {
                    tm0Var2.E = false;
                }
                tm0Var2.R(false);
            }
            if (!tm0Var.E) {
                tm0Var.E = true;
            }
            tm0Var.R(true);
            this.e = tm0Var;
        }
    }

    @Override // a.t61
    public final void j(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
