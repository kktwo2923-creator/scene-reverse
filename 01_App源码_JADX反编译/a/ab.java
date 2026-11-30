package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ab extends om1 implements as0 {
    public final /* synthetic */ ActivityFreezeApps g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(ActivityFreezeApps activityFreezeApps, kz kzVar) {
        super(2, kzVar);
        this.g = activityFreezeApps;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ab(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ArrayList arrayList;
        xk1.B1(obj);
        ActivityFreezeApps activityFreezeApps = this.g;
        arrayList = activityFreezeApps.freezeApps;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            xk1.z(str, "it");
            activityFreezeApps.enableApp(str);
            activityFreezeApps.disableApp(str);
        }
        fq fqVar = Scene.e;
        nv1.M(new ja(activityFreezeApps, 10));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ab abVar = (ab) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        abVar.e(ur1Var);
        return ur1Var;
    }
}
