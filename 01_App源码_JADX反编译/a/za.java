package a;

import android.content.SharedPreferences;
import com.omarea.Scene;
import com.omarea.model.AppInfo;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class za extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFreezeApps h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ActivityFreezeApps activityFreezeApps, kz kzVar) {
        super(2, kzVar);
        this.h = activityFreezeApps;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new za(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        SharedPreferences sharedPreferences;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ActivityFreezeApps activityFreezeApps = this.h;
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                fv fvVar = new fv(activityFreezeApps.getContext(), 2);
                sharedPreferences = activityFreezeApps.shortConfig;
                if (sharedPreferences == null) {
                    xk1.C1("shortConfig");
                    throw null;
                }
                str = activityFreezeApps.sortDataKey;
                String string = sharedPreferences.getString(str, "");
                xk1.x(string);
                List w2 = am1.w2(string, new String[]{","}, 0, 6);
                activityFreezeApps.freezeApps = fvVar.e();
                arrayList = activityFreezeApps.freezeApps;
                int size = arrayList.size();
                arrayList2 = activityFreezeApps.freezeApps;
                if (arrayList2.size() > 1) {
                    uw.q2(arrayList2, new vs0(w2, size, 1));
                }
                fq fqVar = Scene.e;
                boolean t = nv1.t("freeze_icon_notify", false);
                ArrayList p0 = t ? xk1.p0(activityFreezeApps.getContext()) : new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                StringBuilder sb = new StringBuilder();
                sp spVar = new sp(activityFreezeApps.getContext(), true);
                ArrayList arrayList5 = new ArrayList();
                arrayList3 = activityFreezeApps.freezeApps;
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    xk1.z(str2, "it");
                    AppInfo c = spVar.c(str2);
                    if (c != null) {
                        arrayList5.add(c);
                        if (t && !p0.contains(str2)) {
                            arrayList4.add(c);
                            sb.append(c.getAppName());
                            sb.append("\n");
                        }
                    }
                }
                fvVar.close();
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                ya yaVar = new ya(this.h, arrayList5, arrayList4, sb, null);
                this.g = 1;
                if (q30.L1(y01Var, yaVar, this) == m00Var) {
                    return m00Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((za) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
