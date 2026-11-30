package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class ia1 {
    public static final HashMap f;
    public static final LinkedHashMap g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f240a;
    public final PackageManager b;
    public final SharedPreferences c;
    public final HashMap d;
    public final HashMap e;

    static {
        HashMap e2 = sq.e2(new y61(0, "root"), new y61(1000, "system"), new y61(1001, "radio"), new y61(1002, "bluetooth"), new y61(1010, "wifi"), new y61(1013, "media"), new y61(1019, "drm"), new y61(1027, "nfc"), new y61(1036, "logd"), new y61(1041, "audioserver"), new y61(1046, "mediacodec"), new y61(1047, "cameraserver"), new y61(1053, "webview_zygote"), new y61(1058, "tombstoned"), new y61(1066, "statsd"), new y61(1067, "incidentd"), new y61(1073, "network_stack"), new y61(2000, "shell"), new y61(9997, "everybody"), new y61(9999, "nobody"));
        f = e2;
        Set<Map.Entry> entrySet = e2.entrySet();
        xk1.z(entrySet, "WELL_KNOWN.entries");
        int G0 = xk1.G0(sq.Y1(entrySet, 10));
        if (G0 < 16) {
            G0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G0);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            xk1.z(value, "it.value");
            Locale locale = Locale.ENGLISH;
            linkedHashMap.put(dl1.l(locale, "ENGLISH", (String) value, locale, "this as java.lang.String).toLowerCase(locale)"), entry.getKey());
        }
        g = linkedHashMap;
    }

    public ia1(Context context) {
        xk1.A(context, "context");
        this.f240a = context;
        PackageManager packageManager = context.getPackageManager();
        xk1.z(packageManager, "context.packageManager");
        this.b = packageManager;
        this.c = context.getSharedPreferences("ProcessNameCache", 0);
        this.d = new HashMap(64);
        this.e = new HashMap(128);
    }

    public static String a(ArrayList arrayList) {
        Object next;
        LinkedHashMap linkedHashMap = new LinkedHashMap(8);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = ((ProcessInfo) it.next()).name;
            if (str != null) {
                int i2 = am1.i2(str, ':', false, 6);
                if (i2 >= 0) {
                    str = str.substring(0, i2);
                    xk1.z(str, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                if (d(str)) {
                    Integer num = (Integer) linkedHashMap.get(str);
                    if (num == null) {
                        num = 0;
                    }
                    linkedHashMap.put(str, Integer.valueOf(num.intValue() + 1));
                }
            }
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int intValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it2.next();
                    int intValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (intValue < intValue2) {
                        next = next2;
                        intValue = intValue2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    public static boolean b(String str) {
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        return am1.d2(l, "webview") || am1.d2(l, "trichrome") || xk1.g(l, "com.android.chrome") || am1.z2(l, "org.chromium.");
    }

    public static boolean d(String str) {
        if (str.length() == 0 || am1.c2(str, '/') || am1.c2(str, ' ') || am1.c2(str, '@') || !am1.c2(str, '.')) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isLetterOrDigit(charAt) && charAt != '.' && charAt != '_') {
                return false;
            }
        }
        return true;
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
        return am1.d2(l, "webview") || am1.d2(l, "sandboxed_process") || am1.d2(l, "trichrome");
    }

    public final String c(String str) {
        String string;
        PackageManager packageManager = this.b;
        HashMap hashMap = this.e;
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        try {
            string = packageManager.getApplicationInfo(str, 0).loadLabel(packageManager).toString();
        } catch (Exception unused) {
            string = this.c.getString(str, null);
            if (string == null) {
                string = str;
            }
            xk1.z(string, "{\n            nameCache.… ?: packageName\n        }");
        }
        hashMap.put(str, string);
        return string;
    }

    public final String f(int i) {
        String str;
        try {
            String nameForUid = this.b.getNameForUid(i);
            str = nameForUid != null ? am1.D2(nameForUid).toString() : null;
            if (str == null) {
                str = "";
            }
        } catch (Exception unused) {
        }
        if (str.length() == 0) {
            str = null;
            if (str != null || am1.c2(str, '/') || am1.c2(str, ' ') || am1.c2(str, '@')) {
                return null;
            }
            return str;
        }
        if (am1.z2(str, "android.uid.") && am1.y2(str, "android.uid.")) {
            str = str.substring(12);
            xk1.z(str, "this as java.lang.String).substring(startIndex)");
        }
        if (str != null) {
            return null;
        }
        return str;
    }

    public final String g(String str, int i) {
        if (str.length() == 0 || xk1.g(str, String.valueOf(i))) {
            return wk1.d("uid:", i);
        }
        String string = this.f240a.getString(R.string.process_group_title, str, String.valueOf(i));
        xk1.z(string, "{\n            context.ge…uid.toString())\n        }");
        return string;
    }
}
