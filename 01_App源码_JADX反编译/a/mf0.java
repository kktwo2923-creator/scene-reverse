package a;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class mf0 extends sf1 {
    public final HashMap g = new HashMap();

    @Override // a.sf1
    public final of1 a(Object obj) {
        return (of1) this.g.get(obj);
    }

    @Override // a.sf1
    public final Object b(Object obj) {
        Object b = super.b(obj);
        this.g.remove(obj);
        return b;
    }

    public final Object c(Object obj, Object obj2) {
        of1 a2 = a(obj);
        if (a2 != null) {
            return a2.d;
        }
        HashMap hashMap = this.g;
        of1 of1Var = new of1(obj, obj2);
        this.f++;
        of1 of1Var2 = this.d;
        if (of1Var2 == null) {
            this.c = of1Var;
            this.d = of1Var;
        } else {
            of1Var2.e = of1Var;
            of1Var.f = of1Var2;
            this.d = of1Var;
        }
        hashMap.put(obj, of1Var);
        return null;
    }
}
