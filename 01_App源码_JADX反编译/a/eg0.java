package a;

import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class eg0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ w51 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ String[] j;
    public final /* synthetic */ v80 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg0(w51 w51Var, String str, String[] strArr, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = w51Var;
        this.i = str;
        this.j = strArr;
        this.k = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new eg0(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            w51 w51Var = this.h;
            ag0 f = new n1(w51Var.f673a, 5).f(this.i, this.j);
            if (f.c) {
                str = null;
            } else if (xk1.g((String) f.d, "error")) {
                str = f.f22a;
                if (str.length() == 0) {
                    str = w51Var.f673a.getString(R.string.file_open_install_request_failed);
                    xk1.z(str, "context.getString(R.stri…n_install_request_failed)");
                }
            } else {
                String str2 = f.f22a;
                str = str2.length() == 0 ? f.b : str2;
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            dg0 dg0Var = new dg0(w51Var, this.k, str, null);
            this.g = 1;
            if (q30.L1(y01Var, dg0Var, this) == m00Var) {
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
        return ((eg0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
