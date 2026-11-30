package a;

import android.content.ComponentName;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import com.omarea.vtools.activities.ActivityAppComponents;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class v3 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityAppComponents h;
    public final /* synthetic */ ComponentInfo i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ nj l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(ActivityAppComponents activityAppComponents, ComponentInfo componentInfo, String str, String str2, nj njVar, kz kzVar) {
        super(2, kzVar);
        this.h = activityAppComponents;
        this.i = componentInfo;
        this.j = str;
        this.k = str2;
        this.l = njVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new v3(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityAppComponents activityAppComponents = this.h;
            PackageManager packageManager = activityAppComponents.getPackageManager();
            ComponentInfo componentInfo = this.i;
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(componentInfo.packageName, componentInfo.name));
            if (componentEnabledSetting == 0 || componentEnabledSetting == 1) {
                String str = "pm disable " + componentInfo.packageName + "/" + componentInfo.name;
                xk1.A(str, "cmd");
                f30 f30Var = f30.f142a;
                f30.l(2000L, str);
            } else {
                String str2 = "pm enable " + componentInfo.packageName + "/" + componentInfo.name;
                xk1.A(str2, "cmd");
                f30 f30Var2 = f30.f142a;
                f30.l(2000L, str2);
            }
            String str3 = this.j;
            xk1.z(str3, "packageName");
            ArrayList r = activityAppComponents.r(str3, this.k);
            ArrayList arrayList = new ArrayList();
            Iterator it = r.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((ComponentInfo) next).isEnabled()) {
                    arrayList.add(next);
                }
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            u3 u3Var = new u3(this.l, r, null);
            this.g = 1;
            if (q30.L1(y01Var, u3Var, this) == m00Var) {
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
        return ((v3) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
