package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class jd1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ld1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd1(ld1 ld1Var, int i) {
        super(1);
        this.d = i;
        this.e = ld1Var;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        int i2 = 2;
        ld1 ld1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_battery_threshold), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_battery_threshold_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.j);
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_brightness_threshold), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_brightness_threshold_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.k);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_duration_tap), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_duration_tap_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.l);
                break;
            case 3:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_duration_scroll), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_duration_scroll_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.m);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new jd1(ld1Var, i2), new jd1(ld1Var, 3)), "items");
                break;
            case 5:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_normal_peak), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_normal_peak_desc), "desc");
                xw0Var.o(ld1Var.b > 120 ? "always" : "never", "visible");
                xw0Var.u("field", qx0.n);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_oc_step_interval), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_oc_step_interval_desc), "desc");
                xw0Var.o(ld1Var.b > 120 ? "always" : "never", "visible");
                xw0Var.u("field", qx0.o);
                break;
            case 7:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new jd1(ld1Var, 5), new jd1(ld1Var, 6)), "items");
                break;
            case 8:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_disable_ltpo), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_disable_ltpo_desc), "desc");
                xw0Var.o("never", "visible");
                xw0Var.u("field", qx0.p);
                break;
            case 9:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_display_modes), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_display_modes_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", qx0.q);
                break;
            case 10:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_144) + " (" + ld1Var.b + "Hz)", "label");
                xw0Var.o("peak", "value");
                break;
            case 11:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_120).concat(" (120Hz)"), "label");
                xw0Var.o("high", "value");
                break;
            case 12:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_90).concat(" (90Hz)"), "label");
                xw0Var.o("middle", "value");
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_60).concat(" (60Hz)"), "label");
                xw0Var.o("low", "value");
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
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
