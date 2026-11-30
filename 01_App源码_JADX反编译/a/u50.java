package a;

import android.content.Context;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final /* synthetic */ class u50 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ v50 d;

    public /* synthetic */ u50(v50 v50Var, int i) {
        this.c = i;
        this.d = v50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        v50 v50Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(v50Var, "this$0");
                Context context = v50Var.f633a;
                v50Var.d.setText(context.getString(R.string.apps_op_completed));
                try {
                    v50Var.b.a();
                } catch (Exception unused) {
                }
                StringBuilder sb = v50Var.e;
                if (!am1.l2(sb)) {
                    int i2 = w80.f674a;
                    String string = context.getString(R.string.apps_op_error);
                    xk1.z(string, "context.getString(R.string.apps_op_error)");
                    String sb2 = sb.toString();
                    xk1.z(sb2, "error.toString()");
                    nv1.a(context, string, sb2, null);
                    break;
                }
                break;
            default:
                xk1.A(v50Var, "this$0");
                v50Var.b.a();
                break;
        }
    }
}
