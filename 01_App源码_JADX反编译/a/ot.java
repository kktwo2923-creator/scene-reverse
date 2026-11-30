package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.CpuStatus;

/* loaded from: classes.dex */
public final class ot extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ CpuStatus e;
    public final /* synthetic */ cd1 f;
    public final /* synthetic */ cd1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ot(CpuStatus cpuStatus, cd1 cd1Var, cd1 cd1Var2, int i) {
        super(1);
        this.d = i;
        this.e = cpuStatus;
        this.f = cd1Var;
        this.g = cd1Var2;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        cd1 cd1Var = this.f;
        cd1 cd1Var2 = this.g;
        CpuStatus cpuStatus = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("whitelist", "use");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "big_min_freq");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "middle_min_freq");
                xw0Var.x("freq", new String[]{cpuStatus.clusters.get(cd1Var.c).max_freq, cpuStatus.clusters.get(cd1Var2.c).max_freq});
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.x("mode", new String[]{"powersave"});
                if (cpuStatus != null) {
                    xw0Var.u("fas", new ot(cpuStatus, cd1Var, cd1Var2, 0));
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("whitelist", "use");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "big_min_freq");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "middle_min_freq");
                xw0Var.x("freq", new String[]{cpuStatus.clusters.get(cd1Var.c).max_freq, cpuStatus.clusters.get(cd1Var2.c).max_freq});
                break;
            case 3:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.x("mode", new String[]{"balance"});
                if (cpuStatus != null) {
                    xw0Var.u("fas", new ot(cpuStatus, cd1Var, cd1Var2, 2));
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("whitelist", "use");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "big_min_freq");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "middle_min_freq");
                xw0Var.x("freq", new String[]{cpuStatus.clusters.get(cd1Var.c).max_freq, cpuStatus.clusters.get(cd1Var2.c).max_freq});
                break;
            case 5:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.x("mode", new String[]{"performance"});
                if (cpuStatus != null) {
                    xw0Var.u("fas", new ot(cpuStatus, cd1Var, cd1Var2, 4));
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("whitelist", "use");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "big_min_freq");
                xw0Var.o(cpuStatus.clusters.get(cd1Var.c).min_freq, "middle_min_freq");
                xw0Var.x("freq", new String[]{cpuStatus.clusters.get(cd1Var.c).max_freq, cpuStatus.clusters.get(cd1Var2.c).max_freq});
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.x("mode", new String[]{"*"});
                if (cpuStatus != null) {
                    xw0Var.u("fas", new ot(cpuStatus, cd1Var, cd1Var2, 6));
                    break;
                }
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((xw0) obj);
                break;
            case 1:
                a((xw0) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a((xw0) obj);
                break;
            case 3:
                a((xw0) obj);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                a((xw0) obj);
                break;
            case 5:
                a((xw0) obj);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
