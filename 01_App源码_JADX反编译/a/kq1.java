package a;

import android.content.ContentResolver;
import android.provider.Settings;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class kq1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f325a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Serializable f;
    public Serializable g;

    public kq1() {
        this.f325a = "/sys/class/thermal/thermal_message/board_sensor_temp";
        this.b = "/sys/kernel/thermal/ttj";
        this.c = "/sys/class/thermal/thermal_message/dynamic_tj";
        this.d = "/sys/devices/virtual/xr_thermal/lpc/throttle";
        this.e = new String[]{"/sys/kernel/thermal/ttj", "/sys/class/thermal/thermal_message/dynamic_tj", "/sys/devices/virtual/xr_thermal/lpc/throttle"};
        this.f = new ym1(new wf1(2, this));
        this.g = "vtools.thermal.disguise";
    }

    public kq1(ContentResolver contentResolver) {
        this.f325a = contentResolver;
        this.b = "immersive.navigation";
        this.c = "immersive.status";
        this.d = "immersive.full";
        this.e = "";
        this.f = "";
        this.g = "";
        String string = Settings.Global.getString(contentResolver, "policy_control");
        if (string != null) {
            for (String str : am1.w2(string, new String[]{":"}, 0, 6)) {
                if (am1.z2(str, "immersive.full")) {
                    this.g = str;
                } else if (am1.z2(str, "immersive.navigation")) {
                    this.e = str;
                } else if (am1.z2(str, "immersive.status")) {
                    this.f = str;
                }
            }
        }
    }

    public final void a(String str) {
        xk1.A(str, "packageName");
        if (e(str)) {
            return;
        }
        j(str);
        i(str);
        if (((String) this.g).length() == 0) {
            this.g = wk1.f((String) this.d, "=", str);
        } else {
            this.g = wk1.f((String) this.g, ",", str);
        }
        g();
    }

    public final void b(String str) {
        xk1.A(str, "packageName");
        if (f((String) this.e, str) || e(str)) {
            return;
        }
        if (((String) this.e).length() == 0) {
            this.e = wk1.f((String) this.b, "=", str);
        } else {
            this.e = wk1.f((String) this.e, ",", str);
        }
        g();
    }

    public final void c(String str) {
        xk1.A(str, "packageName");
        if (f((String) this.f, str) || e(str)) {
            return;
        }
        if (((String) this.f).length() == 0) {
            this.f = wk1.f((String) this.c, "=", str);
        } else {
            this.f = wk1.f((String) this.f, ",", str);
        }
        g();
    }

    public final boolean d() {
        String property;
        Integer Z1;
        Integer Z12;
        lx0 lx0Var = lx0.f363a;
        y61 a2 = lx0.a((String[]) this.e);
        String str = "";
        if (a2 == null) {
            String str2 = (String) this.g;
            xk1.A(str2, "prop");
            try {
                property = System.getProperty(str2);
            } catch (Exception unused) {
            }
            if (property != null && property.length() != 0) {
                str = am1.E2(property).toString();
                return xk1.g(str, "1");
            }
            f30 f30Var = f30.f142a;
            String M = f30.M("get-prop", str2, null);
            if (!xk1.g(M, "error")) {
                str = am1.E2(M).toString();
            }
            return xk1.g(str, "1");
        }
        String str3 = (String) this.b;
        Object obj = a2.c;
        boolean g = xk1.g(obj, str3);
        Object obj2 = a2.d;
        if (g) {
            String str4 = (String) ww.y2(am1.w2(am1.t2((String) obj2, ",", ""), new String[]{" "}, 0, 6));
            int intValue = (str4 == null || (Z12 = yl1.Z1(str4)) == null) ? 0 : Z12.intValue();
            return intValue > 95000 && intValue < 666666666;
        }
        if (xk1.g(obj, (String) this.c)) {
            return ((String) obj2).length() == 7;
        }
        if (xk1.g(obj, (String) this.d)) {
            Integer Z13 = yl1.Z1((String) obj2);
            return Z13 != null && Z13.intValue() > 95;
        }
        String str5 = (String) ww.y2(am1.w2(am1.t2(lx0.d(str3), ",", ""), new String[]{" "}, 0, 6));
        return (str5 == null || (Z1 = yl1.Z1(str5)) == null || Z1.intValue() <= 95000) ? false : true;
    }

    public final boolean e(String str) {
        xk1.A(str, "packageName");
        return f((String) this.g, str);
    }

    public final boolean f(String str, String str2) {
        if (am1.d2(str, "-" + str2)) {
            return false;
        }
        if (am1.d2(str, str2)) {
            return true;
        }
        String str3 = (String) this.c;
        if (am1.d2(str, str3 + "=*")) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append("=apps");
        return am1.d2(str, sb.toString());
    }

    public final boolean g() {
        StringBuilder sb = new StringBuilder();
        if (((String) this.f).length() != 0) {
            sb.append((String) this.f);
        }
        if (((String) this.e).length() != 0) {
            if (sb.length() != 0) {
                sb.append(":");
            }
            sb.append((String) this.e);
        }
        if (((String) this.g).length() != 0) {
            if (sb.length() != 0) {
                sb.append(":");
            }
            sb.append((String) this.g);
        }
        return Settings.Global.putString((ContentResolver) this.f325a, "policy_control", sb.toString());
    }

    public final void h(String str) {
        xk1.A(str, "packageName");
        if (e(str)) {
            String str2 = (String) this.g;
            String str3 = (String) this.d;
            if (!am1.d2(str2, str3 + "=*")) {
                if (!am1.d2((String) this.f, str3 + "=apps")) {
                    if (am1.d2((String) this.g, str)) {
                        this.g = am1.t2(am1.t2((String) this.g, ",".concat(str), ""), str, "");
                    }
                    g();
                }
            }
            this.g = wk1.f((String) this.g, ",-", str);
            g();
        }
    }

    public final void i(String str) {
        xk1.A(str, "packageName");
        if (f((String) this.e, str) || e(str)) {
            if (e(str)) {
                h(str);
                c(str);
            }
            String str2 = (String) this.e;
            String str3 = (String) this.b;
            if (!am1.d2(str2, str3 + "=*")) {
                if (!am1.d2((String) this.e, str3 + "=apps")) {
                    if (am1.d2((String) this.e, str)) {
                        this.e = am1.t2(am1.t2((String) this.e, ",".concat(str), ""), str, "");
                    }
                    g();
                }
            }
            this.e = wk1.f((String) this.e, ",-", str);
            g();
        }
    }

    public final void j(String str) {
        xk1.A(str, "packageName");
        if (f((String) this.f, str) || e(str)) {
            if (e(str)) {
                h(str);
                b(str);
            }
            String str2 = (String) this.f;
            String str3 = (String) this.c;
            if (!am1.d2(str2, str3 + "=*")) {
                if (!am1.d2((String) this.f, str3 + "=apps")) {
                    if (am1.d2((String) this.f, str)) {
                        this.f = am1.t2(am1.t2((String) this.f, ",".concat(str), ""), str, "");
                    }
                    g();
                }
            }
            this.f = wk1.f((String) this.f, ",-", str);
            g();
        }
    }
}
