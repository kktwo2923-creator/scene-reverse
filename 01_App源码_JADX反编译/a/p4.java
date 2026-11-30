package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p4 extends tx0 implements wr0 {
    public static final p4 e = new p4(0);
    public static final p4 f = new p4(1);
    public static final p4 g = new p4(2);
    public static final p4 h = new p4(3);
    public static final p4 i = new p4(4);
    public static final p4 j = new p4(5);
    public static final p4 k = new p4(6);
    public static final p4 l = new p4(7);
    public static final p4 m = new p4(8);
    public static final p4 n = new p4(9);
    public static final p4 o = new p4(10);
    public static final p4 p = new p4(11);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p4(int i2) {
        super(1);
        this.d = i2;
    }

    public final String a(int i2) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (i2 <= -50) {
                    return "Auto";
                }
                return (i2 < 0 ? "" : "+") + i2 + "%";
            case 1:
                if (i2 <= -50) {
                    return "Auto";
                }
                return (i2 < 0 ? "" : "+") + i2 + "%";
            case 8:
                return String.valueOf(i2);
            case 9:
                return i2 + "(" + (i2 / 1024) + "MB)";
            case 10:
                return i2 + "(" + (i2 / 100.0f) + "%)";
            default:
                return dl1.d(i2 * 128, "MB");
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        int i2 = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                AppInfo appInfo = (AppInfo) obj;
                xk1.A(appInfo, "it");
                break;
            case 3:
                br1 br1Var = (br1) obj;
                xk1.A(br1Var, "node");
                Object obj2 = br1Var.e;
                xk1.y(obj2, "null cannot be cast to non-null type com.omarea.common.net.RootFileInfo");
                ArrayList<ff1> b = ((ff1) obj2).b("", true);
                ArrayList arrayList = new ArrayList(sq.Y1(b, 10));
                for (ff1 ff1Var : b) {
                    arrayList.add(new br1(ff1Var.b, ff1Var.d, ff1Var.f154a, ff1Var, 4));
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A((pb1) obj, "it");
                break;
            case 5:
                xw0 xw0Var = (xw0) obj;
                switch (i2) {
                    case 5:
                        xk1.A(xw0Var, "$this$$receiver");
                        xw0Var.o(1, "durationMS");
                        break;
                    default:
                        xk1.A(xw0Var, "$this$$receiver");
                        xw0Var.o(1, "durationMS");
                        break;
                }
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                y61 y61Var = (y61) obj;
                xk1.A(y61Var, "<name for destructuring parameter 0>");
                int intValue = ((Number) y61Var.c).intValue();
                int intValue2 = ((Number) y61Var.d).intValue();
                if (intValue == intValue2) {
                    break;
                } else {
                    break;
                }
            case 7:
                xw0 xw0Var2 = (xw0) obj;
                switch (i2) {
                    case 5:
                        xk1.A(xw0Var2, "$this$$receiver");
                        xw0Var2.o(1, "durationMS");
                        break;
                    default:
                        xk1.A(xw0Var2, "$this$$receiver");
                        xw0Var2.o(1, "durationMS");
                        break;
                }
        }
        return a(((Number) obj).intValue());
    }
}
