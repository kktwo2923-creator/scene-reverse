package a;

import com.omarea.Scene;
import com.omarea.model.LoginResponse;
import java.util.Locale;

/* loaded from: classes.dex */
public final class yq0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ zq0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq0(zq0 zq0Var, String str, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = zq0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new yq0(this.i, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        LoginResponse loginResponse;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            fq fqVar = Scene.e;
            ji1 ji1Var = new ji1(nv1.u());
            String str = this.h;
            xk1.A(str, "uid");
            jw0 n = ji1.n();
            if (n != null) {
                String concat = ga1.j().concat("/account-unbind");
                jw0 jw0Var = new jw0();
                Locale p = ji1Var.p();
                if (p != null) {
                    jw0Var.o(p.getLanguage(), "locale");
                }
                jw0Var.o(str, "uid");
                String str2 = "";
                jw0Var.o("", "password");
                jw0Var.o(n, "device_info");
                jw0 h = nu0.h(ji1Var, concat, jw0Var);
                try {
                    new LoginResponse();
                    Object f = up1.f(h, LoginResponse.class);
                    LoginResponse loginResponse2 = (LoginResponse) f;
                    String jw0Var2 = h != null ? h.toString() : null;
                    if (jw0Var2 != null) {
                        str2 = jw0Var2;
                    }
                    loginResponse2.setDetail(str2);
                    loginResponse = (LoginResponse) f;
                } catch (Exception unused) {
                    loginResponse = null;
                }
            } else {
                loginResponse = new LoginResponse();
                loginResponse.setError("无法获取设备标识");
            }
            y01 y01Var = a11.f10a;
            xq0 xq0Var = new xq0(this.i, loginResponse, null);
            this.g = 1;
            if (q30.L1(y01Var, xq0Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((yq0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
