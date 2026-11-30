package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class yz extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ n1 e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz(n1 n1Var, boolean z, int i) {
        super(1);
        this.d = i;
        this.e = n1Var;
        this.f = z;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        int i2 = 0;
        int i3 = 2;
        boolean z = this.f;
        n1 n1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.aff_scx_enable_title, "title");
                xw0Var.o(n1Var.q(R.string.aff_scx_enable_desc), "desc");
                xw0Var.o(z ? "always" : "never", "visible");
                xw0Var.u("field", wz.h);
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(n1Var.q(R.string.limiter_games), "title");
                xw0Var.o(new ww0(new xz(n1Var, 3), new yz(n1Var, z, i2)), "items");
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.aff_ebpf_enhanced_title, "title");
                xw0Var.o(n1Var.q(R.string.aff_ebpf_enhanced_desc), "desc");
                xw0Var.o(z ? "always" : "never", "visible");
                xw0Var.u("field", wz.i);
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new yz(n1Var, z, i3), new xz(n1Var, 4), new xz(n1Var, 5), new xz(n1Var, 6)), "items");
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
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
