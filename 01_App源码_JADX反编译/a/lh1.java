package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class lh1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lh1(String str, int i) {
        super(1);
        this.d = i;
        this.e = str;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        String str = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str, "id");
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str, "id");
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str, "id");
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str, "id");
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((xw0) obj);
                return ur1Var;
            case 1:
                a((xw0) obj);
                return ur1Var;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a((xw0) obj);
                return ur1Var;
            case 3:
                a((xw0) obj);
                return ur1Var;
            default:
                String str = (String) obj;
                xk1.A(str, "line");
                return dl1.k(new StringBuilder(), this.e, str);
        }
    }
}
