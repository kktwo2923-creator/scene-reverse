package a;

import android.content.Context;
import com.omarea.Scene;
import com.omarea.model.LoginResponse;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class s90 extends om1 implements as0 {
    public Throwable g;
    public int h;
    public final /* synthetic */ hm1 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s90(hm1 hm1Var, String str, String str2, kz kzVar) {
        super(2, kzVar);
        this.i = hm1Var;
        this.j = str;
        this.k = str2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new s90(this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str = this.j;
        m00 m00Var = m00.c;
        int i = this.h;
        hm1 hm1Var = this.i;
        try {
            try {
            } catch (Exception unused) {
                fq fqVar = Scene.e;
                String string = ((Context) hm1Var.d).getString(R.string.user_not_response);
                xk1.z(string, "context.getString(R.string.user_not_response)");
                nv1.Y(string, 0);
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                r90 r90Var = new r90(hm1Var, null);
                this.h = 3;
                if (q30.L1(y01Var, r90Var, this) == m00Var) {
                    return m00Var;
                }
            }
            if (i == 0) {
                xk1.B1(obj);
                LoginResponse q = new ji1((Context) hm1Var.d).q(str, this.k);
                if (q == null) {
                    fq fqVar2 = Scene.e;
                    String string2 = ((Context) hm1Var.d).getString(R.string.user_not_response);
                    xk1.z(string2, "context.getString(R.string.user_not_response)");
                    nv1.Y(string2, 0);
                } else if (q.getPass()) {
                    fq fqVar3 = Scene.e;
                    String string3 = ((Context) hm1Var.d).getString(R.string.user_login_ok);
                    xk1.z(string3, "context.getString(R.string.user_login_ok)");
                    nv1.Y(string3, 0);
                    u80 u80Var = (u80) hm1Var.f;
                    if (u80Var != null) {
                        u80Var.a();
                    }
                    hm1Var.f = null;
                    n90 n90Var = (n90) hm1Var.e;
                    boolean activated = q.getActivated();
                    this.h = 1;
                    if (((sg) n90Var).a(str, this, activated) == m00Var) {
                        return m00Var;
                    }
                } else if (q.getError().length() > 0) {
                    fq fqVar4 = Scene.e;
                    nv1.Y(q.getError(), 0);
                } else {
                    fq fqVar5 = Scene.e;
                    String string4 = ((Context) hm1Var.d).getString(R.string.user_login_failure);
                    xk1.z(string4, "context.getString(R.string.user_login_failure)");
                    nv1.Y(string4, 0);
                }
            } else {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        xk1.B1(obj);
                        return ur1.f627a;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = this.g;
                    xk1.B1(obj);
                    throw th;
                }
                xk1.B1(obj);
            }
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            r90 r90Var2 = new r90(hm1Var, null);
            this.h = 2;
            if (q30.L1(y01Var2, r90Var2, this) == m00Var) {
                return m00Var;
            }
            return ur1.f627a;
        } catch (Throwable th2) {
            j40 j40Var3 = za0.f763a;
            y01 y01Var3 = a11.f10a;
            r90 r90Var3 = new r90(hm1Var, null);
            this.g = th2;
            this.h = 4;
            if (q30.L1(y01Var3, r90Var3, this) == m00Var) {
                return m00Var;
            }
            throw th2;
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((s90) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
