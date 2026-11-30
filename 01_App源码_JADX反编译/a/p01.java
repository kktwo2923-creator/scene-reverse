package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class p01 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ q01 h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p01(q01 q01Var, String str, kz kzVar) {
        super(2, kzVar);
        this.h = q01Var;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new p01(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            t40 Z1 = new pp(this.h.E, 0, 6, 0).Z1(this.i);
            this.g = 1;
            obj = Z1.o(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        lp lpVar = (lp) obj;
        Drawable drawable = lpVar.b;
        if (drawable != null) {
            this.h.c2(drawable, this.i);
            this.h.G.edit().putString(this.i, lpVar.f353a).apply();
        } else {
            q01 q01Var = this.h;
            Context context = q01Var.E;
            Object obj2 = gz.f201a;
            Drawable b = ez.b(context, R.drawable.process_android);
            xk1.x(b);
            q01Var.c2(b, this.i);
            SharedPreferences.Editor edit = this.h.G.edit();
            String str = this.i;
            edit.putString(str, str).apply();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((p01) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
