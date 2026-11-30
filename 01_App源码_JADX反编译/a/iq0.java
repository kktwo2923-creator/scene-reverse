package a;

import com.omarea.Scene;
import com.omarea.model.DeviceBindInfo;
import com.omarea.model.LoginResponse;
import java.util.Locale;

/* loaded from: classes.dex */
public final class iq0 implements x90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f255a;
    public final /* synthetic */ ed1 b;

    public iq0(String str, ed1 ed1Var) {
        this.f255a = str;
        this.b = ed1Var;
    }

    @Override // a.x90
    public final void a(String str) {
        xk1.A(str, "password");
        fq fqVar = Scene.e;
        ji1 ji1Var = new ji1(nv1.u());
        Object obj = this.b.c;
        xk1.x(obj);
        jw0 item = ((DeviceBindInfo) obj).getItem();
        String str2 = this.f255a;
        xk1.A(str2, "uid");
        xk1.A(item, "deviceInfo");
        f30 f30Var = f30.f142a;
        String o = f30.o();
        String concat = ga1.j().concat("/account-unbind");
        jw0 jw0Var = new jw0();
        Locale p = ji1Var.p();
        if (p != null) {
            jw0Var.o(p.getLanguage(), "locale");
        }
        if (o != null) {
            jw0Var.o(o, "scene_version");
        }
        jw0Var.o(str2, "uid");
        jw0Var.o(ji1.r(str), "password");
        jw0Var.o(item, "device_info");
        jw0 h = nu0.h(ji1Var, concat, jw0Var);
        LoginResponse loginResponse = null;
        if (h != null) {
            try {
                new LoginResponse();
                Object f = up1.f(h, LoginResponse.class);
                LoginResponse loginResponse2 = (LoginResponse) f;
                String jw0Var2 = h.toString();
                if (jw0Var2 == null) {
                    jw0Var2 = "";
                }
                loginResponse2.setDetail(jw0Var2);
                loginResponse = (LoginResponse) f;
            } catch (Exception unused) {
            }
        }
        if (loginResponse == null || !loginResponse.getPass()) {
            return;
        }
        fq fqVar2 = Scene.e;
        nv1.Y("OK", 0);
    }
}
