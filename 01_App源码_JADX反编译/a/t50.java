package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;

/* loaded from: classes.dex */
public final /* synthetic */ class t50 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ e60 e;
    public final /* synthetic */ SwitchOptionItemView f;
    public final /* synthetic */ SwitchOptionItemView g;

    public /* synthetic */ t50(u80 u80Var, e60 e60Var, SwitchOptionItemView switchOptionItemView, SwitchOptionItemView switchOptionItemView2, int i) {
        this.c = i;
        this.d = u80Var;
        this.e = e60Var;
        this.f = switchOptionItemView;
        this.g = switchOptionItemView2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        SwitchOptionItemView switchOptionItemView = this.g;
        SwitchOptionItemView switchOptionItemView2 = this.f;
        e60 e60Var = this.e;
        u80 u80Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(u80Var, "$dialog");
                xk1.A(e60Var, "this$0");
                u80Var.a();
                e60Var.b(switchOptionItemView2.i, switchOptionItemView.i);
                break;
            default:
                xk1.A(u80Var, "$dialog");
                xk1.A(e60Var, "this$0");
                u80Var.a();
                e60Var.b(switchOptionItemView2.i, switchOptionItemView.i);
                break;
        }
    }
}
