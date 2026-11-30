package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class df0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ n1 e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df0(n1 n1Var, boolean z, int i) {
        super(1);
        this.d = i;
        this.e = n1Var;
        this.f = z;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        boolean z = this.f;
        n1 n1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("1", "default");
                xw0Var.o("variance_adjust", "path");
                xw0Var.o("select", "type");
                af0 af0Var = new af0(n1Var, 12);
                xw0 xw0Var2 = new xw0();
                af0Var.i(xw0Var2);
                af0 af0Var2 = new af0(n1Var, 13);
                xw0 xw0Var3 = new xw0();
                af0Var2.i(xw0Var3);
                af0 af0Var3 = new af0(n1Var, 14);
                xw0 xw0Var4 = new xw0();
                af0Var3.i(xw0Var4);
                ArrayList h = xk1.h(xw0Var2, xw0Var3, xw0Var4);
                if (z) {
                    af0 af0Var4 = new af0(n1Var, 15);
                    xw0 xw0Var5 = new xw0();
                    af0Var4.i(xw0Var5);
                    h.add(xw0Var5);
                }
                xw0Var.v("options", h);
                break;
            case 1:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_rt_adj, "title");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_rt_adj_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new df0(n1Var, z, 0));
                break;
            default:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_conservative, "title");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_conservative_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new be0(1, z));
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
