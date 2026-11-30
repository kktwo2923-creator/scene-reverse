package a;

/* loaded from: classes.dex */
public final class xt0 extends ew1 {
    @Override // a.x40
    public final void a(x40 x40Var) {
        z40 z40Var = this.h;
        if (z40Var.c && !z40Var.j) {
            z40Var.d((int) ((((z40) z40Var.l.get(0)).g * ((wt0) this.b).d0) + 0.5f));
        }
    }

    @Override // a.ew1
    public final void d() {
        py pyVar = this.b;
        wt0 wt0Var = (wt0) pyVar;
        int i = wt0Var.e0;
        int i2 = wt0Var.f0;
        int i3 = wt0Var.h0;
        z40 z40Var = this.h;
        if (i3 == 1) {
            if (i != -1) {
                z40Var.l.add(pyVar.I.d.h);
                this.b.I.d.h.k.add(z40Var);
                z40Var.f = i;
            } else if (i2 != -1) {
                z40Var.l.add(pyVar.I.d.i);
                this.b.I.d.i.k.add(z40Var);
                z40Var.f = -i2;
            } else {
                z40Var.b = true;
                z40Var.l.add(pyVar.I.d.i);
                this.b.I.d.i.k.add(z40Var);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            z40Var.l.add(pyVar.I.e.h);
            this.b.I.e.h.k.add(z40Var);
            z40Var.f = i;
        } else if (i2 != -1) {
            z40Var.l.add(pyVar.I.e.i);
            this.b.I.e.i.k.add(z40Var);
            z40Var.f = -i2;
        } else {
            z40Var.b = true;
            z40Var.l.add(pyVar.I.e.i);
            this.b.I.e.i.k.add(z40Var);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // a.ew1
    public final void e() {
        py pyVar = this.b;
        int i = ((wt0) pyVar).h0;
        z40 z40Var = this.h;
        if (i == 1) {
            pyVar.N = z40Var.g;
        } else {
            pyVar.O = z40Var.g;
        }
    }

    @Override // a.ew1
    public final void f() {
        this.h.c();
    }

    @Override // a.ew1
    public final boolean k() {
        return false;
    }

    public final void m(z40 z40Var) {
        z40 z40Var2 = this.h;
        z40Var2.k.add(z40Var);
        z40Var.l.add(z40Var2);
    }
}
