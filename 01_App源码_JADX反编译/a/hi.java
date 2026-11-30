package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.model.AppInfo;

/* loaded from: classes.dex */
public final class hi extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ii h;
    public final /* synthetic */ AppInfo i;
    public final /* synthetic */ fi j;
    public final /* synthetic */ fi k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi(ii iiVar, AppInfo appInfo, fi fiVar, fi fiVar2, String str, kz kzVar) {
        super(2, kzVar);
        this.h = iiVar;
        this.i = appInfo;
        this.j = fiVar;
        this.k = fiVar2;
        this.l = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hi(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            t40 c2 = this.h.h.c2(this.i.getPackageName());
            this.g = 1;
            obj = c2.o(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        Drawable drawable = (Drawable) obj;
        ImageView imageView = this.j.w;
        xk1.x(imageView);
        if (drawable != null && xk1.g(this.k.u, this.l)) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            gi giVar = new gi(imageView, drawable, null);
            this.g = 2;
            if (q30.L1(y01Var, giVar, this) == m00Var) {
                return m00Var;
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((hi) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
