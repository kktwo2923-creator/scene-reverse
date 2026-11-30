package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.vtools.activities.ActivityThreadsStat;

/* loaded from: classes.dex */
public final class lh extends om1 implements as0 {
    public final /* synthetic */ ActivityThreadsStat g;
    public final /* synthetic */ Drawable h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh(ActivityThreadsStat activityThreadsStat, Drawable drawable, kz kzVar) {
        super(2, kzVar);
        this.g = activityThreadsStat;
        this.h = drawable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new lh(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityThreadsStat.v;
        ActivityThreadsStat activityThreadsStat = this.g;
        activityThreadsStat.getClass();
        ((ImageView) activityThreadsStat.k.a(ActivityThreadsStat.v[8])).setImageDrawable(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        lh lhVar = (lh) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        lhVar.e(ur1Var);
        return ur1Var;
    }
}
