package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class be0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be0(int i, boolean z) {
        super(1);
        this.d = i;
        this.e = z;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        boolean z = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o(z ? "1" : "0", "default");
                xw0Var.o("gpu_lock", "path");
                xw0Var.o("boolean", "type");
                break;
            case 1:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("conservative", "path");
                xw0Var.o("boolean", "type");
                xw0Var.o(z ? "1" : "0", "default");
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o(z ? "1" : "0", "default");
                xw0Var.o("strict", "path");
                xw0Var.o("boolean", "type");
                break;
            default:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o(z ? "1" : "0", "default");
                xw0Var.o("compatible", "path");
                xw0Var.o("boolean", "type");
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
