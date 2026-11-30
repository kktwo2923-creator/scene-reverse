package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ze1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ wr0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ze1(wr0 wr0Var, int i) {
        super(1);
        this.d = i;
        this.e = wr0Var;
    }

    public final void a(String str) {
        int i = this.d;
        wr0 wr0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "progress");
                if (wr0Var != null) {
                    wr0Var.i(str);
                    break;
                }
                break;
            case 1:
                xk1.A(str, "progress");
                if (wr0Var != null) {
                    wr0Var.i(str);
                    break;
                }
                break;
            default:
                xk1.A(str, "progress");
                if (wr0Var != null) {
                    wr0Var.i(str);
                    break;
                }
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        Object obj2;
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((String) obj);
                return ur1Var;
            case 1:
                a((String) obj);
                return ur1Var;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a((String) obj);
                return ur1Var;
            default:
                Throwable th = (Throwable) obj;
                try {
                    Throwable th2 = (Throwable) this.e.i(th);
                    boolean g = xk1.g(th.getMessage(), th2.getMessage());
                    obj2 = th2;
                    if (!g) {
                        boolean g2 = xk1.g(th2.getMessage(), th.toString());
                        obj2 = th2;
                        if (!g2) {
                            obj2 = null;
                        }
                    }
                } catch (Throwable th3) {
                    obj2 = xk1.R(th3);
                }
                return (Throwable) (obj2 instanceof se1 ? null : obj2);
        }
    }
}
