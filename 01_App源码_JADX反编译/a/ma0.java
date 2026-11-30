package a;

import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final /* synthetic */ class ma0 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ma0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                oa0 oa0Var = (oa0) obj;
                xk1.A(oa0Var, "this$0");
                oa0Var.p();
                break;
            case 1:
                sj0 sj0Var = (sj0) obj;
                WindowManager windowManager = sj0.n;
                xk1.A(sj0Var, "this$0");
                sj0Var.a();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                uj0 uj0Var = (uj0) obj;
                WindowManager windowManager2 = uj0.e;
                xk1.A(uj0Var, "this$0");
                uj0Var.a();
                break;
            case 3:
                xj0 xj0Var = (xj0) obj;
                xk1.A(xj0Var, "this$0");
                xj0Var.a();
                break;
            default:
                uh0 uh0Var = gk0.f;
                xk1.A((gk0) obj, "this$0");
                try {
                    ((LinearLayout) view.findViewById(R.id.fw_chart_list)).setOrientation(1);
                    View view2 = gk0.i;
                    xk1.y(view2, "null cannot be cast to non-null type android.widget.LinearLayout");
                    ((LinearLayout) view2).setOrientation(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
