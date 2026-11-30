package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class xf0 extends om1 implements as0 {
    public final /* synthetic */ Drawable g;
    public final /* synthetic */ ImageView h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf0(Drawable drawable, ImageView imageView, String str, kz kzVar) {
        super(2, kzVar);
        this.g = drawable;
        this.h = imageView;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new xf0(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Drawable drawable = this.g;
        if (drawable != null) {
            ImageView imageView = this.h;
            if (xk1.g(imageView.getTag(), this.i)) {
                imageView.setImageDrawable(drawable);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        xf0 xf0Var = (xf0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        xf0Var.e(ur1Var);
        return ur1Var;
    }
}
