package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class hn0 extends tx0 implements lr0 {
    public static final hn0 e = new hn0(0);
    public static final hn0 f = new hn0(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn0(int i) {
        super(0);
        this.d = i;
    }

    public final Boolean a() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                f30 f30Var = f30.f142a;
                return Boolean.valueOf(!xk1.g(f30.u(), "basic"));
            default:
                fq fqVar = Scene.e;
                return Boolean.valueOf(nv1.E().getBoolean("kernel_mem", true));
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.d) {
        }
        return a();
    }
}
