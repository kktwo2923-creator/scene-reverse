package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public class va0 extends z40 {
    public int m;

    public va0(ew1 ew1Var) {
        super(ew1Var);
        if (ew1Var instanceof ku0) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // a.z40
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            x40 x40Var = (x40) it.next();
            x40Var.a(x40Var);
        }
    }
}
