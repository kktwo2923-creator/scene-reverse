package a;

import android.content.Intent;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppConfig2;

/* loaded from: classes.dex */
public final /* synthetic */ class xo0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ pp0 d;

    public /* synthetic */ xo0(pp0 pp0Var, int i) {
        this.c = i;
        this.d = pp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        pp0 pp0Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.S(new Intent(pp0Var.f(), (Class<?>) ActivityAppConfig2.class));
                break;
            case 1:
                ex0[] ex0VarArr2 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.e0();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr3 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.d0("https://github.com/yinwanxi/Uperf-Game-Turbo/releases");
                break;
            case 3:
                ex0[] ex0VarArr4 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.d0("https://github.com/shadow3aaa/fas-rs/releases/");
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                pp0Var.d0("https://github.com/yc9559/uperf");
                break;
            default:
                String m = pp0Var.m(R.string.cmd_power_reboot);
                xk1.z(m, "getString(R.string.cmd_power_reboot)");
                f30 f30Var = f30.f142a;
                f30.k(m);
                break;
        }
    }
}
