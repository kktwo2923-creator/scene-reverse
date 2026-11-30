package a;

import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ee0 extends tx0 implements wr0 {
    public final /* synthetic */ fe0 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee0(fe0 fe0Var, boolean z, boolean z2, boolean z3) {
        super(1);
        this.d = fe0Var;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        fe0 fe0Var = this.d;
        xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_reboot_tip), "title");
        xw0Var.y(new wr0[]{new ce0(fe0Var, this.e, 0), new ce0(fe0Var, this.f, 1), new ce0(fe0Var, this.g, 2), new de0(fe0Var, 0), new de0(fe0Var, 1), new de0(fe0Var, 10)});
        return ur1.f627a;
    }
}
