package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class e00 extends tx0 implements wr0 {
    public static final e00 e = new e00(0);
    public static final e00 f = new e00(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e00(int i) {
        super(1);
        this.d = i;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a00 a00Var = (a00) obj;
                if (a00Var instanceof g00) {
                    return (g00) a00Var;
                }
                return null;
            default:
                a00 a00Var2 = (a00) obj;
                if (a00Var2 instanceof oe0) {
                    return (oe0) a00Var2;
                }
                return null;
        }
    }
}
