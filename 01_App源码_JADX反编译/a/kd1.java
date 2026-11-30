package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class kd1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ld1 e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd1(ld1 ld1Var, boolean z, int i) {
        super(1);
        this.d = i;
        this.e = ld1Var;
        this.f = z;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        int i2 = 3;
        int i3 = 2;
        boolean z = this.f;
        ld1 ld1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_strict), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_strict_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new be0(i3, z));
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_compatible), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_compatible_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new be0(i2, z));
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new jd1(ld1Var, 8), new kd1(ld1Var, z, 0), new kd1(ld1Var, z, 1), new jd1(ld1Var, 9)), "items");
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((xw0) obj);
                break;
            case 1:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
