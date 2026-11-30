package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class af0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ n1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af0(n1 n1Var, int i) {
        super(1);
        this.d = i;
        this.e = n1Var;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        n1 n1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.schedule_fas_engine, "title");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.t);
                break;
            case 1:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("governor_little", "path");
                xw0Var.o("auto", "default");
                xw0Var.o("select", "type");
                xw0Var.o(n1.b(n1Var), "options");
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_governor_l), "title");
                new rt();
                xw0Var.o(rt.d().size() >= 3 ? "always" : "never", "visible");
                xw0Var.u("field", new af0(n1Var, 1));
                break;
            case 3:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("governor_middle", "path");
                xw0Var.o("auto", "default");
                xw0Var.o("select", "type");
                xw0Var.o(n1.b(n1Var), "options");
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_governor_m, "title");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new af0(n1Var, 3));
                break;
            case 5:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("governor_prime", "path");
                xw0Var.o("auto", "default");
                xw0Var.o("select", "type");
                xw0Var.o(n1.b(n1Var), "options");
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_governor_p, "title");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new af0(n1Var, 5));
                break;
            case 7:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_clusters_all, "label");
                xw0Var.o("0", "value");
                break;
            case 8:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_clusters_m, "label");
                xw0Var.o("1", "value");
                break;
            case 9:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_clusters_p, "label");
                xw0Var.o("2", "value");
                break;
            case 10:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("target_cluster", "path");
                xw0Var.o("select", "type");
                xw0Var.o("0", "default");
                xw0Var.o(new ww0(new af0(n1Var, 7), new af0(n1Var, 8), new af0(n1Var, 9)), "options");
                break;
            case 11:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_fps_offset, "title");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.u);
                break;
            case 12:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_rt_adj_off, "label");
                xw0Var.o("0", "value");
                break;
            case 13:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_rt_adj_delay, "label");
                xw0Var.o("1", "value");
                break;
            case 14:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_rt_adj_tas, "label");
                xw0Var.o("2", "value");
                break;
            case 15:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_rt_adj_power, "label");
                xw0Var.o("3", "value");
                break;
            case 16:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_fast_down, "title");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_fast_down_desc), "desc");
                xw0Var.o("never", "visible");
                xw0Var.u("field", wz.v);
                break;
            case 17:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_download, "title");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_download_desc), "desc");
                xw0Var.o("never", "visible");
                xw0Var.u("field", wz.w);
                break;
            case 18:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_load_detect, "title");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_load_detect_desc), "desc");
                xw0Var.o("never", "visible");
                xw0Var.u("field", wz.x);
                break;
            case 19:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_margin_offset, "title");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_margin_offset_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.y);
                break;
            case 20:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_group_lite), "title");
                xw0Var.o(new ww0(new af0(n1Var, 19)), "items");
                break;
            case 21:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.fas_notify, "title");
                xw0Var.o(n1Var.q(R.string.fas_notify_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.z);
                break;
            case 22:
                dl1.q(xw0Var, "$this$$receiver", n1Var, R.string.scheduler_fas_trace, "title");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_trace_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.A);
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(n1Var.q(R.string.scheduler_fas_group_debug), "title");
                xw0Var.o(new ww0(new af0(n1Var, 21), new af0(n1Var, 22)), "items");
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
            case 7:
                a((xw0) obj);
                break;
            case 8:
                a((xw0) obj);
                break;
            case 9:
                a((xw0) obj);
                break;
            case 10:
                a((xw0) obj);
                break;
            case 11:
                a((xw0) obj);
                break;
            case 12:
                a((xw0) obj);
                break;
            case 13:
                a((xw0) obj);
                break;
            case 14:
                a((xw0) obj);
                break;
            case 15:
                a((xw0) obj);
                break;
            case 16:
                a((xw0) obj);
                break;
            case 17:
                a((xw0) obj);
                break;
            case 18:
                a((xw0) obj);
                break;
            case 19:
                a((xw0) obj);
                break;
            case 20:
                a((xw0) obj);
                break;
            case 21:
                a((xw0) obj);
                break;
            case 22:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
