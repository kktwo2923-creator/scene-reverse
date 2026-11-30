package a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class sp {

    /* renamed from: a, reason: collision with root package name */
    public final Context f554a;
    public final boolean b;
    public final PackageManager c;

    public sp(Context context, boolean z) {
        xk1.A(context, "context");
        this.f554a = context;
        this.b = z;
        PackageManager packageManager = context.getPackageManager();
        xk1.z(packageManager, "context.packageManager");
        this.c = packageManager;
    }

    public static boolean b(String str) {
        return am1.d2(str, ".overlay") || am1.d2(str, "com.android.theme.color") || am1.d2(str, "com.android.theme.icon");
    }

    public static boolean h(ApplicationInfo applicationInfo) {
        return (applicationInfo.flags & 128) != 0;
    }

    public final String a(PackageInfo packageInfo) {
        try {
            PackageInfo packageInfo2 = this.c.getPackageInfo(packageInfo.packageName, 0);
            if (packageInfo2 == null) {
                return "";
            }
            int i = packageInfo.versionCode;
            int i2 = packageInfo2.versionCode;
            Context context = this.f554a;
            if (i == i2) {
                return context.getString(R.string.apps_tag_installed) + " ";
            }
            if (i > i2) {
                return context.getString(R.string.apps_tag_old_installed) + " ";
            }
            return context.getString(R.string.apps_tag_new_installed) + " ";
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public final AppInfo c(String str) {
        xk1.A(str, "packageName");
        try {
            ApplicationInfo applicationInfo = this.c.getApplicationInfo(str, 8192);
            xk1.z(applicationInfo, "packageManager.getApplic…TCH_UNINSTALLED_PACKAGES)");
            return e(applicationInfo, null, false);
        } catch (Exception unused) {
            return null;
        }
    }

    public final ArrayList d(Boolean bool, boolean z) {
        List<ApplicationInfo> installedApplications = this.c.getInstalledApplications(0);
        xk1.z(installedApplications, "packageManager.getInstalledApplications(0)");
        ArrayList arrayList = new ArrayList();
        int size = installedApplications.size();
        for (int i = 0; i < size; i++) {
            ApplicationInfo applicationInfo = installedApplications.get(i);
            xk1.z(applicationInfo, "applicationInfo");
            AppInfo e = e(applicationInfo, bool, z);
            if (e != null) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (b(r12) != false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AppInfo e(ApplicationInfo applicationInfo, Boolean bool, boolean z) {
        String str = applicationInfo.sourceDir;
        AppInfo appInfo = null;
        if (str != null) {
            if (z) {
                String str2 = applicationInfo.packageName;
                xk1.z(str2, "applicationInfo.packageName");
            }
            boolean z2 = true;
            AppInfo.AppType appType = (applicationInfo.flags & 1) != 0 ? (am1.d2(str, "data-app") || am1.d2(str, "del-app")) ? AppInfo.AppType.USER : AppInfo.AppType.SYSTEM : (am1.z2(str, "/data") || am1.d2(str, "del-app") || am1.d2(str, "data-app") || am1.d2(str, "preinstall") || (applicationInfo.flags & 262144) != 0) ? AppInfo.AppType.USER : AppInfo.AppType.SYSTEM;
            if ((xk1.g(bool, Boolean.FALSE) && appType == AppInfo.AppType.SYSTEM) || (xk1.g(bool, Boolean.TRUE) && appType == AppInfo.AppType.USER)) {
                return null;
            }
            File file = new File(applicationInfo.publicSourceDir);
            if (!file.exists()) {
                return null;
            }
            appInfo = AppInfo.getItem();
            PackageManager packageManager = this.c;
            CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
            StringBuilder sb = new StringBuilder();
            sb.append((Object) loadLabel);
            appInfo.setAppName(sb.toString());
            String str3 = applicationInfo.packageName;
            xk1.z(str3, "applicationInfo.packageName");
            appInfo.setPackageName(str3);
            appInfo.dir = file.getParent();
            appInfo.enabled = Boolean.valueOf(applicationInfo.enabled);
            appInfo.suspended = Boolean.valueOf((applicationInfo.flags & 1073741824) != 0);
            if (this.b) {
                appInfo.stateTags = g(applicationInfo);
            }
            appInfo.path = str;
            if (!h(applicationInfo) || (!am1.z2(str, "/data") && (applicationInfo.flags & 262144) == 0)) {
                z2 = false;
            }
            appInfo.updated = Boolean.valueOf(z2);
            appInfo.appType = appType;
            appInfo.targetSdkVersion = applicationInfo.targetSdkVersion;
            appInfo.minSdkVersion = applicationInfo.minSdkVersion;
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(applicationInfo.packageName, 0);
                appInfo.versionName = packageInfo.versionName;
                appInfo.versionCode = packageInfo.versionCode;
            } catch (Exception unused) {
            }
        }
        return appInfo;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:25|(1:27)(1:45)|28|(2:30|(8:32|33|(1:35)(1:43)|36|37|38|39|40))|44|33|(0)(0)|36|37|38|39|40) */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList f() {
        Object obj;
        boolean z;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        PackageManager packageManager = this.c;
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        xk1.z(queryIntentActivities, "packageManager.queryInte…Activities(mainIntent, 0)");
        ArrayList arrayList = new ArrayList();
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            ApplicationInfo applicationInfo = queryIntentActivities.get(i).activityInfo.applicationInfo;
            String str = applicationInfo.packageName;
            xk1.z(str, "applicationInfo.packageName");
            if (!b(str)) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (xk1.g(((AppInfo) obj).getPackageName(), applicationInfo.packageName)) {
                        break;
                    }
                }
                if (obj == null) {
                    if (xk1.g(null, Boolean.FALSE)) {
                        xk1.z(applicationInfo, "applicationInfo");
                        if (h(applicationInfo)) {
                        }
                    }
                    if (xk1.g(null, Boolean.TRUE)) {
                        xk1.z(applicationInfo, "applicationInfo");
                        if (!h(applicationInfo)) {
                        }
                    }
                    File file = new File(applicationInfo.publicSourceDir);
                    if (file.exists()) {
                        AppInfo item = AppInfo.getItem();
                        CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) loadLabel);
                        item.setAppName(sb.toString());
                        String str2 = applicationInfo.packageName;
                        xk1.z(str2, "applicationInfo.packageName");
                        item.setPackageName(str2);
                        item.dir = file.getParent();
                        item.enabled = Boolean.valueOf(applicationInfo.enabled);
                        item.suspended = Boolean.valueOf((applicationInfo.flags & 1073741824) != 0);
                        item.stateTags = g(applicationInfo);
                        item.path = applicationInfo.sourceDir;
                        if (h(applicationInfo)) {
                            String parent = file.getParent();
                            xk1.z(parent, "file.parent");
                            if (am1.z2(parent, "/data")) {
                                z = true;
                                item.updated = Boolean.valueOf(z);
                                item.appType = (applicationInfo.flags & 1) != 0 ? AppInfo.AppType.USER : AppInfo.AppType.SYSTEM;
                                PackageInfo packageInfo = packageManager.getPackageInfo(applicationInfo.packageName, 0);
                                item.versionName = packageInfo.versionName;
                                item.versionCode = packageInfo.versionCode;
                                arrayList.add(item);
                            }
                        }
                        z = false;
                        item.updated = Boolean.valueOf(z);
                        item.appType = (applicationInfo.flags & 1) != 0 ? AppInfo.AppType.USER : AppInfo.AppType.SYSTEM;
                        PackageInfo packageInfo2 = packageManager.getPackageInfo(applicationInfo.packageName, 0);
                        item.versionName = packageInfo2.versionName;
                        item.versionCode = packageInfo2.versionCode;
                        arrayList.add(item);
                    }
                }
            }
        }
        return arrayList;
    }

    public final String g(ApplicationInfo applicationInfo) {
        PackageManager packageManager = this.c;
        StringBuilder sb = new StringBuilder();
        String str = bx.f61a;
        try {
            boolean z = applicationInfo.enabled;
            Context context = this.f554a;
            if (!z) {
                sb.append(context.getString(R.string.apps_tag_frozen));
                sb.append(" ");
            }
            if ((applicationInfo.flags & 1073741824) != 0) {
                sb.append(context.getString(R.string.apps_tag_suspended));
                sb.append(" ");
            }
            if (h(applicationInfo)) {
                String str2 = applicationInfo.sourceDir;
                xk1.z(str2, "applicationInfo.sourceDir");
                if (am1.z2(str2, "/data")) {
                    sb.append(context.getString(R.string.apps_tag_system_app_updated));
                    sb.append(" ");
                }
            }
            String str3 = applicationInfo.packageName;
            String str4 = str + str3 + ".apk";
            if (new File(str4).exists()) {
                PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str4, 1);
                xk1.x(packageArchiveInfo);
                PackageInfo packageInfo = packageManager.getPackageInfo(applicationInfo.packageName, 0);
                if (packageInfo == null) {
                    return "";
                }
                int i = packageArchiveInfo.versionCode;
                int i2 = packageInfo.versionCode;
                if (i == i2) {
                    sb.append(context.getString(R.string.apps_tag_backed));
                    sb.append(" ");
                } else if (i > i2) {
                    sb.append(context.getString(R.string.apps_tag_below_backed));
                    sb.append(" ");
                } else {
                    sb.append(context.getString(R.string.apps_tag_above_backed));
                    sb.append(" ");
                }
            } else {
                if (new File(str + str3 + ".tar.gz").exists()) {
                    sb.append(context.getString(R.string.apps_tag_full_backed));
                    sb.append(" ");
                }
            }
        } catch (Exception unused) {
        }
        String sb2 = sb.toString();
        xk1.z(sb2, "stateTags.toString()");
        return am1.D2(sb2).toString();
    }
}
