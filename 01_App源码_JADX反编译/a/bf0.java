package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class bf0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ n1 e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf0(n1 n1Var, String str, int i) {
        super(1);
        this.d = i;
        this.e = n1Var;
        this.f = str;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        String str = this.f;
        n1 n1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_group_general, "title");
                xw0Var.o(str, "visible");
                xw0Var.o(new ww0(new af0(n1Var, 0)), "items");
                break;
            default:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_governor, "title");
                xw0Var.o(str, "visible");
                xw0Var.o(new ww0(new af0(n1Var, 2), new af0(n1Var, 4), new af0(n1Var, 6)), "items");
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
