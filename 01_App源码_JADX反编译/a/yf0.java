package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class yf0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ zf0 h;
    public final /* synthetic */ ff1 i;
    public final /* synthetic */ ImageView j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf0(zf0 zf0Var, ff1 ff1Var, ImageView imageView, String str, kz kzVar) {
        super(2, kzVar);
        this.h = zf0Var;
        this.i = ff1Var;
        this.j = imageView;
        this.k = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new yf0(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            Drawable b2 = this.h.b2(this.i);
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            xf0 xf0Var = new xf0(b2, this.j, this.k, null);
            this.g = 1;
            if (q30.L1(y01Var, xf0Var, this) == m00Var) {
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
        return ((yf0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
