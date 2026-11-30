package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class wz extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public static final wz e = new wz(0);
    public static final wz f = new wz(1);
    public static final wz g = new wz(2);
    public static final wz h = new wz(3);
    public static final wz i = new wz(4);
    public static final wz j = new wz(5);
    public static final wz k = new wz(6);
    public static final wz l = new wz(7);
    public static final wz m = new wz(8);
    public static final wz n = new wz(9);
    public static final wz o = new wz(10);
    public static final wz p = new wz(11);
    public static final wz q = new wz(12);
    public static final wz r = new wz(13);
    public static final wz s = new wz(14);
    public static final wz t = new wz(15);
    public static final wz u = new wz(16);
    public static final wz v = new wz(17);
    public static final wz w = new wz(18);
    public static final wz x = new wz(19);
    public static final wz y = new wz(20);
    public static final wz z = new wz(21);
    public static final wz A = new wz(22);
    public static final wz B = new wz(23);
    public static final wz C = new wz(24);
    public static final wz D = new wz(25);
    public static final wz E = new wz(26);
    public static final wz F = new wz(27);
    public static final wz G = new wz(28);
    public static final wz H = new wz(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wz(int i2) {
        super(1);
        this.d = i2;
    }

    public final void a(xw0 xw0Var) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("1", "default");
                xw0Var.o("in_apps", "path");
                xw0Var.o("boolean", "type");
                break;
            case 1:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("gold_first", "path");
                xw0Var.o("boolean", "type");
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("1", "default");
                xw0Var.o("in_games", "path");
                xw0Var.o("boolean", "type");
                break;
            case 3:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("scx_enable", "path");
                xw0Var.o("boolean", "type");
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("ebpf_enhanced", "path");
                xw0Var.o("boolean", "type");
                break;
            case 5:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o(sq.Z1(new String[]{"sun", "canoe", "art"}, mz.w()) ? "1" : "0", "default");
                xw0Var.o("perf_notify", "path");
                xw0Var.o("boolean", "type");
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("1", "default");
                xw0Var.o("use_presets", "path");
                xw0Var.o("boolean", "type");
                break;
            case 7:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("", "default");
                xw0Var.o("blacklist", "path");
                xw0Var.o("apps", "type");
                break;
            case 8:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("disable_gameopt", "path");
                xw0Var.o("boolean", "type");
                break;
            case 9:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("launcher_boost", "path");
                xw0Var.o("boolean", "type");
                break;
            case 10:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("1", "default");
                xw0Var.o("install_boost", "path");
                xw0Var.o("boolean", "type");
                break;
            case 11:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("freq_mgr_debug", "path");
                xw0Var.o("boolean", "type");
                break;
            case 12:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o("Scene FAS", "label");
                xw0Var.o("fas", "value");
                break;
            case 13:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o("Scene FAS Lite", "label");
                xw0Var.o("fas_lite", "value");
                break;
            case 14:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o("FEAS | FAS | FASLite", "label");
                xw0Var.o("feas|fas|fas_lite", "value");
                break;
            case 15:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("fas", "default");
                xw0Var.o("fas_engine", "path");
                xw0Var.o("select", "type");
                xw0Var.o(new ww0(q, r, s), "options");
                break;
            case 16:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("target_fps_offset", "path");
                xw0Var.o("number", "type");
                xw0Var.o(-50, "min");
                xw0Var.o(10, "max");
                xw0Var.o("0", "default");
                break;
            case 17:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("fast_down_always", "path");
                xw0Var.o("boolean", "type");
                xw0Var.o("0", "default");
                break;
            case 18:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("download_detect", "path");
                xw0Var.o("boolean", "type");
                xw0Var.o("1", "default");
                break;
            case 19:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("load_detect", "path");
                xw0Var.o("number", "type");
                xw0Var.o(62, "min");
                xw0Var.o(85, "max");
                xw0Var.o("75", "default");
                break;
            case 20:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("margin_offset", "path");
                xw0Var.o("number", "type");
                xw0Var.o(-50, "min");
                xw0Var.o(100, "max");
                break;
            case 21:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("status_notify", "path");
                xw0Var.o("boolean", "type");
                xw0Var.o("0", "default");
                break;
            case 22:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("fas_trace", "path");
                xw0Var.o("boolean", "type");
                xw0Var.o("0", "default");
                break;
            case 23:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("proactive_reclaim", "path");
                xw0Var.o("boolean", "type");
                break;
            case 24:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("reclaim_ram_free", "path");
                xw0Var.o("number", "type");
                xw0Var.o("18", "default");
                xw0Var.o(12, "min");
                xw0Var.o(30, "max");
                break;
            case 25:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("reclaim_skip_cpu", "path");
                xw0Var.o("number", "type");
                xw0Var.o("70", "default");
                xw0Var.o(20, "min");
                xw0Var.o(100, "max");
                break;
            case 26:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("reclaim_skip_game", "path");
                xw0Var.o("boolean", "type");
                xw0Var.o("1", "default");
                break;
            case 27:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("proactive_kill", "path");
                xw0Var.o("boolean", "type");
                break;
            case 28:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("kill_ram_free", "path");
                xw0Var.o("number", "type");
                xw0Var.o("12", "default");
                xw0Var.o(7, "min");
                xw0Var.o(20, "max");
                break;
            default:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("kill_swap_free", "path");
                xw0Var.o("number", "type");
                xw0Var.o("3", "default");
                xw0Var.o(0, "min");
                xw0Var.o(10, "max");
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
            case 23:
                a((xw0) obj);
                break;
            case 24:
                a((xw0) obj);
                break;
            case 25:
                a((xw0) obj);
                break;
            case 26:
                a((xw0) obj);
                break;
            case 27:
                a((xw0) obj);
                break;
            case 28:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
