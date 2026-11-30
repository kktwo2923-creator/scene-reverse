package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.model.AppInfo;

/* loaded from: classes.dex */
public final class li extends om1 implements as0 {
    public int g;
    public final /* synthetic */ mi h;
    public final /* synthetic */ AppInfo i;
    public final /* synthetic */ String j;
    public final /* synthetic */ ji k;
    public final /* synthetic */ ImageView l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(mi miVar, AppInfo appInfo, String str, ji jiVar, ImageView imageView, kz kzVar) {
        super(2, kzVar);
        this.h = miVar;
        this.i = appInfo;
        this.j = str;
        this.k = jiVar;
        this.l = imageView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new li(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        mi miVar = this.h;
        if (i == 0) {
            xk1.B1(obj);
            t40 c2 = miVar.h.c2(this.i.getPackageName());
            this.g = 1;
            obj = c2.o(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        Drawable drawable = (Drawable) obj;
        String str = this.j;
        if (drawable == null && (drawable = miVar.m.Z1(str)) == null) {
            drawable = miVar.j;
        }
        if (xk1.g(this.k.u, str)) {
            ImageView imageView = this.l;
            imageView.post(new ki(imageView, drawable, 0));
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((li) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
