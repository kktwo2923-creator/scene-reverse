package a;

import com.omarea.vtools.activities.ActivityPowerBench;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ee extends om1 implements as0 {
    public final /* synthetic */ ActivityPowerBench g;
    public final /* synthetic */ y61 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(ActivityPowerBench activityPowerBench, y61 y61Var, kz kzVar) {
        super(2, kzVar);
        this.g = activityPowerBench;
        this.h = y61Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ee(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        y61 y61Var = this.h;
        ActivityPowerBench.p(this.g, (x81) y61Var.c, (ArrayList) y61Var.d);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ee eeVar = (ee) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        eeVar.e(ur1Var);
        return ur1Var;
    }
}
