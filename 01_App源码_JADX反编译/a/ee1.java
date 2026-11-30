package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ee1 extends tx0 implements lr0 {
    public static final ee1 e = new ee1(0);
    public static final ee1 f = new ee1(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ee1(int i) {
        super(0);
        this.d = i;
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new fe1();
            default:
                String str = sg0.f545a;
                fq fqVar = Scene.e;
                return sg0.d(nv1.u(), "translate.xml");
        }
    }
}
