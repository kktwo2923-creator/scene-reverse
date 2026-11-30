package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class rx0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ sx0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rx0(sx0 sx0Var, boolean z, boolean z2, int i) {
        super(1);
        this.d = i;
        this.e = sx0Var;
        this.f = z;
        this.g = z2;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        sx0 sx0Var = this.e;
        boolean z = this.g;
        boolean z2 = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_notify), "title");
                xw0Var.o(sx0.a(sx0Var, R.string.lmke_notify_desc), "desc");
                xw0Var.o((z2 || z) ? "always" : "never", "visible");
                xw0Var.u("field", qx0.i);
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.y(new wr0[]{new rx0(sx0Var, z2, z, 0)});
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
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
