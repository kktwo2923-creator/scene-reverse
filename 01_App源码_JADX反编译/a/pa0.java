package a;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final /* synthetic */ class pa0 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pa0(Object obj, int i, Object obj2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                u80 u80Var = (u80) obj2;
                ql qlVar = (ql) obj;
                xk1.A(u80Var, "$dialog");
                xk1.A(qlVar, "$xposedExtension");
                u80Var.a();
                qlVar.W();
                break;
            default:
                rh0 rh0Var = (rh0) obj2;
                dd1 dd1Var = (dd1) obj;
                fc0 fc0Var = rh0.B;
                xk1.A(rh0Var, "this$0");
                xk1.A(dd1Var, "$lastClickTime");
                try {
                    TextView textView = rh0Var.l;
                    if (textView != null) {
                        textView.setVisibility(rh0Var.r ? 8 : 0);
                    }
                    ((LinearLayout) view.findViewById(R.id.fw_chart_list)).setOrientation(!rh0Var.r ? 1 : 0);
                    View view2 = rh0.E;
                    xk1.y(view2, "null cannot be cast to non-null type android.widget.LinearLayout");
                    ((LinearLayout) view2).setOrientation(rh0Var.r ? 1 : 0);
                    rh0Var.r = !rh0Var.r;
                } catch (Exception unused) {
                }
                try {
                    if (System.currentTimeMillis() - dd1Var.c >= 300) {
                        dd1Var.c = System.currentTimeMillis();
                        break;
                    } else {
                        rh0.a(true);
                        break;
                    }
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
