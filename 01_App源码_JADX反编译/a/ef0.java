package a;

import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ef0 extends tx0 implements wr0 {
    public final /* synthetic */ n1 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef0(n1 n1Var, String str, int i, boolean z, boolean z2) {
        super(1);
        this.d = n1Var;
        this.e = str;
        this.f = i;
        this.g = z;
        this.h = z2;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        n1 n1Var = this.d;
        xw0Var.o(n1Var.q(R.string.scheduler_fas_group_fas), "title");
        xw0Var.o(this.e, "visible");
        xw0Var.o(new ww0(new cf0(n1Var, this.f), new af0(n1Var, 11), new df0(n1Var, this.g, 1), new df0(n1Var, this.h, 2), new af0(n1Var, 16), new af0(n1Var, 17), new af0(n1Var, 18)), "items");
        return ur1.f627a;
    }
}
