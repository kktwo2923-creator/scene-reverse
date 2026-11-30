package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class k8 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ w51 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k8(w51 w51Var, int i) {
        super(1);
        this.d = i;
        this.e = w51Var;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        w51 w51Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ff1 ff1Var = (ff1) obj;
                xk1.A(ff1Var, "file");
                w51Var.e(ff1Var);
                break;
            default:
                br1 br1Var = (br1) obj;
                xk1.A(br1Var, "node");
                if (!br1Var.d) {
                    Object obj2 = br1Var.e;
                    ff1 ff1Var2 = obj2 instanceof ff1 ? (ff1) obj2 : null;
                    if (ff1Var2 != null) {
                        w51Var.e(ff1Var2);
                        break;
                    }
                }
                break;
        }
        return ur1Var;
    }
}
