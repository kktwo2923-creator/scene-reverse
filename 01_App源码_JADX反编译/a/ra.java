package a;

import com.omarea.model.AppInfo;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ra extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFreezeApps h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(ActivityFreezeApps activityFreezeApps, kz kzVar) {
        super(2, kzVar);
        this.h = activityFreezeApps;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ra(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ArrayList arrayList;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityFreezeApps activityFreezeApps = this.h;
            ArrayList f = new sp(activityFreezeApps.getContext(), true).f();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = f.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                arrayList = activityFreezeApps.freezeApps;
                if (!arrayList.contains(((AppInfo) next).getPackageName())) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                wh whVar = new wh();
                whVar.setAppName(appInfo.getAppName());
                whVar.setPackageName(appInfo.getPackageName());
                whVar.setSelected(false);
                arrayList3.add(whVar);
            }
            ArrayList arrayList4 = new ArrayList(arrayList3);
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            qa qaVar = new qa(activityFreezeApps, arrayList4, null);
            this.g = 1;
            if (q30.L1(y01Var, qaVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ra) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
