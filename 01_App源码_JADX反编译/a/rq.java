package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class rq extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rq(int i, Object obj) {
        super(0);
        this.d = i;
        this.e = obj;
    }

    public final Iterator a() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return xk1.C0((Object[]) obj);
            case 1:
                boolean[] zArr = (boolean[]) obj;
                xk1.A(zArr, "array");
                return new jq(zArr);
            default:
                return ((Iterable) obj).iterator();
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.d) {
        }
        return a();
    }
}
