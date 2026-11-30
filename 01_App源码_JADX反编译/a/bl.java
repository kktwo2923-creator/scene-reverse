package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.model.AppInfo;

/* loaded from: classes.dex */
public final class bl extends om1 implements as0 {
    public final /* synthetic */ cl g;
    public final /* synthetic */ AppInfo h;
    public final /* synthetic */ ImageView i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(cl clVar, AppInfo appInfo, ImageView imageView, int i, kz kzVar) {
        super(2, kzVar);
        this.g = clVar;
        this.h = appInfo;
        this.i = imageView;
        this.j = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new bl(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Drawable a2 = this.g.e.a2(this.h);
        if (a2 != null) {
            ImageView imageView = this.i;
            if (xk1.g(imageView.getTag(), new Integer(this.j))) {
                imageView.post(new ki(imageView, a2, 2));
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        bl blVar = (bl) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        blVar.e(ur1Var);
        return ur1Var;
    }
}
