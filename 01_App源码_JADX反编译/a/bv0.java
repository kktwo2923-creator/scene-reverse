package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class bv0 implements Iterable, bx0 {
    public final /* synthetic */ int c = 0;
    public final Object d;

    public bv0(rq rqVar) {
        this.d = rqVar;
    }

    public bv0(w40 w40Var) {
        this.d = w40Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new au1((Iterator) ((lr0) obj).b());
            default:
                return ((sj1) obj).iterator();
        }
    }
}
