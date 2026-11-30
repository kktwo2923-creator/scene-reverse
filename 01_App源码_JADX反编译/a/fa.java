package a;

import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.model.AppInfo;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class fa extends om1 implements as0 {
    public final /* synthetic */ ActivityFpsSessions g;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(ActivityFpsSessions activityFpsSessions, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSessions;
        this.h = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fa(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityFpsSessions activityFpsSessions = this.g;
        boolean isDestroyed = activityFpsSessions.isDestroyed();
        ur1 ur1Var = ur1.f627a;
        if (isDestroyed) {
            return ur1Var;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        gu1 gu1Var = activityFpsSessions.n;
        if (size > 0) {
            ((TextView) gu1Var.a(ActivityFpsSessions.t[10])).setVisibility(8);
            activityFpsSessions.t().setVisibility(0);
            RecyclerView t = activityFpsSessions.t();
            gl glVar = new gl(activityFpsSessions.getContext(), arrayList);
            glVar.o = activityFpsSessions;
            glVar.p = new ha(activityFpsSessions);
            t.setAdapter(glVar);
            sp spVar = new sp(activityFpsSessions.getContext(), true);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(((FpsWatchSession) it.next()).packageName);
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str = (String) next;
                if (!xk1.g(str, "android") && str != null) {
                    arrayList4.add(next);
                }
            }
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            AppInfo appInfo = new AppInfo();
            appInfo.setPackageName("android");
            arrayList5.add(appInfo);
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                String str3 = (String) it4.next();
                AppInfo c = spVar.c(str3);
                if (c == null) {
                    c = new AppInfo();
                    c.setPackageName(str3);
                }
                arrayList5.add(c);
            }
            RecyclerView s = activityFpsSessions.s();
            activityFpsSessions.getContext();
            s.setLayoutManager(new GridLayoutManager(arrayList5.size()));
            RecyclerView s2 = activityFpsSessions.s();
            mi miVar = new mi(activityFpsSessions.getContext(), arrayList5);
            miVar.n = new ha(activityFpsSessions);
            s2.setAdapter(miVar);
        } else {
            activityFpsSessions.t().setVisibility(8);
            ((TextView) gu1Var.a(ActivityFpsSessions.t[10])).setVisibility(0);
        }
        activityFpsSessions.s = arrayList.size();
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((fa) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
