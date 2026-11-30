package a;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class z40 implements x40 {
    public final ew1 d;
    public int f;
    public int g;

    /* renamed from: a, reason: collision with root package name */
    public ew1 f758a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public va0 i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public z40(ew1 ew1Var) {
        this.d = ew1Var;
    }

    @Override // a.x40
    public final void a(x40 x40Var) {
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((z40) it.next()).j) {
                return;
            }
        }
        this.c = true;
        ew1 ew1Var = this.f758a;
        if (ew1Var != null) {
            ew1Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        z40 z40Var = null;
        int i = 0;
        while (it2.hasNext()) {
            z40 z40Var2 = (z40) it2.next();
            if (!(z40Var2 instanceof va0)) {
                i++;
                z40Var = z40Var2;
            }
        }
        if (z40Var != null && i == 1 && z40Var.j) {
            va0 va0Var = this.i;
            if (va0Var != null) {
                if (!va0Var.j) {
                    return;
                } else {
                    this.f = this.h * va0Var.g;
                }
            }
            d(z40Var.g + this.f);
        }
        ew1 ew1Var2 = this.f758a;
        if (ew1Var2 != null) {
            ew1Var2.a(this);
        }
    }

    public final void b(x40 x40Var) {
        this.k.add(x40Var);
        if (this.j) {
            x40Var.a(x40Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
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

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.W);
        sb.append(":");
        sb.append(dl1.D(this.e));
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
