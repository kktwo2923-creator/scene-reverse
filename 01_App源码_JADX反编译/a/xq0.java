package a;

import com.omarea.Scene;
import com.omarea.model.LoginResponse;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class xq0 extends om1 implements as0 {
    public final /* synthetic */ zq0 g;
    public final /* synthetic */ LoginResponse h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq0(zq0 zq0Var, LoginResponse loginResponse, kz kzVar) {
        super(2, kzVar);
        this.g = zq0Var;
        this.h = loginResponse;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new xq0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = zq0.v0;
        zq0 zq0Var = this.g;
        zq0Var.V().a();
        LoginResponse loginResponse = this.h;
        if (loginResponse == null) {
            fq fqVar = Scene.e;
            String m = zq0Var.m(R.string.user_not_response);
            xk1.z(m, "getString(R.string.user_not_response)");
            nv1.Y(m, 0);
        } else if (loginResponse.getPass()) {
            fq fqVar2 = Scene.e;
            nv1.E().edit().remove("user_name").apply();
            if (zq0Var.C) {
                String m2 = zq0Var.m(R.string.user_log_out_ok);
                xk1.z(m2, "getString(R.string.user_log_out_ok)");
                nv1.Y(m2, 0);
            } else {
                zq0Var.Z();
            }
        } else {
            fq fqVar3 = Scene.e;
            nv1.Y(zq0Var.m(R.string.user_unbind_failure) + " " + loginResponse.getError(), 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        xq0 xq0Var = (xq0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        xq0Var.e(ur1Var);
        return ur1Var;
    }
}
