package a;

import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class p61 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ q61 d;
    public final /* synthetic */ Exception e;

    public /* synthetic */ p61(q61 q61Var, Exception exc, int i) {
        this.c = i;
        this.d = q61Var;
        this.e = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Exception exc = this.e;
        q61 q61Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(q61Var, "this$0");
                xk1.A(exc, "$ex");
                Toast.makeText(q61Var.f480a, dl1.h("Page configuration parsing error!\n", exc.getMessage()), 1).show();
                break;
            default:
                xk1.A(q61Var, "this$0");
                xk1.A(exc, "$ex");
                Toast.makeText(q61Var.f480a, dl1.h("解析配置文件失败\n", exc.getMessage()), 1).show();
                break;
        }
    }
}
