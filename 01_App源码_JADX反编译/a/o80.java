package a;

import android.content.DialogInterface;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.Iterator;
import java.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class o80 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o80(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((Runnable) obj).run();
                break;
            case 1:
                u80 u80Var = (u80) obj;
                xk1.A(u80Var, "this$0");
                Iterator it = u80Var.b.iterator();
                while (it.hasNext()) {
                    ((DialogInterface.OnDismissListener) it.next()).onDismiss(u80Var.f609a);
                }
                int i2 = w80.f674a;
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                c2 c2Var = (c2) obj;
                int i3 = c2.d0;
                xk1.A(c2Var, "this$0");
                if (c2Var.d() != null) {
                    int i4 = w80.f674a;
                    break;
                }
                break;
            default:
                Timer timer = (Timer) obj;
                fc0 fc0Var = ActivityStartSplash.q;
                xk1.A(timer, "$timer");
                timer.cancel();
                break;
        }
    }
}
