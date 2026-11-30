package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class ci implements View.OnLongClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77a;
    public final /* synthetic */ int b;
    public final /* synthetic */ wb1 c;

    public /* synthetic */ ci(wb1 wb1Var, int i, int i2) {
        this.f77a = i2;
        this.c = wb1Var;
        this.b = i;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.f77a;
        wb1 wb1Var = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ii iiVar = (ii) wb1Var;
                xk1.A(iiVar, "this$0");
                ei eiVar = iiVar.n;
                if (eiVar != null) {
                    xk1.z(view, "it");
                    eiVar.a(view, this.b);
                }
                if (iiVar.n != null) {
                }
                break;
            default:
                xk1.A((mi) wb1Var, "this$0");
                break;
        }
        return false;
    }
}
