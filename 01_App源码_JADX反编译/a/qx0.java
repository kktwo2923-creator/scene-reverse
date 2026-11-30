package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class qx0 extends tx0 implements wr0 {
    public static final qx0 e = new qx0(0);
    public static final qx0 f = new qx0(1);
    public static final qx0 g = new qx0(2);
    public static final qx0 h = new qx0(3);
    public static final qx0 i = new qx0(4);
    public static final qx0 j = new qx0(5);
    public static final qx0 k = new qx0(6);
    public static final qx0 l = new qx0(7);
    public static final qx0 m = new qx0(8);
    public static final qx0 n = new qx0(9);
    public static final qx0 o = new qx0(10);
    public static final qx0 p = new qx0(11);
    public static final qx0 q = new qx0(12);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx0(int i2) {
        super(1);
        this.d = i2;
    }

    public final void a(xw0 xw0Var) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("kill_mem_used", "path");
                xw0Var.o("number", "type");
                xw0Var.o("170", "default");
                xw0Var.o(120, "min");
                xw0Var.o(225, "max");
                break;
            case 1:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("", "default");
                xw0Var.o("blacklist", "path");
                xw0Var.o("apps", "type");
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("", "default");
                xw0Var.o("whitelist", "path");
                xw0Var.o("apps", "type");
                break;
            case 3:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("kswapd_boost", "path");
                xw0Var.o("boolean", "type");
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("debug", "path");
                xw0Var.o("boolean", "type");
                break;
            case 5:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("5", "default");
                xw0Var.o("low_battery_threshold", "path");
                xw0Var.o("number", "type");
                xw0Var.o(30, "max");
                xw0Var.o(0, "min");
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("brightness_threshold", "path");
                xw0Var.o("number", "type");
                xw0Var.o(100, "max");
                xw0Var.o(0, "min");
                break;
            case 7:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("900", "default");
                xw0Var.o("tap_delay", "path");
                xw0Var.o("number", "type");
                xw0Var.o(200, "step");
                xw0Var.o(5000, "max");
                xw0Var.o(400, "min");
                break;
            case 8:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("2000", "default");
                xw0Var.o("scroll_delay", "path");
                xw0Var.o("number", "type");
                xw0Var.o(200, "step");
                xw0Var.o(5000, "max");
                xw0Var.o(600, "min");
                break;
            case 9:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("240", "default");
                xw0Var.o("normal_peak_rr", "path");
                xw0Var.o("number", "type");
                xw0Var.o(5, "step");
                xw0Var.o(240, "max");
                xw0Var.o(60, "min");
                break;
            case 10:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("600", "default");
                xw0Var.o("oc_step_interval", "path");
                xw0Var.o("number", "type");
                xw0Var.o(100, "step");
                xw0Var.o(3000, "max");
                xw0Var.o(200, "min");
                break;
            case 11:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("0", "default");
                xw0Var.o("disable_ltpo", "path");
                xw0Var.o("boolean", "type");
                break;
            default:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("display_modes", "path");
                xw0Var.o("text", "type");
                xw0Var.o("-1 -1 -1", "default");
                xw0Var.o("High - Middle - Low", "hint");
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
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
