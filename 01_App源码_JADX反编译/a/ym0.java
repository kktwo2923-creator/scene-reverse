package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ym0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ym0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                l40 l40Var = (l40) obj;
                Object obj2 = l40Var.c;
                rm0 rm0Var = ((tm0) obj2).K;
                if ((rm0Var == null ? null : rm0Var.f513a) != null) {
                    ((tm0) obj2).c().f513a = null;
                    ((go0) l40Var.d).c((tm0) l40Var.c, (iu) l40Var.e);
                    break;
                }
                break;
            case 1:
                l40 l40Var2 = (l40) obj;
                l40Var2.b.endViewTransition((View) l40Var2.c);
                ((n40) l40Var2.d).b();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                k80 k80Var = (k80) obj;
                k80Var.Z.onDismiss(k80Var.h0);
                break;
            case 3:
                ((oo0) obj).u(true);
                break;
            default:
                up0.b((ArrayList) obj, 4);
                break;
        }
    }
}
