package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class yk0 extends tx0 implements wr0 {
    public static final yk0 e = new yk0(0);
    public static final yk0 f = new yk0(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yk0(int i) {
        super(1);
        this.d = i;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                mj1 mj1Var = (mj1) obj;
                xk1.A(mj1Var, "it");
                ym1 ym1Var = zk0.f770a;
                String str = mj1Var.c;
                xk1.x(str);
                zk0.b().edit().remove(str).apply();
                return Boolean.TRUE;
            default:
                return "(" + ((Number) obj).longValue() + ")";
        }
    }
}
