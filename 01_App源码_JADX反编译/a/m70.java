package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m70 extends tx0 implements lr0 {
    public final /* synthetic */ f70 d;
    public final /* synthetic */ zc1 e;
    public final /* synthetic */ a80 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ ed1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m70(f70 f70Var, zc1 zc1Var, a80 a80Var, String str, ed1 ed1Var) {
        super(0);
        this.d = f70Var;
        this.e = zc1Var;
        this.f = a80Var;
        this.g = str;
        this.h = ed1Var;
    }

    @Override // a.lr0
    public final Object b() {
        ArrayList arrayList = new ArrayList();
        f70 f70Var = this.d;
        for (y61 y61Var : f70Var.b) {
            String str = (String) y61Var.c;
            String str2 = (String) y61Var.d;
            xk1.A(str, "src");
            xk1.A(str2, "dst");
            f30 f30Var = f30.f142a;
            if (!xk1.g(f30.M("move", str + ":" + str2, null), "true")) {
                arrayList.add(y61Var.c);
            }
        }
        if (this.e.c) {
            for (y61 y61Var2 : f70Var.f146a) {
                boolean j = mz.j((String) y61Var2.d);
                Object obj = y61Var2.c;
                if (!j || !mz.L((String) obj, (String) y61Var2.d)) {
                    arrayList.add(obj);
                }
            }
        }
        j40 j40Var = za0.f763a;
        return q30.K0(q30.b(a11.f10a), null, new l70(this.f, this.g, this.h, arrayList, null), 3);
    }
}
