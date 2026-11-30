package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class pf1 extends rf1 implements Iterator {
    public of1 c;
    public boolean d = true;
    public final /* synthetic */ sf1 e;

    public pf1(sf1 sf1Var) {
        this.e = sf1Var;
    }

    @Override // a.rf1
    public final void a(of1 of1Var) {
        of1 of1Var2 = this.c;
        if (of1Var == of1Var2) {
            of1 of1Var3 = of1Var2.f;
            this.c = of1Var3;
            this.d = of1Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.d) {
            return this.e.c != null;
        }
        of1 of1Var = this.c;
        return (of1Var == null || of1Var.e == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.d) {
            this.d = false;
            this.c = this.e.c;
        } else {
            of1 of1Var = this.c;
            this.c = of1Var != null ? of1Var.e : null;
        }
        return this.c;
    }
}
