package a;

import com.omarea.vtools.activities.ActivityOplusORMS;
import java.io.File;

/* loaded from: classes.dex */
public final class jd extends om1 implements as0 {
    public final /* synthetic */ ActivityOplusORMS g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(ActivityOplusORMS activityOplusORMS, String str, kz kzVar) {
        super(2, kzVar);
        this.g = activityOplusORMS;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new jd(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityOplusORMS.i;
        ActivityOplusORMS activityOplusORMS = this.g;
        activityOplusORMS.q().setText(this.h);
        activityOplusORMS.setTitle(new File(activityOplusORMS.f).getName());
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        jd jdVar = (jd) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        jdVar.e(ur1Var);
        return ur1Var;
    }
}
