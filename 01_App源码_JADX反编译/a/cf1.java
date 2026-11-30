package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class cf1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cf1(int i, String str, String str2) {
        super(1);
        this.d = i;
        this.e = str;
        this.f = str2;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        String str = this.f;
        String str2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str2, "src");
                xw0Var.o(str, "dst");
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str2, "id1");
                xw0Var.o(str, "id2");
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str2, "id");
                xw0Var.o(str, "remark");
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
