package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class nc0 extends tx0 implements lr0 {
    public static final nc0 e = new nc0(0);
    public static final nc0 f = new nc0(1);
    public static final nc0 g = new nc0(2);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nc0(int i) {
        super(0);
        this.d = i;
    }

    public final String a() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fq fqVar = Scene.e;
                return wk1.e((String) Scene.l.a(), "_current_double");
            case 1:
                fq fqVar2 = Scene.e;
                return wk1.e((String) Scene.l.a(), "_current_convert");
            default:
                fq fqVar3 = Scene.e;
                return wk1.e((String) Scene.l.a(), "_current_convert_l");
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.d) {
        }
        return a();
    }
}
