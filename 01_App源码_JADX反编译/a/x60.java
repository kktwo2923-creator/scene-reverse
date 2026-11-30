package a;

import com.omarea.Scene;
import com.omarea.model.ExchangeResponse;
import com.omarea.vtools.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class x60 extends om1 implements as0 {
    public final /* synthetic */ c70 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ u80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x60(c70 c70Var, String str, boolean z, u80 u80Var, kz kzVar) {
        super(2, kzVar);
        this.g = c70Var;
        this.h = str;
        this.i = z;
        this.j = u80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new x60(this.g, this.h, this.i, this.j, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        ExchangeResponse exchangeResponse;
        ExchangeResponse exchangeResponse2;
        xk1.B1(obj);
        c70 c70Var = this.g;
        ji1 ji1Var = new ji1(c70Var.f70a);
        String str = this.h;
        xk1.A(str, "key");
        jw0 n = ji1.n();
        f30 f30Var = f30.f142a;
        String o = f30.o();
        if (n != null) {
            String concat = ga1.j().concat("/release-exchange");
            jw0 jw0Var = new jw0();
            Locale p = ji1Var.p();
            if (p != null) {
                jw0Var.o(p.getLanguage(), "locale");
            }
            jw0Var.o(str, "key");
            jw0Var.q("confirm", this.i);
            jw0Var.o(n, "device_info");
            if (o != null) {
                jw0Var.o(o, "scene_version");
            }
            jw0 h = nu0.h(ji1Var, concat, jw0Var);
            if (h != null) {
                try {
                    new ExchangeResponse();
                    Object f = up1.f(h, ExchangeResponse.class);
                    String jw0Var2 = h.toString();
                    xk1.z(jw0Var2, "response.toString()");
                    ((ExchangeResponse) f).setDetail(jw0Var2);
                    exchangeResponse = (ExchangeResponse) f;
                } catch (Exception unused) {
                }
                exchangeResponse2 = exchangeResponse;
                c70Var.e(false);
                if (exchangeResponse2 == null) {
                    fq fqVar = Scene.e;
                    nv1.M(new w1(this.g, this.j, this.h, exchangeResponse2, 6));
                } else {
                    fq fqVar2 = Scene.e;
                    String string = nv1.u().getString(R.string.license_no_response);
                    xk1.z(string, "Scene.context.getString(…ring.license_no_response)");
                    nv1.Y(string, 0);
                }
                return ur1.f627a;
            }
        }
        exchangeResponse = null;
        exchangeResponse2 = exchangeResponse;
        c70Var.e(false);
        if (exchangeResponse2 == null) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        x60 x60Var = (x60) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        x60Var.e(ur1Var);
        return ur1Var;
    }
}
