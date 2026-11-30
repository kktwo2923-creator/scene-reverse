package a;

import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class cf0 extends tx0 implements wr0 {
    public final /* synthetic */ n1 d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf0(n1 n1Var, int i) {
        super(1);
        this.d = n1Var;
        this.e = i;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        n1 n1Var = this.d;
        xw0Var.o(n1Var.q(R.string.scheduler_fas_clusters), "title");
        xw0Var.o(n1Var.q(R.string.scheduler_fas_clusters_desc), "desc");
        xw0Var.o(this.e < 3 ? "never" : "always", "visible");
        xw0Var.u("field", new af0(n1Var, 10));
        return ur1.f627a;
    }
}
