package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class v9 extends om1 implements as0 {
    public final /* synthetic */ ActivityFpsSession g;
    public final /* synthetic */ Drawable h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(ActivityFpsSession activityFpsSession, Drawable drawable, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSession;
        this.h = drawable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new v9(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityFpsSession.R0;
        ActivityFpsSession activityFpsSession = this.g;
        activityFpsSession.getClass();
        ((ImageView) activityFpsSession.q.a(ActivityFpsSession.R0[14])).setImageDrawable(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        v9 v9Var = (v9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        v9Var.e(ur1Var);
        return ur1Var;
    }
}
