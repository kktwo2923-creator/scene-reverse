package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class yh extends om1 implements as0 {
    public final /* synthetic */ ImageView g;
    public final /* synthetic */ Drawable h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(ImageView imageView, Drawable drawable, kz kzVar) {
        super(2, kzVar);
        this.g = imageView;
        this.h = drawable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new yh(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.setImageDrawable(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        yh yhVar = (yh) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        yhVar.e(ur1Var);
        return ur1Var;
    }
}
