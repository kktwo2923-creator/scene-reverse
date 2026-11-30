package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.model.AppInfo;

/* loaded from: classes.dex */
public final class pi extends om1 implements as0 {
    public final /* synthetic */ qi g;
    public final /* synthetic */ AppInfo h;
    public final /* synthetic */ ImageView i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi(qi qiVar, AppInfo appInfo, ImageView imageView, int i, kz kzVar) {
        super(2, kzVar);
        this.g = qiVar;
        this.h = appInfo;
        this.i = imageView;
        this.j = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pi(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Drawable a2 = this.g.f.a2(this.h);
        if (a2 != null) {
            ImageView imageView = this.i;
            if (xk1.g(imageView.getTag(), new Integer(this.j))) {
                imageView.post(new ki(imageView, a2, 1));
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pi piVar = (pi) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        piVar.e(ur1Var);
        return ur1Var;
    }
}
