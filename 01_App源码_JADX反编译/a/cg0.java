package a;

import android.content.Context;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class cg0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ w51 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ v80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg0(w51 w51Var, v80 v80Var, String str, kz kzVar) {
        super(2, kzVar);
        this.h = w51Var;
        this.i = str;
        this.j = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        String str = this.i;
        return new cg0(this.h, this.j, str, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String string;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            w51 w51Var = this.h;
            ag0 n = mz.n(am1.t2(xk1.s0(w51Var.f673a, R.raw.install_apk), "${APK}", this.i));
            if (n.c) {
                string = null;
            } else {
                boolean g = xk1.g((String) n.d, "error");
                Context context = w51Var.f673a;
                string = g ? context.getString(R.string.file_open_install_request_failed) : am1.d2(n.f22a, "INSTALL_FAILED_MISSING_SPLIT") ? context.getString(R.string.file_open_install_missing_split) : n.f22a;
            }
            y01 y01Var = a11.f10a;
            bg0 bg0Var = new bg0(w51Var, this.j, string, null);
            this.g = 1;
            if (q30.L1(y01Var, bg0Var, this) == m00Var) {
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
        return ((cg0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
