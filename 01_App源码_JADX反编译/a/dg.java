package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class dg extends om1 implements as0 {
    public final /* synthetic */ ActivityStartSplash g;
    public final /* synthetic */ ActivityStartSplash h;
    public final /* synthetic */ Runnable i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg(ActivityStartSplash activityStartSplash, ActivityStartSplash activityStartSplash2, Runnable runnable, kz kzVar) {
        super(2, kzVar);
        this.g = activityStartSplash;
        this.h = activityStartSplash2;
        this.i = runnable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new dg(this.g, this.h, this.i, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0226, code lost:
    
        if (android.provider.Settings.System.canWrite(r2) == false) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013b  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        String str;
        boolean isExternalStorageManager;
        PackageInfo packageInfo;
        String[] strArr;
        String str2;
        String[] strArr2;
        xk1.B1(obj);
        f30 f30Var = f30.f142a;
        String str3 = "root";
        boolean g = xk1.g(f30.u(), "root");
        ActivityStartSplash activityStartSplash = this.g;
        if (g) {
            xk1.A(activityStartSplash, "context");
            int i = 0;
            SharedPreferences sharedPreferences = activityStartSplash.getSharedPreferences("GeneralPermissions", 0);
            StringBuilder sb = new StringBuilder();
            ArrayList h = xk1.h("android.permission.CHANGE_CONFIGURATION", "android.permission.WRITE_SECURE_SETTINGS", "android.permission.SYSTEM_ALERT_WINDOW");
            if (Build.VERSION.SDK_INT >= 33) {
                h.add("android.permission.POST_NOTIFICATIONS");
            }
            if (new ls1(activityStartSplash).a()) {
                new jw0(xk1.s0(activityStartSplash, R.raw.static_ops_map));
                PackageManager packageManager = activityStartSplash.getPackageManager();
                String packageName = activityStartSplash.getPackageName();
                xk1.z(packageName, "context.packageName");
                try {
                    packageInfo = packageManager.getPackageInfo(packageName, 4096);
                } catch (Exception unused) {
                    packageInfo = null;
                }
                if (packageInfo == null || (strArr2 = packageInfo.requestedPermissions) == null) {
                    strArr = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    int length = strArr2.length;
                    int i2 = 0;
                    while (i2 < length) {
                        String str4 = strArr2[i2];
                        xk1.z(str4, "it");
                        if (am1.z2(str4, "android.permission")) {
                            arrayList.add(str4);
                        }
                        i2++;
                        i = 0;
                    }
                    strArr = (String[]) arrayList.toArray(new String[i]);
                }
                if (strArr != null) {
                    for (String str5 : strArr) {
                        if (xk1.g(str5, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            str2 = str5;
                            break;
                        }
                    }
                }
                str2 = null;
                if (str2 != null) {
                    h.add("android.permission.MANAGE_EXTERNAL_STORAGE");
                }
            }
            Iterator it = h.iterator();
            while (it.hasNext()) {
                String str6 = (String) it.next();
                int hashCode = str6.hashCode();
                Iterator it2 = it;
                String str7 = str3;
                if (hashCode == -1925850455) {
                    if (str6.equals("android.permission.POST_NOTIFICATIONS")) {
                        if (q30.q(activityStartSplash, str6) != 0) {
                            if (!sharedPreferences.getBoolean("post_notification_granted", false)) {
                                sb.append("appops set " + activityStartSplash.getPackageName() + " POST_NOTIFICATION allow\n");
                                sb.append(dl1.j("pm grant ", activityStartSplash.getPackageName(), " ", str6, "\n"));
                                sharedPreferences.edit().putBoolean("post_notification_granted", true).apply();
                            }
                            it = it2;
                            str3 = str7;
                        }
                        it = it2;
                        str3 = str7;
                    }
                    if (q30.q(activityStartSplash, str6) != 0) {
                    }
                    it = it2;
                    str3 = str7;
                } else if (hashCode != -1813079487) {
                    if (hashCode == -1561629405 && str6.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                        if (!Settings.canDrawOverlays(activityStartSplash)) {
                            String substring = str6.substring(19);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(dl1.j("appops set ", activityStartSplash.getPackageName(), " ", substring, " allow\n"));
                        }
                        it = it2;
                        str3 = str7;
                    }
                    if (q30.q(activityStartSplash, str6) != 0) {
                        String substring2 = str6.substring(19);
                        xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                        sb.append(dl1.j("appops set ", activityStartSplash.getPackageName(), " ", substring2, " allow\n"));
                        sb.append(dl1.j("pm grant ", activityStartSplash.getPackageName(), " ", str6, "\n"));
                    }
                    it = it2;
                    str3 = str7;
                } else {
                    if (str6.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            isExternalStorageManager = Environment.isExternalStorageManager();
                            if (!isExternalStorageManager) {
                                dl1.u("appops set --uid ", activityStartSplash.getPackageName(), " MANAGE_EXTERNAL_STORAGE allow\n", sb);
                            }
                        }
                        it = it2;
                        str3 = str7;
                    }
                    if (q30.q(activityStartSplash, str6) != 0) {
                    }
                    it = it2;
                    str3 = str7;
                }
            }
            str = str3;
            if (q30.q(activityStartSplash, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") != 0) {
                dl1.u("dumpsys deviceidle whitelist +", activityStartSplash.getPackageName(), ";\n", sb);
            }
            if (sb.length() > 0) {
                String sb2 = sb.toString();
                xk1.z(sb2, "shellStr.toString()");
                f30 f30Var2 = f30.f142a;
                f30.k(sb2);
            }
        } else {
            str = "root";
        }
        fc0 fc0Var = ActivityStartSplash.q;
        ActivityStartSplash activityStartSplash2 = this.h;
        if (q30.q(activityStartSplash2.getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE") != 0 || q30.q(activityStartSplash2.getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            m6.c(activityStartSplash, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "android.permission.WAKE_LOCK", "android.permission.POST_NOTIFICATIONS"}, 17);
        } else if (Build.VERSION.SDK_INT >= 33 && q30.q(activityStartSplash2.getApplicationContext(), "android.permission.POST_NOTIFICATIONS") != 0) {
            m6.c(activityStartSplash, new String[]{"android.permission.POST_NOTIFICATIONS"}, 18);
        }
        Context applicationContext = activityStartSplash2.getApplicationContext();
        xk1.z(applicationContext, "applicationContext");
        f30 f30Var3 = f30.f142a;
        if (xk1.g(f30.u(), str)) {
            Context applicationContext2 = activityStartSplash2.getApplicationContext();
            xk1.z(applicationContext2, "applicationContext");
            String j = dl1.j("appops set ", applicationContext2.getPackageName(), " ACCESS_RESTRICTED_SETTINGS allow;appops set ", applicationContext2.getPackageName(), " WRITE_SETTINGS allow");
            xk1.A(j, "cmd");
            f30.l(2000L, j);
        }
        this.i.run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        dg dgVar = (dg) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        dgVar.e(ur1Var);
        return ur1Var;
    }
}
