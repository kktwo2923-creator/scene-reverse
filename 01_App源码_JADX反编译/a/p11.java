package a;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class p11 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ com.google.android.material.datepicker.c d;
    public final /* synthetic */ v11 e;

    public /* synthetic */ p11(v11 v11Var, com.google.android.material.datepicker.c cVar, int i) {
        this.c = i;
        this.e = v11Var;
        this.d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        com.google.android.material.datepicker.c cVar = this.d;
        v11 v11Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int X0 = ((LinearLayoutManager) v11Var.d0.getLayoutManager()).X0() - 1;
                if (X0 >= 0) {
                    Calendar b = zr1.b(cVar.f.c.c);
                    b.add(2, X0);
                    v11Var.T(new m41(b));
                    break;
                }
                break;
            default:
                int W0 = ((LinearLayoutManager) v11Var.d0.getLayoutManager()).W0() + 1;
                if (W0 < v11Var.d0.getAdapter().c()) {
                    Calendar b2 = zr1.b(cVar.f.c.c);
                    b2.add(2, W0);
                    v11Var.T(new m41(b2));
                    break;
                }
                break;
        }
    }
}
