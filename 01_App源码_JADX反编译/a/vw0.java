package a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class vw0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f664a;
    public final String b;

    public vw0(Context context, String str) {
        this.f664a = context;
        this.b = str;
    }

    public static jw0 a(vw0 vw0Var, jw0 jw0Var) {
        if (!xk1.g("booster_config", "booster_config")) {
            return jw0Var;
        }
        String jw0Var2 = jw0Var.toString();
        xk1.z(jw0Var2, "originData.toString()");
        String str = vw0Var.b;
        String str2 = "ovrride_config";
        try {
            jw0 jw0Var3 = new jw0(jw0Var2);
            jw0 f = xk1.g(str, "SmartP.db") ? jw0Var3 : xk1.g(str, "default_cloud.db") ? jw0Var3.f("booster_config").f("params") : jw0Var3.f("params");
            c(f, new String[]{"game_booster", "dynamic_fps_global"});
            if (f.f295a.containsKey("game_booster")) {
                jw0 f2 = f.f("game_booster");
                if (f2.f295a.containsKey("booster_config")) {
                    jw0 f3 = f2.f("booster_config");
                    LinkedHashMap linkedHashMap = f3.f295a;
                    e(f2, new String[]{"cgame_enable"}, Boolean.FALSE);
                    if (!linkedHashMap.containsKey("ovrride_config")) {
                        str2 = "scene_config";
                    }
                    if (linkedHashMap.containsKey(str2)) {
                        hw0 e = f3.e(str2);
                        int size = e.f227a.size();
                        for (int i = 0; i < size; i++) {
                            LinkedHashMap linkedHashMap2 = e.c(i).f295a;
                            Set keySet = linkedHashMap2.keySet();
                            xk1.z(keySet, "item.keySet()");
                            for (String str3 : ww.P2(keySet)) {
                                xk1.z(str3, "key");
                                if (am1.z2(str3, "dynamic_targetfps") || am1.z2(str3, "dynamic_fps") || am1.z2(str3, "dynamicfps_by_battery") || xk1.g(str3, "PID_T") || xk1.g(str3, "PID_M") || am1.z2(str3, "PID_RE2_") || am1.z2(str3, "execute_cmd_by_temp")) {
                                    linkedHashMap2.remove(str3);
                                }
                            }
                        }
                    }
                }
            }
            return jw0Var3;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(jw0 jw0Var, String[] strArr) {
        int length = strArr.length;
        LinkedHashMap linkedHashMap = jw0Var.f295a;
        if (length <= 1) {
            if (linkedHashMap.containsKey(strArr[0])) {
                linkedHashMap.remove(strArr[0]);
            }
        } else if (linkedHashMap.containsKey(strArr[0])) {
            Object a2 = jw0Var.a(strArr[0]);
            if (a2 instanceof jw0) {
                c((jw0) a2, (String[]) sq.k2(strArr, new qv0(1, strArr.length - 1, 1)));
            }
        }
    }

    public static void e(jw0 jw0Var, String[] strArr, Boolean bool) {
        int length = strArr.length;
        LinkedHashMap linkedHashMap = jw0Var.f295a;
        if (length <= 1) {
            if (linkedHashMap.containsKey(strArr[0])) {
                jw0Var.o(bool, strArr[0]);
            }
        } else if (linkedHashMap.containsKey(strArr[0])) {
            Object a2 = jw0Var.a(strArr[0]);
            if (a2 instanceof jw0) {
                e((jw0) a2, (String[]) sq.k2(strArr, new qv0(1, strArr.length - 1, 1)), bool);
            }
        }
    }

    public final String b(String str) {
        String str2;
        String str3 = this.b;
        String str4 = "";
        if (xk1.g(str3, "default_cloud.db")) {
            return xk1.U();
        }
        SQLiteDatabase openOrCreateDatabase = this.f664a.openOrCreateDatabase(str3, 0, null);
        xk1.z(openOrCreateDatabase, "context.openOrCreateData…ntext.MODE_PRIVATE, null)");
        if (xk1.g(str3, "SmartP.db")) {
            str2 = "select params from cloud_config where config_name = '" + str + "' limit 0,1";
        } else {
            str2 = "select rule_content from rules where rule_module = '" + str + "' order by rule_version desc limit 0,1";
        }
        Cursor rawQuery = openOrCreateDatabase.rawQuery(str2, new String[0]);
        xk1.z(rawQuery, "rawQuery(sql, arrayOf())");
        if (rawQuery.moveToNext()) {
            do {
                String string = rawQuery.getString(0);
                xk1.z(string, "cursor.getString(0)");
                try {
                    str4 = string;
                } catch (Exception unused) {
                    str4 = string;
                }
            } while (rawQuery.moveToNext());
        }
        rawQuery.close();
        openOrCreateDatabase.close();
        return str4;
    }

    public final boolean d(jw0 jw0Var, String str) {
        String str2 = this.b;
        boolean g = xk1.g(str2, "default_cloud.db");
        Context context = this.f664a;
        if (g) {
            if (xk1.K0()) {
                byte[] bytes = jw0Var.toString().getBytes(StandardCharsets.US_ASCII);
                byte[] bArr = {72, 75, 73, 71, 73, 74, 72, 77, 73, 27, 73, 78, 73, 28, 73, 25, 72, 79, 73, 74, 73, 26, 72, 76, 72, 76, 73, 28, 77, 26, 73, 71};
                for (int i = 0; i < 32; i++) {
                    bArr[i] = (byte) (bArr[i] ^ Byte.MAX_VALUE);
                }
                SecretKeySpec secretKeySpec = new SecretKeySpec(new String(bArr).getBytes("ASCII"), "AES");
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher.init(1, secretKeySpec);
                byte[] doFinal = cipher.doFinal(bytes);
                String d = sg0.d(context, "default_cloud.json");
                xk1.z(doFinal, "bytes");
                if (sg0.i(context, "default_cloud.json", doFinal) && xk1.j1("/odm/etc/default_cloud.json", d)) {
                    new File(d).delete();
                    return true;
                }
            }
            return false;
        }
        String i2 = xk1.g(str2, "SmartP.db") ? dl1.i("update cloud_config set params = ? where config_name = '", str, "'") : dl1.i("update rules set rule_content = ? where rule_module = '", str, "'");
        try {
            SQLiteDatabase openOrCreateDatabase = context.openOrCreateDatabase(str2, 0, null);
            xk1.z(openOrCreateDatabase, "context.openOrCreateData…ntext.MODE_PRIVATE, null)");
            openOrCreateDatabase.execSQL(i2, new String[]{jw0Var.toString()});
            openOrCreateDatabase.close();
            String absolutePath = context.getDatabasePath(str2).getAbsolutePath();
            xk1.z(absolutePath, "targetPath");
            String packageName = context.getPackageName();
            xk1.z(packageName, "context.packageName");
            String t2 = am1.t2(absolutePath, packageName, "com.xiaomi.joyose");
            String str3 = "cp -f " + absolutePath + " " + t2 + "\nchmod 0660 " + t2 + "\nrestorecon -DFR " + t2 + "\nchown system:system " + t2 + "\nam force-stop com.xiaomi.joyose";
            xk1.A(str3, "shell");
            f30 f30Var = f30.f142a;
            f30.m(str3);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
