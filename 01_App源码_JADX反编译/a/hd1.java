package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.List;

/* loaded from: classes.dex */
public final class hd1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ List e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd1(List list, int i) {
        super(1);
        this.d = i;
        this.e = list;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        List list = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("high", "default");
                xw0Var.o("apps_default", "path");
                xw0Var.o("select", "type");
                xw0Var.v("options", list);
                break;
            case 1:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("low", "default");
                xw0Var.o("apps_inactive", "path");
                xw0Var.o("select", "type");
                xw0Var.v("options", list);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("high", "default");
                xw0Var.o("games_default", "path");
                xw0Var.o("select", "type");
                xw0Var.v("options", list);
                break;
            case 3:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("low", "default");
                xw0Var.o("low_battery_mode", "path");
                xw0Var.o("select", "type");
                xw0Var.v("options", list);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("high", "default");
                xw0Var.o("screen_off", "path");
                xw0Var.o("select", "type");
                xw0Var.v("options", list);
                break;
            case 5:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("high", "default");
                xw0Var.o("gesture", "path");
                xw0Var.o("select", "type");
                xw0Var.v("options", list);
                break;
            default:
                xk1.A(xw0Var, "$this$null");
                xw0Var.o("high", "default");
                xw0Var.o("low_brightness", "path");
                xw0Var.o("select", "type");
                xw0Var.v("options", list);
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
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
