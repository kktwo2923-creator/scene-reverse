package a;

import com.omarea.model.AppInfo;
import com.omarea.vtools.activities.ActivityAppContents;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class j4 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityAppContents h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(ActivityAppContents activityAppContents, kz kzVar) {
        super(2, kzVar);
        this.h = activityAppContents;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new j4(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityAppContents activityAppContents = this.h;
            sp spVar = activityAppContents.n;
            if (spVar == null) {
                xk1.C1("appListHelper");
                throw null;
            }
            ArrayList d = spVar.d(null, false);
            ArrayList arrayList = new ArrayList();
            Iterator it = d.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                AppInfo appInfo = (AppInfo) next;
                if (!am1.z2(appInfo.getPackageName(), "com.android.overlay") && !am1.z2(appInfo.getPackageName(), "com.android.theme")) {
                    arrayList.add(next);
                }
            }
            activityAppContents.o = new ArrayList(arrayList);
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            i4 i4Var = new i4(activityAppContents, null);
            this.g = 1;
            if (q30.L1(y01Var, i4Var, this) == m00Var) {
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
        return ((j4) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
