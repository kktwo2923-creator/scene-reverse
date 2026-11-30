package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ap1 extends tx0 implements as0 {
    public static final ap1 e = new ap1(0);
    public static final ap1 f = new ap1(1);
    public static final ap1 g = new ap1(2);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap1(int i) {
        super(2);
        this.d = i;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return obj;
            case 1:
                dl1.t(obj);
                return null;
            default:
                return (dp1) obj;
        }
    }
}
