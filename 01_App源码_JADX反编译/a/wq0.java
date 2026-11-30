package a;

import android.view.View;
import com.omarea.Scene;
import com.omarea.model.LoginResponse;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class wq0 implements x90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f685a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zq0 c;

    public wq0(View view, zq0 zq0Var, String str) {
        this.f685a = view;
        this.b = str;
        this.c = zq0Var;
    }

    @Override // a.x90
    public final void a(String str) {
        LoginResponse loginResponse;
        xk1.A(str, "password");
        boolean z = ((SwitchOptionItemView) this.f685a.findViewById(R.id.force)).i;
        fq fqVar = Scene.e;
        ji1 ji1Var = new ji1(nv1.u());
        String str2 = this.b;
        xk1.A(str2, "uid");
        jw0 n = ji1.n();
        f30 f30Var = f30.f142a;
        String o = f30.o();
        if (n != null) {
            String concat = ga1.j().concat("/account-set-main");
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
            jw0Var.o(n, "device_info");
            jw0Var.q("complement", z);
            jw0 h = nu0.h(ji1Var, concat, jw0Var);
            if (h != null) {
                try {
                    new LoginResponse();
                    Object f = up1.f(h, LoginResponse.class);
                    String jw0Var2 = h.toString();
                    xk1.z(jw0Var2, "response.toString()");
                    ((LoginResponse) f).setDetail(jw0Var2);
                    loginResponse = (LoginResponse) f;
                } catch (Exception unused) {
                }
            }
            loginResponse = null;
        } else {
            loginResponse = new LoginResponse();
            loginResponse.setError("无法获取设备标识");
        }
        if (loginResponse != null) {
            if (!loginResponse.getPass()) {
                fq fqVar2 = Scene.e;
                nv1.Y("@_@: " + loginResponse.getError(), 0);
                return;
            }
            ex0[] ex0VarArr = zq0.v0;
            zq0 zq0Var = this.c;
            zq0Var.Z();
            fq fqVar3 = Scene.e;
            nv1.Y("OK ^_^", 0);
            q30.K0(q30.b(za0.b), null, new vq0(zq0Var, null), 3);
        }
    }
}
