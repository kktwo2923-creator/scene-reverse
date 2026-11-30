package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class xz extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ n1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xz(n1 n1Var, int i) {
        super(1);
        this.d = i;
        this.e = n1Var;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        n1 n1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.btn_enable, "title");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.e);
                break;
            case 1:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.aff_gold_first_title, "title");
                xw0Var.o(n1Var.q(R.string.aff_gold_first_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.f);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(n1Var.q(R.string.limiter_apps), "title");
                xw0Var.o(new ww0(new xz(n1Var, 0), new xz(n1Var, 1)), "items");
                break;
            case 3:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.btn_enable, "title");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.g);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.aff_perf_notify_title, "title");
                xw0Var.o(n1Var.q(R.string.aff_perf_notify_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.j);
                break;
            case 5:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.aff_use_presets_title, "title");
                xw0Var.o(n1Var.q(R.string.aff_use_presets_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.k);
                break;
            default:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.aff_blacklist_title, "title");
                xw0Var.o(n1Var.q(R.string.aff_blacklist_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.l);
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
            case 3:
                a((xw0) obj);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                a((xw0) obj);
                break;
            case 5:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
