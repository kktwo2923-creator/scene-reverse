package a;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class ti extends om1 implements as0 {
    public final /* synthetic */ vi g;
    public final /* synthetic */ lp h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti(vi viVar, lp lpVar, kz kzVar) {
        super(2, kzVar);
        this.g = viVar;
        this.h = lpVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ti(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        vi viVar = this.g;
        TextView textView = viVar.u;
        if (textView == null) {
            xk1.C1("itemTitle");
            throw null;
        }
        lp lpVar = this.h;
        textView.setText(lpVar.f353a);
        ImageView imageView = viVar.v;
        if (imageView != null) {
            imageView.setImageDrawable(lpVar.b);
            return ur1.f627a;
        }
        xk1.C1("itemIcon");
        throw null;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ti tiVar = (ti) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        tiVar.e(ur1Var);
        return ur1Var;
    }
}
