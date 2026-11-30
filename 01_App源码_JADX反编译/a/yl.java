package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class yl extends tx0 implements lr0 {
    public static final yl e = new yl(0);
    public static final yl f = new yl(1);
    public static final yl g = new yl(2);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl(int i) {
        super(0);
        this.d = i;
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fq fqVar = Scene.e;
                return nv1.u().getPackageManager();
            case 1:
                f30 f30Var = f30.f142a;
                String s = f30.s(1000L, "fas-supported", "");
                return s == null ? "" : s;
            default:
                f30 f30Var2 = f30.f142a;
                String s2 = f30.s(1000L, "fas-supported", "");
                return Boolean.valueOf(xk1.g(s2 != null ? s2 : "", "FASLite"));
        }
    }
}
