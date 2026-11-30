package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class eb0 extends pw0 {
    public final /* synthetic */ int g;
    public final Object h;

    public eb0(int i, Object obj) {
        this.g = i;
        this.h = obj;
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.g) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                o((Throwable) obj);
                break;
            case 1:
                o((Throwable) obj);
                break;
            default:
                o((Throwable) obj);
                break;
        }
        return ur1Var;
    }

    @Override // a.pw0
    public final void o(Throwable th) {
        int i = this.g;
        Object obj = this.h;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((cb0) obj).c();
                break;
            case 1:
                ((wr0) obj).i(th);
                break;
            default:
                Object C = n().C();
                if (!(C instanceof ix)) {
                    ((gu) obj).j(xk1.O1(C));
                    break;
                } else {
                    ((gu) obj).j(xk1.R(((ix) C).f263a));
                    break;
                }
        }
    }
}
