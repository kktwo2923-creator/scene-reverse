package a;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class ot0 {
    public static final b2 n = new b2();

    /* renamed from: a, reason: collision with root package name */
    public final String f445a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;

    public ot0() {
        this.f445a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ot0(HashMap hashMap) {
        int i;
        String str;
        this.f445a = a(hashMap, "deviceName");
        this.c = a(hashMap, "deviceId");
        this.d = a(hashMap, "deviceType");
        this.e = a(hashMap, "instanceApi");
        this.f = a(hashMap, "deviceApi");
        this.g = a(hashMap, "driverName");
        this.h = a(hashMap, "driverInfo");
        this.i = a(hashMap, "driverVersion");
        this.j = a(hashMap, "conformanceVersion");
        this.k = a(hashMap, "deviceExtensions");
        this.l = a(hashMap, "instanceExtensions");
        this.m = true;
        String str2 = (String) hashMap.get("vendorId");
        if (str2 != null && str2.startsWith("0x")) {
            try {
                i = Integer.parseInt(str2.substring(2), 16);
            } catch (NumberFormatException unused) {
            }
            str = (String) n.get(Integer.valueOf(i));
            if (str == null) {
                this.b = str;
                return;
            }
            String str3 = this.g;
            if (str3 == null || str3.isEmpty()) {
                this.b = "Unknown";
                return;
            } else {
                int indexOf = this.g.indexOf(32);
                this.b = indexOf > 0 ? this.g.substring(0, indexOf) : this.g;
                return;
            }
        }
        i = 0;
        str = (String) n.get(Integer.valueOf(i));
        if (str == null) {
        }
    }

    public static String a(HashMap hashMap, String str) {
        String str2 = (String) hashMap.get(str);
        return str2 != null ? str2 : "";
    }
}
