package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.omarea.vtools.R;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class bk {
    public static HashMap f;

    /* renamed from: a, reason: collision with root package name */
    public Object f49a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public bk() {
        this.f49a = "file:///android_asset/kr-script/executor.sh";
        this.b = "file:///android_asset/kr-script/pages/more.xml";
        this.c = "file:///android_asset/kr-script/pages/favorites.xml";
        this.d = "1";
        this.e = "";
    }

    public bk(Context context) {
        xk1.A(context, "context");
        this.f49a = context;
        String[] stringArray = context.getResources().getStringArray(R.array.config_games_blacklist);
        xk1.z(stringArray, "context.resources.getStr…y.config_games_blacklist)");
        this.b = stringArray;
        PackageManager packageManager = ((Context) this.f49a).getPackageManager();
        xk1.x(packageManager);
        this.c = packageManager;
        SharedPreferences sharedPreferences = ((Context) this.f49a).getSharedPreferences("games", 0);
        xk1.x(sharedPreferences);
        this.d = sharedPreferences;
        this.e = new String[]{"libunity.so", "libil2cpp.so", "libue4.so", "libue.so", "libunreal.so", "libcocos2djs.so", "libcocos2dcpp.so"};
    }

    public final String[] a() {
        List<ApplicationInfo> installedApplications = ((PackageManager) this.c).getInstalledApplications(0);
        xk1.z(installedApplications, "packageManager.getInstalledApplications(0)");
        ArrayList<String> arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : installedApplications) {
            xk1.z(applicationInfo, "info");
            if (d(applicationInfo) && !sq.Z1((String[]) this.b, applicationInfo.packageName)) {
                arrayList.add(applicationInfo.packageName);
            }
        }
        SharedPreferences.Editor edit = ((SharedPreferences) this.d).edit();
        for (String str : arrayList) {
            if (!((SharedPreferences) this.d).contains(str)) {
                edit.putBoolean(str, true);
            }
        }
        Iterator<T> it = ((SharedPreferences) this.d).getAll().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (sq.Z1((String[]) this.b, entry.getKey())) {
                edit.remove((String) entry.getKey());
            }
        }
        edit.apply();
        Set<Map.Entry<String, ?>> entrySet = ((SharedPreferences) this.d).getAll().entrySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : entrySet) {
            if (xk1.g(((Map.Entry) obj).getValue(), Boolean.TRUE)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((String) ((Map.Entry) it2.next()).getKey());
        }
        return (String[]) arrayList3.toArray(new String[0]);
    }

    public final void b(Context context) {
        if (f == null) {
            HashMap hashMap = new HashMap();
            f = hashMap;
            String str = "file:///android_asset/kr-script/executor.sh";
            hashMap.put("executor_core", "file:///android_asset/kr-script/executor.sh");
            f.put("page_list_config", "file:///android_asset/kr-script/pages/more.xml");
            f.put("favorite_config", "file:///android_asset/kr-script/pages/favorites.xml");
            f.put("allow_home_page", "1");
            String str2 = "file:///android_asset/kr-script/toolkit";
            f.put("toolkit_dir", "file:///android_asset/kr-script/toolkit");
            f.put("before_start_sh", "");
            try {
                InputStream open = context.getAssets().open("kr-script.conf");
                byte[] bArr = new byte[open.available()];
                open.read(bArr);
                for (String str3 : new String(bArr, Charset.defaultCharset()).split("\n")) {
                    String trim = str3.trim();
                    if (!trim.startsWith("#") && trim.contains("=")) {
                        int indexOf = trim.indexOf("=");
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 2, trim.length() - 1).trim();
                        f.remove(trim2);
                        f.put(trim2, trim3);
                    }
                }
            } catch (Exception unused) {
            }
            HashMap hashMap2 = f;
            if (hashMap2 != null && hashMap2.containsKey("executor_core")) {
                str = (String) f.get("executor_core");
            }
            HashMap hashMap3 = f;
            if (hashMap3 != null && hashMap3.containsKey("toolkit_dir")) {
                str2 = (String) f.get("toolkit_dir");
            }
            q30.w0(context, str, str2);
        }
    }

    public final Boolean c(String str) {
        xk1.A(str, "app");
        if (((SharedPreferences) this.d).contains(str)) {
            return Boolean.valueOf(((SharedPreferences) this.d).getBoolean(str, false));
        }
        try {
            ApplicationInfo applicationInfo = ((PackageManager) this.c).getApplicationInfo(str, 128);
            xk1.z(applicationInfo, "packageManager.getApplic…ageManager.GET_META_DATA)");
            boolean d = d(applicationInfo);
            ((SharedPreferences) this.d).edit().putBoolean(str, d).apply();
            return Boolean.valueOf(d);
        } catch (Exception unused) {
            ((SharedPreferences) this.d).edit().putBoolean(str, false).apply();
            return null;
        }
    }

    public final boolean d(ApplicationInfo applicationInfo) {
        File file;
        Set<String> keySet;
        if (sq.Z1((String[]) this.b, applicationInfo.packageName)) {
            return false;
        }
        String str = applicationInfo.sourceDir;
        xk1.z(str, "info.sourceDir");
        if (!am1.z2(str, "/data")) {
            return false;
        }
        boolean z = applicationInfo.category == 0 || (applicationInfo.flags & 33554432) == 33554432;
        Object obj = null;
        if (!z) {
            Intent launchIntentForPackage = ((PackageManager) this.c).getLaunchIntentForPackage(applicationInfo.packageName);
            ComponentName component = launchIntentForPackage != null ? launchIntentForPackage.getComponent() : null;
            if (component != null) {
                ActivityInfo activityInfo = ((PackageManager) this.c).getActivityInfo(component, 0);
                xk1.z(activityInfo, "packageManager.getActivityInfo(componentName, 0)");
                int i = activityInfo.screenOrientation;
                if (i == 0 || i == 6 || i == 8 || i == 11) {
                    z = true;
                }
            }
        }
        if (!z) {
            File[] listFiles = new File(applicationInfo.nativeLibraryDir).listFiles();
            if (listFiles != null) {
                int length = listFiles.length;
                for (int i2 = 0; i2 < length; i2++) {
                    file = listFiles[i2];
                    if (file != null) {
                        String[] strArr = (String[]) this.e;
                        String name = file.getName();
                        xk1.z(name, "it.name");
                        Locale locale = Locale.ENGLISH;
                        if (sq.Z1(strArr, dl1.l(locale, "ENGLISH", name, locale, "this as java.lang.String).toLowerCase(locale)"))) {
                            break;
                        }
                    }
                }
            }
            file = null;
            if (file != null) {
                return true;
            }
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null && (keySet = bundle.keySet()) != null) {
                Iterator<T> it = keySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str2 = (String) next;
                    if (str2 != null && am1.d2(str2, "game")) {
                        obj = next;
                        break;
                    }
                }
                obj = (String) obj;
            }
            if (obj != null) {
                return true;
            }
        }
        return z;
    }
}
