package a;

import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class so0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ to0 d;

    public /* synthetic */ so0(to0 to0Var, int i) {
        this.c = i;
        this.d = to0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        to0 to0Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc0 fc0Var = to0.Z;
                xk1.A(to0Var, "this$0");
                new u90(to0Var.L(), 2).a();
                break;
            default:
                fc0 fc0Var2 = to0.Z;
                xk1.A(to0Var, "this$0");
                try {
                    to0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/")));
                    break;
                } catch (Exception unused) {
                    Toast.makeText(to0Var.f(), "Failed to open browser!", 0).show();
                }
        }
    }
}
