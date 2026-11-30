package a;

import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.List;

/* loaded from: classes.dex */
public final class ca extends om1 implements as0 {
    public final /* synthetic */ List g;
    public final /* synthetic */ ActivityFpsSessions h;
    public final /* synthetic */ ta1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(List list, ActivityFpsSessions activityFpsSessions, ta1 ta1Var, kz kzVar) {
        super(2, kzVar);
        this.g = list;
        this.h = activityFpsSessions;
        this.i = ta1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ca(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        List list = this.g;
        boolean z = !list.isEmpty();
        ActivityFpsSessions activityFpsSessions = this.h;
        if (z) {
            ex0[] ex0VarArr = ActivityFpsSessions.t;
            activityFpsSessions.p(list);
        }
        this.i.a();
        ex0[] ex0VarArr2 = ActivityFpsSessions.t;
        activityFpsSessions.q();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ca caVar = (ca) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        caVar.e(ur1Var);
        return ur1Var;
    }
}
