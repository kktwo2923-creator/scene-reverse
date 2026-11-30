package a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class t4 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityAppRetrieve h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(ActivityAppRetrieve activityAppRetrieve, kz kzVar) {
        super(2, kzVar);
        this.h = activityAppRetrieve;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new t4(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityAppRetrieve activityAppRetrieve = this.h;
            Context context = activityAppRetrieve.getContext();
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            for (PackageInfo packageInfo : packageManager.getInstalledPackages(8192)) {
                try {
                    try {
                        packageManager.getApplicationInfo(packageInfo.packageName, 0);
                    } catch (Exception unused) {
                        arrayList.add(packageManager.getApplicationInfo(packageInfo.packageName, 8192));
                    }
                } catch (Exception unused2) {
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ApplicationInfo applicationInfo = (ApplicationInfo) it.next();
                xk1.z(applicationInfo, "it");
                ex0[] ex0VarArr = ActivityAppRetrieve.k;
                arrayList2.add(activityAppRetrieve.q(applicationInfo));
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            s4 s4Var = new s4(activityAppRetrieve, arrayList2, null);
            this.g = 1;
            if (q30.L1(y01Var, s4Var, this) == m00Var) {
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
        return ((t4) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
