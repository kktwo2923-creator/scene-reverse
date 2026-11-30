package a;

import android.os.Build;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class de0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ fe0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de0(fe0 fe0Var, int i) {
        super(1);
        this.d = i;
        this.e = fe0Var;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        String str = "never";
        fe0 fe0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_install_boost), "title");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_install_boost_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", wz.o);
                break;
            case 1:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_freq_mgr_debug), "title");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_d_freq_mgr_debug_desc), "desc");
                xw0Var.o("never", "visible");
                xw0Var.u("field", wz.p);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_disabled), "label");
                xw0Var.o("", "value");
                break;
            case 3:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_ocr_cam), "label");
                xw0Var.o("ocr+camera", "value");
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_sc_game), "label");
                xw0Var.o("scene+game", "value");
                break;
            case 5:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_pwr_cam), "label");
                xw0Var.o("power+camera", "value");
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_wp_ap), "label");
                xw0Var.o("wxpay+alipay", "value");
                break;
            case 7:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_ws_as), "label");
                xw0Var.o("wxscan+ali_scan", "value");
                break;
            case 8:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_s_ai), "label");
                xw0Var.o("search+ai", "value");
                break;
            case 9:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("", "default");
                xw0Var.o("side_key_ext", "path");
                xw0Var.o("select", "type");
                xw0Var.o(new ww0(new de0(fe0Var, 2), new de0(fe0Var, 3), new de0(fe0Var, 4), new de0(fe0Var, 5), new de0(fe0Var, 6), new de0(fe0Var, 7), new de0(fe0Var, 8)), "options");
                break;
            default:
                xk1.A(xw0Var, "$this$arrayOf");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey), "title");
                xw0Var.o(fe0.a(fe0Var, R.string.schedule_env_skey_desc), "desc");
                if (xk1.g(Build.MANUFACTURER, "OnePlus")) {
                    f30 f30Var = f30.f142a;
                    if (xk1.g(f30.m("settings get global side_button"), "1")) {
                        str = "always";
                    }
                }
                xw0Var.o(str, "visible");
                xw0Var.u("field", new de0(fe0Var, 9));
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
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
