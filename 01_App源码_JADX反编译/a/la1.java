package a;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class la1 extends om1 implements as0 {
    public final /* synthetic */ ma1 g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la1(ma1 ma1Var, String str, kz kzVar) {
        super(2, kzVar);
        this.g = ma1Var;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new la1(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String g;
        Object c;
        xk1.B1(obj);
        ma1 ma1Var = this.g;
        ph1 ph1Var = new ph1(ma1Var.f370a);
        Context context = ph1Var.e;
        String str = null;
        try {
            ef1 ef1Var = new ef1(context.getPackageManager().getPackageInfo(context.getPackageName(), 0), 4, ph1Var);
            xw0 xw0Var = new xw0();
            ef1Var.i(xw0Var);
            g = ph1Var.g(xw0Var, ga1.j().concat("/cloud-scheduler-threads"));
            c = new wl(g).c();
        } catch (Exception unused) {
        }
        if (!(c instanceof hw0)) {
            xk1.N1(c, "JSONArray");
            throw null;
        }
        List list = ((hw0) c).f227a;
        str = g;
        if (str != null) {
            String str2 = sg0.f545a;
            byte[] bytes = str.getBytes(gv.f197a);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            sg0.i(ma1Var.f370a, this.h, bytes);
            f30 f30Var = f30.f142a;
            f30.A("version-update");
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        la1 la1Var = (la1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        la1Var.e(ur1Var);
        return ur1Var;
    }
}
