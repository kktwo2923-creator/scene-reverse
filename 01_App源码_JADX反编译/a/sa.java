package a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.omarea.Scene;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class sa extends om1 implements as0 {
    public final /* synthetic */ ActivityFreezeApps g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(ActivityFreezeApps activityFreezeApps, kz kzVar) {
        super(2, kzVar);
        this.g = activityFreezeApps;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new sa(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        xk1.B1(obj);
        ActivityFreezeApps activityFreezeApps = this.g;
        ArrayList d = new sp(activityFreezeApps.getContext(), true).d(Boolean.FALSE, true);
        String str = Build.MANUFACTURER;
        xk1.z(str, "MANUFACTURER");
        Locale locale = Locale.getDefault();
        xk1.z(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if ((xk1.g(lowerCase, "oppo") || xk1.g(lowerCase, "realme") || xk1.g(lowerCase, "oneplus")) && Build.VERSION.SDK_INT >= 34) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            Iterator it = d.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                AppInfo appInfo = (AppInfo) next;
                if (appInfo.enabled.booleanValue()) {
                    Boolean bool = appInfo.suspended;
                    xk1.z(bool, "it.suspended");
                    if (bool.booleanValue()) {
                    }
                }
                arrayList2 = activityFreezeApps.freezeApps;
                if (!arrayList2.contains(appInfo.getPackageName())) {
                    ApplicationInfo applicationInfo = activityFreezeApps.getApplicationInfo();
                    xk1.z(applicationInfo, "applicationInfo");
                    if (!sp.h(applicationInfo)) {
                        arrayList.add(next);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            String[] stringArray = activityFreezeApps.getResources().getStringArray(R.array.config_frozen_apps);
            xk1.z(stringArray, "resources.getStringArray…array.config_frozen_apps)");
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = d.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (sq.Z1(stringArray, ((AppInfo) next2).getPackageName())) {
                    arrayList3.add(next2);
                }
            }
            arrayList = arrayList3;
        }
        PackageManager packageManager = activityFreezeApps.getPackageManager();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            AppInfo appInfo2 = (AppInfo) obj2;
            Boolean bool2 = appInfo2.enabled;
            if (!bool2.booleanValue()) {
                activityFreezeApps.enableApp(appInfo2);
            }
            try {
                boolean z = packageManager.getLaunchIntentForPackage(appInfo2.getPackageName()) != null;
                if (!bool2.booleanValue()) {
                    activityFreezeApps.disableApp(appInfo2);
                }
                if (z) {
                    arrayList4.add(obj2);
                }
            } catch (Exception unused) {
                if (!bool2.booleanValue()) {
                    activityFreezeApps.disableApp(appInfo2);
                }
            } catch (Throwable th) {
                if (!bool2.booleanValue()) {
                    activityFreezeApps.disableApp(appInfo2);
                }
                throw th;
            }
        }
        ArrayList arrayList5 = new ArrayList(sq.Y1(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((AppInfo) it3.next()).getPackageName());
        }
        List P2 = ww.P2(arrayList5);
        fq fqVar = Scene.e;
        nv1.M(new vp(activityFreezeApps, 29, P2));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        sa saVar = (sa) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        saVar.e(ur1Var);
        return ur1Var;
    }
}
