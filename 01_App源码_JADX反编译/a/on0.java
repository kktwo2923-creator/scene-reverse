package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class on0 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ do0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on0(do0 do0Var, int i) {
        super(0);
        this.d = i;
        this.e = do0Var;
    }

    @Override // a.lr0
    public final Object b() {
        int i = this.d;
        do0 do0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = do0.X0;
                return Boolean.valueOf(((sm1) do0Var.N0.a()).b());
            case 1:
                do0Var.I0.getClass();
                return rt.o("+");
            default:
                return new sm1(do0Var.M());
        }
    }
}
