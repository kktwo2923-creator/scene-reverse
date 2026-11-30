package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class tp0 implements Runnable {
    public final /* synthetic */ int c = 2;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public tp0(p40 p40Var, ArrayList arrayList, kl1 kl1Var) {
        this.f = p40Var;
        this.d = arrayList;
        this.e = kl1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((go0) obj3).c((tm0) obj2, (iu) obj);
                break;
            case 1:
                ((go0) obj3).c((tm0) obj2, (iu) obj);
                break;
            default:
                List list = (List) obj3;
                kl1 kl1Var = (kl1) obj2;
                if (list.contains(kl1Var)) {
                    list.remove(kl1Var);
                    ((p40) obj).getClass();
                    wk1.a(kl1Var.f319a, kl1Var.c.H);
                    break;
                }
                break;
        }
    }
}
