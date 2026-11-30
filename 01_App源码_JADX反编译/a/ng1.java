package a;

import com.omarea.Scene;
import com.omarea.model.ActivationCodeResponse;

/* loaded from: classes.dex */
public final class ng1 extends om1 implements as0 {
    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ng1(2, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ur1 ur1Var = ur1.f627a;
        xk1.B1(obj);
        try {
            fq fqVar = Scene.e;
            ActivationCodeResponse o = new ji1(nv1.u()).o();
            String str = null;
            if (o == null) {
                return null;
            }
            if (!o.getPass()) {
                return ur1Var;
            }
            xk1.o1(o.getCodeStr());
            xk1.p1(o.getType());
            String account = o.getAccount();
            if (account.length() != 0) {
                str = account;
            }
            xk1.v1("user_name", str);
            f30 f30Var = f30.f142a;
            String codeStr = o.getCodeStr();
            xk1.A(codeStr, "key");
            f30.e = codeStr;
            if (f30.x != 3) {
                return ur1Var;
            }
            f30.g(codeStr);
            return ur1Var;
        } catch (Exception unused) {
            return ur1Var;
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ng1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
