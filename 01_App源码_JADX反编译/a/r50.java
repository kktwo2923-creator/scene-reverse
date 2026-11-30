package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;

/* loaded from: classes.dex */
public final /* synthetic */ class r50 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ e60 e;
    public final /* synthetic */ SwitchOptionItemView f;

    public /* synthetic */ r50(u80 u80Var, e60 e60Var, SwitchOptionItemView switchOptionItemView, int i) {
        this.c = i;
        this.d = u80Var;
        this.e = e60Var;
        this.f = switchOptionItemView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        SwitchOptionItemView switchOptionItemView = this.f;
        e60 e60Var = this.e;
        u80 u80Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(u80Var, "$dialog");
                xk1.A(e60Var, "this$0");
                u80Var.a();
                q30.K0(q30.b(za0.b), null, new d60(e60Var, switchOptionItemView, null), 3);
                break;
            default:
                xk1.A(u80Var, "$dialog");
                xk1.A(e60Var, "this$0");
                u80Var.a();
                q30.K0(q30.b(za0.b), null, new z50(e60Var, switchOptionItemView, null), 3);
                break;
        }
    }
}
