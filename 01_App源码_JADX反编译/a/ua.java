package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ua extends om1 implements as0 {
    public final /* synthetic */ ActivityFreezeApps g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(ActivityFreezeApps activityFreezeApps, kz kzVar) {
        super(2, kzVar);
        this.g = activityFreezeApps;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ua(this.g, kzVar);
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
            activityFreezeApps.disableApp(str);
        }
        fq fqVar = Scene.e;
        nv1.M(new ja(activityFreezeApps, 9));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ua uaVar = (ua) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        uaVar.e(ur1Var);
        return ur1Var;
    }
}
