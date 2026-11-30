package a;

import com.omarea.Scene;
import com.omarea.model.AppInfo;
import com.omarea.vtools.activities.ActivityAppConfig2;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class z3 extends om1 implements as0 {
    public final /* synthetic */ ActivityAppConfig2 g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(ActivityAppConfig2 activityAppConfig2, boolean z, kz kzVar) {
        super(2, kzVar);
        this.g = activityAppConfig2;
        this.h = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new z3(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        int i;
        ArrayList arrayList;
        xk1.B1(obj);
        ActivityAppConfig2 activityAppConfig2 = this.g;
        activityAppConfig2.r = true;
        int i2 = 0;
        if (this.h || (arrayList = activityAppConfig2.l) == null || arrayList.size() == 0) {
            activityAppConfig2.l = new ArrayList();
            sp spVar = activityAppConfig2.k;
            if (spVar == null) {
                xk1.C1("appListHelper");
                throw null;
            }
            activityAppConfig2.l = spVar.d(null, false);
        }
        activityAppConfig2.p();
        String obj2 = activityAppConfig2.p().getText().toString();
        Locale locale = Locale.getDefault();
        xk1.z(locale, "getDefault()");
        String lowerCase = obj2.toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        boolean z = lowerCase.length() > 0;
        String value = activityAppConfig2.q().getValue();
        if (value == null) {
            value = "*";
        }
        String value2 = activityAppConfig2.r().getValue();
        if (value2 == null) {
            value2 = "*";
        }
        activityAppConfig2.m = new ArrayList();
        ArrayList arrayList2 = activityAppConfig2.l;
        xk1.x(arrayList2);
        int size = arrayList2.size();
        for (0; i < size; i + 1) {
            ArrayList arrayList3 = activityAppConfig2.l;
            xk1.x(arrayList3);
            Object obj3 = arrayList3.get(i);
            xk1.z(obj3, "installedList!![i]");
            AppInfo appInfo = (AppInfo) obj3;
            activityAppConfig2.v(appInfo);
            String packageName = appInfo.getPackageName();
            if (z) {
                Locale locale2 = Locale.getDefault();
                xk1.z(locale2, "getDefault()");
                String lowerCase2 = packageName.toLowerCase(locale2);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (!am1.d2(lowerCase2, lowerCase)) {
                    String str = appInfo.getAppName().toString();
                    Locale locale3 = Locale.getDefault();
                    xk1.z(locale3, "getDefault()");
                    String lowerCase3 = str.toLowerCase(locale3);
                    xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                    i = am1.d2(lowerCase3, lowerCase) ? 0 : i + 1;
                }
            }
            if (!xk1.g(value, "*")) {
                String string = activityAppConfig2.t().getString(packageName, "");
                xk1.x(string);
                if (!xk1.g(value, string)) {
                }
            }
            if (!xk1.g(value2, "*")) {
                CharSequence charSequence = appInfo.path;
                xk1.z(charSequence, "item.path");
                if (!am1.y2(charSequence, value2)) {
                }
            }
            ArrayList arrayList4 = activityAppConfig2.m;
            xk1.x(arrayList4);
            arrayList4.add(appInfo);
        }
        ArrayList arrayList5 = activityAppConfig2.m;
        xk1.x(arrayList5);
        uw.q2(arrayList5, new y3(c4.e, i2));
        fq fqVar = Scene.e;
        nv1.M(new x3(activityAppConfig2, 2));
        activityAppConfig2.r = false;
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        z3 z3Var = (z3) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        z3Var.e(ur1Var);
        return ur1Var;
    }
}
