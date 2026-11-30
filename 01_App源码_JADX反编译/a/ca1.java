package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ca1 extends tx0 implements wr0 {
    public static final ca1 e = new ca1(0);
    public static final ca1 f = new ca1(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca1(int i) {
        super(1);
        this.d = i;
    }

    public final void a(xw0 xw0Var) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(Boolean.TRUE, "mem");
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(Boolean.TRUE, "merge");
                xw0Var.o("cpu", "sort");
                xw0Var.o(50, "count");
                xw0Var.o("cpu>0", "filter");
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
