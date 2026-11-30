package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ce0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ fe0 e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ce0(fe0 fe0Var, boolean z, int i) {
        super(1);
        this.d = i;
        this.e = fe0Var;
        this.f = z;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        boolean z = this.f;
        fe0 fe0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_gpu_boost), "title");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_gpu_boost_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new be0(0, z));
                break;
            case 1:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_gameopt), "title");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_gameopt_desc), "desc");
                xw0Var.o(z ? "always" : "never", "visible");
                xw0Var.u("field", wz.m);
                break;
            default:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_lb), "title");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_lb_desc), "desc");
                xw0Var.o(z ? "never" : "always", "visible");
                xw0Var.u("field", wz.n);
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
