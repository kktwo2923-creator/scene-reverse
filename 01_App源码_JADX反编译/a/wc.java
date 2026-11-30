package a;

import android.widget.LinearLayout;
import com.omarea.vtools.activities.ActivityModules;

/* loaded from: classes.dex */
public final class wc extends om1 implements as0 {
    public final /* synthetic */ ActivityModules g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc(ActivityModules activityModules, kz kzVar) {
        super(2, kzVar);
        this.g = activityModules;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new wc(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ActivityModules activityModules = this.g;
        xk1.B1(obj);
        try {
            ex0[] ex0VarArr = ActivityModules.o;
            activityModules.getClass();
            ((LinearLayout) activityModules.d.a(ActivityModules.o[0])).setVisibility(8);
            activityModules.s();
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        wc wcVar = (wc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        wcVar.e(ur1Var);
        return ur1Var;
    }
}
