package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ea1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea1(int i, int i2) {
        super(1);
        this.d = i2;
        this.e = i;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        int i = this.d;
        int i2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xw0 xw0Var = (xw0) obj;
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(Integer.valueOf(i2), "pid");
                xw0Var.o(Boolean.TRUE, "mem");
                return ur1.f627a;
            default:
                return dl1.d(((Number) obj).intValue() * i2, "MB");
        }
    }
}
