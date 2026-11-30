package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class d00 extends tx0 implements as0 {
    public static final d00 e = new d00(0);
    public static final d00 f = new d00(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d00(int i) {
        super(2);
        this.d = i;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((c00) obj).c((a00) obj2);
            default:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
        }
    }
}
