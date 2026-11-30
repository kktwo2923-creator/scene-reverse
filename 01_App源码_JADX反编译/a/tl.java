package a;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class tl extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f588a = 2;
    public final Object b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tl(u80 u80Var) {
        super(r0);
        Looper myLooper = Looper.myLooper();
        xk1.x(myLooper);
        this.b = u80Var;
    }

    public tl(DialogInterface dialogInterface) {
        this.b = new WeakReference(dialogInterface);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f588a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), message.what);
                    return;
                } else {
                    if (i != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 1:
                int i2 = message.what;
                if (i2 == 1) {
                    dl1.t(this.b);
                    throw null;
                }
                if (i2 == 2) {
                    dl1.t(this.b);
                    throw null;
                }
                if (i2 == 3) {
                    dl1.t(this.b);
                    throw null;
                }
                throw new RuntimeException("Unknown message " + message);
            default:
                xk1.A(message, "msg");
                super.handleMessage(message);
                try {
                    Object obj = this.b;
                    if (((u80) obj) != null) {
                        int i3 = message.what;
                        if (i3 == 10) {
                            u80 u80Var = (u80) obj;
                            xk1.x(u80Var);
                            u80Var.a();
                            if (xk1.g(message.obj, Boolean.TRUE)) {
                                u80 u80Var2 = (u80) this.b;
                                xk1.x(u80Var2);
                                Toast.makeText(u80Var2.c, R.string.execute_success, 0).show();
                            } else {
                                u80 u80Var3 = (u80) this.b;
                                xk1.x(u80Var3);
                                Toast.makeText(u80Var3.c, R.string.execute_fail, 1).show();
                            }
                        } else if (i3 == -1) {
                            u80 u80Var4 = (u80) obj;
                            xk1.x(u80Var4);
                            Toast.makeText(u80Var4.c, R.string.execute_fail, 1).show();
                        } else if (i3 == 0 && xk1.g(message.obj, Boolean.FALSE)) {
                            u80 u80Var5 = (u80) this.b;
                            xk1.x(u80Var5);
                            u80Var5.a();
                            u80 u80Var6 = (u80) this.b;
                            xk1.x(u80Var6);
                            Toast.makeText(u80Var6.c, R.string.execute_fail, 1).show();
                        }
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
