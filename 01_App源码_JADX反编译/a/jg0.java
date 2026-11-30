package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.List;

/* loaded from: classes.dex */
public final class jg0 extends tx0 implements wr0 {
    public final /* synthetic */ int d = 1;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ String j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg0(String str, boolean z, int i, int i2, int i3, String str2, String str3) {
        super(1);
        this.e = str;
        this.f = z;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = str2;
        this.k = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg0(List list, boolean z, int i, int i2, int i3, String str, String str2) {
        super(1);
        this.k = list;
        this.f = z;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.e = str;
        this.j = str2;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        Object obj = this.k;
        String str = this.j;
        int i2 = this.i;
        int i3 = this.h;
        int i4 = this.g;
        boolean z = this.f;
        String str2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.v("apps", (List) obj);
                xw0Var.o(Boolean.valueOf(z), "direct");
                xw0Var.o(Integer.valueOf(i4), "port");
                xw0Var.o(Integer.valueOf(i3), "band");
                xw0Var.o(Integer.valueOf(i2), "bandWidth");
                xw0Var.o(str2, "passphrase");
                xw0Var.o(str, "securityType");
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o(str2, "folder");
                xw0Var.o(Boolean.valueOf(z), "direct");
                xw0Var.o(Integer.valueOf(i4), "port");
                xw0Var.o(Integer.valueOf(i3), "band");
                xw0Var.o(Integer.valueOf(i2), "bandWidth");
                xw0Var.o(str, "passphrase");
                xw0Var.o((String) obj, "securityType");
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
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
