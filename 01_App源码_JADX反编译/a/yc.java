package a;

import com.omarea.vtools.activities.ActivityModules;

/* loaded from: classes.dex */
public final class yc extends om1 implements as0 {
    public final /* synthetic */ ActivityModules g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(ActivityModules activityModules, kz kzVar) {
        super(2, kzVar);
        this.g = activityModules;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new yc(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityModules.o;
        this.g.s();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        yc ycVar = (yc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ycVar.e(ur1Var);
        return ur1Var;
    }
}
