package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class t60 implements View.OnClickListener {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ ed1 d;
    public final /* synthetic */ c70 e;

    public /* synthetic */ t60(c70 c70Var, ed1 ed1Var) {
        this.e = c70Var;
        this.d = ed1Var;
    }

    public /* synthetic */ t60(ed1 ed1Var, c70 c70Var) {
        this.d = ed1Var;
        this.e = c70Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        c70 c70Var = this.e;
        ed1 ed1Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(c70Var, "this$0");
                xk1.A(ed1Var, "$d");
                new xg1().s(new u60(c70Var, ed1Var));
                break;
            default:
                xk1.A(ed1Var, "$d");
                xk1.A(c70Var, "this$0");
                new xg1().s(new u60(ed1Var, c70Var));
                break;
        }
    }
}
