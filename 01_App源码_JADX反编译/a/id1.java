package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.List;

/* loaded from: classes.dex */
public final class id1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ld1 e;
    public final /* synthetic */ List f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ id1(ld1 ld1Var, List list, int i) {
        super(1);
        this.d = i;
        this.e = ld1Var;
        this.f = list;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        int i2 = 5;
        int i3 = 2;
        int i4 = 0;
        int i5 = 1;
        List list = this.f;
        ld1 ld1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_active), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_active_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new hd1(list, i4));
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_inactive), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_inactive_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new hd1(list, i5));
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_apps), "title");
                xw0Var.o(new ww0(new id1(ld1Var, list, i4), new id1(ld1Var, list, i5)), "items");
                break;
            case 3:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_gaming), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_gaming_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new hd1(list, i3));
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new id1(ld1Var, list, 3)), "items");
                break;
            case 5:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_battery_low), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_battery_low_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new hd1(list, 3));
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new id1(ld1Var, list, i2), new jd1(ld1Var, i4)), "items");
                break;
            case 7:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_standby), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_standby_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new hd1(list, 4));
                break;
            case 8:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_gesture), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_gesture_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new hd1(list, i2));
                break;
            case 9:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new id1(ld1Var, list, 7), new id1(ld1Var, list, 8)), "items");
                break;
            case 10:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_brightness_low), "title");
                xw0Var.o(ld1.a(ld1Var, R.string.rr_brightness_low_desc), "desc");
                xw0Var.o("always", "visible");
                xw0Var.u("field", new hd1(list, 6));
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(new ww0(new jd1(ld1Var, i5), new id1(ld1Var, list, 10)), "items");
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
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
