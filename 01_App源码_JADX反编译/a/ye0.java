package a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.InputStream;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ye0 {
    public static final HashMap c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final ge1 f742a;
    public final Context b;

    public ye0(Context context) {
        this.b = context;
        this.f742a = new ge1(context);
    }

    public final String a(String str) {
        if (str.startsWith("file:///android_asset/")) {
            str = str.substring(22);
        }
        if (!str.contains("/")) {
            return b(str);
        }
        str.substring(0, str.lastIndexOf("/") + 1);
        return b(str);
    }

    public final String b(String str) {
        String str2 = null;
        if (str.isEmpty()) {
            return null;
        }
        HashMap hashMap = c;
        if (hashMap.containsKey(str)) {
            return (String) hashMap.get(str);
        }
        boolean endsWith = str.endsWith(".sh");
        Context context = this.b;
        if (!endsWith) {
            if (str.startsWith("file:///android_asset/")) {
                str = str.substring(22);
            }
            String str3 = sg0.f545a;
            String g = sg0.g(context.getAssets(), str, str.startsWith("file:///android_asset/") ? str.substring(22) : str, context);
            if (g == null) {
                new Handler(Looper.getMainLooper()).post(new i2(this, 11, str));
            } else if (!hashMap.containsKey(str)) {
                hashMap.put(str, g);
            }
            return g;
        }
        if (str.isEmpty()) {
            return null;
        }
        if (hashMap.containsKey(str)) {
            return (String) hashMap.get(str);
        }
        if (str.startsWith("file:///android_asset/")) {
            str = str.substring(22);
        }
        try {
            xk1.A(context, "context");
            xk1.A(str, "fileName");
            InputStream open = context.getAssets().open(str);
            xk1.z(open, "context.assets.open(fileName)");
            byte[] bytes = this.f742a.a(new String(xk1.Y0(open)), false).getBytes(gv.f197a);
            String substring = str.startsWith("file:///android_asset/") ? str.substring(22) : str;
            if (!sg0.i(context, substring, sg0.b(bytes))) {
                return null;
            }
            str2 = sg0.d(context, substring);
            hashMap.put(str, str2);
            return str2;
        } catch (Exception unused) {
            return str2;
        }
    }

    public final String c(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        HashMap hashMap = c;
        if (hashMap.containsKey(str)) {
            return (String) hashMap.get(str);
        }
        if (str.startsWith("file:///android_asset/")) {
            str = str.substring(22);
        } else if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        try {
            String[] list = this.b.getAssets().list(str);
            if (list == null || list.length <= 0) {
                return a(str);
            }
            for (String str2 : list) {
                c(str + "/" + str2);
            }
            String d = d(str);
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, d);
            }
            return d;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new i2(this, 11, str + "\n" + e.getMessage()));
            return "";
        }
    }

    public final String d(String str) {
        String str2 = sg0.f545a;
        if (str.startsWith("file:///android_asset/")) {
            str = str.substring(22);
        }
        return sg0.d(this.b, str);
    }
}
