package a;

import android.content.Context;
import com.omarea.Scene;
import com.omarea.model.ActivationCodeResponse;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class a70 extends om1 implements as0 {
    public ActivationCodeResponse g;
    public String h;
    public int i;
    public final /* synthetic */ c70 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a70(c70 c70Var, String str, boolean z, kz kzVar) {
        super(2, kzVar);
        this.j = c70Var;
        this.k = str;
        this.l = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new a70(this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ActivationCodeResponse o;
        String str;
        m00 m00Var = m00.c;
        int i = this.i;
        boolean z = this.l;
        c70 c70Var = this.j;
        if (i == 0) {
            xk1.B1(obj);
            Context applicationContext = c70Var.f70a.getApplicationContext();
            xk1.z(applicationContext, "activity.applicationContext");
            o = new ji1(applicationContext).o();
            c70Var.e(false);
            if (o != null) {
                c70Var.e(false);
                if (o.getPass()) {
                    String codeStr = o.getCodeStr();
                    xk1.o1(codeStr);
                    xk1.p1(o.getType());
                    String account = o.getAccount();
                    if (account.length() == 0) {
                        account = null;
                    }
                    xk1.v1("user_name", account);
                    if (!xk1.g(codeStr, this.k)) {
                        f30 f30Var = f30.f142a;
                        if (am1.d2(f30.g(codeStr), "success")) {
                            c3 c3Var = new c3(c70Var.f70a);
                            this.g = o;
                            this.h = codeStr;
                            this.i = 1;
                            if (c3Var.a(null, this) == m00Var) {
                                return m00Var;
                            }
                            str = codeStr;
                        }
                    }
                    if (!z) {
                        fq fqVar = Scene.e;
                        nv1.M(new v60(c70Var, 6));
                    }
                }
            } else {
                fq fqVar2 = Scene.e;
                String string = nv1.u().getString(R.string.license_no_response);
                xk1.z(string, "Scene.context.getString(…ring.license_no_response)");
                nv1.Y(string, 0);
            }
            return ur1.f627a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = this.h;
        o = this.g;
        xk1.B1(obj);
        if (!z) {
            fq fqVar3 = Scene.e;
            nv1.M(new v60(c70Var, 5));
        }
        fq fqVar4 = Scene.e;
        nv1.M(new yc0(c70Var, str, o, 24));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((a70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
