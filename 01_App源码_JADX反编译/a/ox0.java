package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ox0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ sx0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox0(sx0 sx0Var, boolean z) {
        super(1);
        this.d = 0;
        this.f = sx0Var;
        this.e = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox0(boolean z, sx0 sx0Var, int i) {
        super(1);
        this.d = i;
        this.e = z;
        this.f = sx0Var;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        sx0 sx0Var = this.f;
        boolean z = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_proactive_reclaim), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_proactive_reclaim_desc), "desc");
                xw0Var.o(z ? "always" : "never", "visible");
                xw0Var.u("field", wz.B);
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(z ? "always" : "never", "visible");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_wb_warn), "desc");
                xw0Var.y(new wr0[]{new ox0(sx0Var, z), new px0(sx0Var, 0), new px0(sx0Var, 1), new px0(sx0Var, 2)});
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(z ? "always" : "never", "visible");
                xw0Var.y(new wr0[]{new px0(sx0Var, 3), new px0(sx0Var, 4), new px0(sx0Var, 5), new px0(sx0Var, 6), new px0(sx0Var, 7), new px0(sx0Var, 8)});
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
