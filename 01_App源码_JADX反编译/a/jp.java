package a;

import android.content.ContentValues;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.os.Build;

/* loaded from: classes.dex */
public final class jp extends om1 implements as0 {
    public final /* synthetic */ ql g;
    public final /* synthetic */ PackageInfo h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp(ql qlVar, PackageInfo packageInfo, int i, kz kzVar) {
        super(2, kzVar);
        this.g = qlVar;
        this.h = packageInfo;
        this.i = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new jp(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Number num;
        long longVersionCode;
        xk1.B1(obj);
        ql qlVar = this.g;
        g3 g3Var = (g3) qlVar.f;
        PackageInfo packageInfo = this.h;
        try {
            Cursor rawQuery = g3Var.getWritableDatabase().rawQuery("select version from apps where package_name = ?", new String[]{packageInfo.packageName});
            r6 = rawQuery.moveToNext() ? rawQuery.getLong(0) : 0L;
            rawQuery.close();
        } catch (Exception e) {
            e.getMessage();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo.getLongVersionCode();
            num = new Long(longVersionCode);
        } else {
            num = new Integer(packageInfo.versionCode);
        }
        if (!(num instanceof Long) || r6 != num.longValue()) {
            PackageInfo packageInfo2 = ((PackageManager) qlVar.e).getPackageInfo(packageInfo.packageName, this.i);
            ((g3) qlVar.f).getWritableDatabase().delete("activities", "package_name = ?", new String[]{packageInfo.packageName});
            ActivityInfo[] activityInfoArr = packageInfo2.activities;
            if (activityInfoArr != null) {
                int length = activityInfoArr.length;
                int i = 0;
                while (i < length) {
                    ActivityInfo activityInfo = activityInfoArr[i];
                    CharSequence loadLabel = activityInfo.loadLabel((PackageManager) qlVar.e);
                    xk1.z(loadLabel, "activity.loadLabel(packageManager)");
                    g3 g3Var2 = (g3) qlVar.f;
                    StringBuilder sb = new StringBuilder();
                    sb.append((Object) loadLabel);
                    String sb2 = sb.toString();
                    g3Var2.getClass();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("name", activityInfo.name);
                    contentValues.put("package_name", activityInfo.packageName);
                    contentValues.put("exported", Integer.valueOf(activityInfo.exported ? 1 : 0));
                    contentValues.put("enabled", Integer.valueOf(activityInfo.isEnabled() ? 1 : 0));
                    contentValues.put("label", sb2);
                    g3Var2.getWritableDatabase().insert("activities", "name", contentValues);
                    i++;
                    activityInfoArr = activityInfoArr;
                }
            }
            ((g3) qlVar.f).getWritableDatabase().delete("services", "package_name = ?", new String[]{packageInfo.packageName});
            ServiceInfo[] serviceInfoArr = packageInfo2.services;
            if (serviceInfoArr != null) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    g3 g3Var3 = (g3) qlVar.f;
                    g3Var3.getClass();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("name", serviceInfo.name);
                    contentValues2.put("package_name", serviceInfo.packageName);
                    contentValues2.put("exported", Integer.valueOf(serviceInfo.exported ? 1 : 0));
                    contentValues2.put("enabled", Integer.valueOf(serviceInfo.isEnabled() ? 1 : 0));
                    g3Var3.getWritableDatabase().insert("services", "name", contentValues2);
                }
            }
            ((g3) qlVar.f).getWritableDatabase().delete("providers", "package_name = ?", new String[]{packageInfo.packageName});
            ProviderInfo[] providerInfoArr = packageInfo2.providers;
            if (providerInfoArr != null) {
                for (ProviderInfo providerInfo : providerInfoArr) {
                    g3 g3Var4 = (g3) qlVar.f;
                    g3Var4.getClass();
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("name", providerInfo.name);
                    contentValues3.put("package_name", providerInfo.packageName);
                    contentValues3.put("exported", Integer.valueOf(providerInfo.exported ? 1 : 0));
                    contentValues3.put("enabled", Integer.valueOf(providerInfo.isEnabled() ? 1 : 0));
                    contentValues3.put("authority", providerInfo.authority);
                    g3Var4.getWritableDatabase().insert("providers", "name", contentValues3);
                }
            }
            ((g3) qlVar.f).getWritableDatabase().delete("receivers", "package_name = ?", new String[]{packageInfo.packageName});
            ActivityInfo[] activityInfoArr2 = packageInfo2.receivers;
            if (activityInfoArr2 != null) {
                for (ActivityInfo activityInfo2 : activityInfoArr2) {
                    g3 g3Var5 = (g3) qlVar.f;
                    g3Var5.getClass();
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("name", activityInfo2.name);
                    contentValues4.put("package_name", activityInfo2.packageName);
                    contentValues4.put("exported", Integer.valueOf(activityInfo2.exported ? 1 : 0));
                    contentValues4.put("enabled", Integer.valueOf(activityInfo2.isEnabled() ? 1 : 0));
                    g3Var5.getWritableDatabase().insert("receivers", "name", contentValues4);
                }
            }
            g3 g3Var6 = (g3) qlVar.f;
            g3Var6.getWritableDatabase().delete("apps", "package_name = ?", new String[]{packageInfo.packageName});
            ContentValues contentValues5 = new ContentValues();
            contentValues5.put("package_name", packageInfo.packageName);
            contentValues5.put("version", Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
            g3Var6.getWritableDatabase().insert("apps", "", contentValues5);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        jp jpVar = (jp) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        jpVar.e(ur1Var);
        return ur1Var;
    }
}
