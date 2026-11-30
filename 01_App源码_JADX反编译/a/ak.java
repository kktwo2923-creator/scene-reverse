package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ak extends tx0 implements wr0 {
    public static final ak e = new ak(0);
    public static final ak f = new ak(1);
    public static final ak g = new ak(2);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak(int i) {
        super(1);
        this.d = i;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                mj1 mj1Var = (mj1) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(mj1Var, "it");
                        break;
                    default:
                        xk1.A(mj1Var, "it");
                        break;
                }
            case 1:
                mj1 mj1Var2 = (mj1) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.A(mj1Var2, "it");
                        break;
                    default:
                        xk1.A(mj1Var2, "it");
                        break;
                }
            default:
                xk1.A((pb1) obj, "it");
                break;
        }
        return ur1Var;
    }
}
