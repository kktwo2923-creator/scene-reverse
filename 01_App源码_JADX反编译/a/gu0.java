package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class gu0 extends ew1 {
    @Override // a.x40
    public final void a(x40 x40Var) {
        mr mrVar = (mr) this.b;
        int i = mrVar.f0;
        z40 z40Var = this.h;
        Iterator it = z40Var.l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((z40) it.next()).g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            z40Var.d(i3 + mrVar.h0);
        } else {
            z40Var.d(i2 + mrVar.h0);
        }
    }

    @Override // a.ew1
    public final void d() {
        py pyVar = this.b;
        if (pyVar instanceof mr) {
            z40 z40Var = this.h;
            z40Var.b = true;
            mr mrVar = (mr) pyVar;
            int i = mrVar.f0;
            boolean z = mrVar.g0;
            int i2 = 0;
            if (i == 0) {
                z40Var.e = 4;
                while (i2 < mrVar.e0) {
                    py pyVar2 = mrVar.d0[i2];
                    if (z || pyVar2.V != 8) {
                        z40 z40Var2 = pyVar2.d.h;
                        z40Var2.k.add(z40Var);
                        z40Var.l.add(z40Var2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                z40Var.e = 5;
                while (i2 < mrVar.e0) {
                    py pyVar3 = mrVar.d0[i2];
                    if (z || pyVar3.V != 8) {
                        z40 z40Var3 = pyVar3.d.i;
                        z40Var3.k.add(z40Var);
                        z40Var.l.add(z40Var3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                z40Var.e = 6;
                while (i2 < mrVar.e0) {
                    py pyVar4 = mrVar.d0[i2];
                    if (z || pyVar4.V != 8) {
                        z40 z40Var4 = pyVar4.e.h;
                        z40Var4.k.add(z40Var);
                        z40Var.l.add(z40Var4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            z40Var.e = 7;
            while (i2 < mrVar.e0) {
                py pyVar5 = mrVar.d0[i2];
                if (z || pyVar5.V != 8) {
                    z40 z40Var5 = pyVar5.e.i;
                    z40Var5.k.add(z40Var);
                    z40Var.l.add(z40Var5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // a.ew1
    public final void e() {
        py pyVar = this.b;
        if (pyVar instanceof mr) {
            int i = ((mr) pyVar).f0;
            z40 z40Var = this.h;
            if (i == 0 || i == 1) {
                pyVar.N = z40Var.g;
            } else {
                pyVar.O = z40Var.g;
            }
        }
    }

    @Override // a.ew1
    public final void f() {
        this.c = null;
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
