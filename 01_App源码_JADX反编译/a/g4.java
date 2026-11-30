package a;

import android.widget.LinearLayout;
import com.omarea.vtools.activities.ActivityAppContents;

/* loaded from: classes.dex */
public final class g4 extends om1 implements as0 {
    public final /* synthetic */ ActivityAppContents g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(ActivityAppContents activityAppContents, kz kzVar) {
        super(2, kzVar);
        this.g = activityAppContents;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new g4(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityAppContents.q;
        ActivityAppContents activityAppContents = this.g;
        activityAppContents.getClass();
        ((LinearLayout) activityAppContents.h.a(ActivityAppContents.q[4])).setVisibility(8);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        g4 g4Var = (g4) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        g4Var.e(ur1Var);
        return ur1Var;
    }
}
