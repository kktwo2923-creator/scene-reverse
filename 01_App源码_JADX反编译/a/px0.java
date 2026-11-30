package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class px0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ sx0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ px0(sx0 sx0Var, int i) {
        super(1);
        this.d = i;
        this.e = sx0Var;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        sx0 sx0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pr_mem_free), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pr_mem_free_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.C);
                break;
            case 1:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pr_cpu_ratio), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pr_cpu_ratio_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.D);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pr_game_detect), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pr_game_detect_desc), "desc");
                xw0Var.o("never", "visible");
                xw0Var.u("field", wz.E);
                break;
            case 3:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_proactive_kill), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_proactive_kill_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.F);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_mem_free), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_mem_free_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.G);
                break;
            case 5:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_swap_free), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_swap_free_desc), "desc");
                xw0Var.o("never", "visible");
                xw0Var.u("field", wz.H);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_used_limit), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_used_limit_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.e);
                break;
            case 7:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_blacklist), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_blacklist_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.f);
                break;
            case 8:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_whitelist), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_pk_whitelist_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.g);
                break;
            case 9:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_kswapd0_boost), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_kswapd0_boost_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.h);
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.y(new wr0[]{new px0(sx0Var, 9)});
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
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                a((xw0) obj);
                break;
            case 7:
                a((xw0) obj);
                break;
            case 8:
                a((xw0) obj);
                break;
            case 9:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
