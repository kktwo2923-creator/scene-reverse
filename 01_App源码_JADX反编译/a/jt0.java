package a;

import android.os.BatteryManager;
import com.omarea.Scene;
import com.omarea.model.BatteryStatus;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class jt0 {

    /* renamed from: a, reason: collision with root package name */
    public static double f292a = -1.0d;
    public static long b;
    public static Boolean e;
    public static String k;
    public static boolean l;
    public static double m;
    public static double o;
    public static final ym1 c = new ym1(gt0.f);
    public static final ym1 d = new ym1(gt0.e);
    public static int f = -1;
    public static double g = -1.0d;
    public static long h = -1;
    public static int i = 1;
    public static String j = "";
    public static long n = System.currentTimeMillis() - 5000;

    public static boolean a() {
        int i2 = i;
        return i2 == 2 || i2 == 5;
    }

    public static String b() {
        String str = k;
        return str == null ? j : str;
    }

    public static int c() {
        return ((Number) c.a()).intValue();
    }

    public static double d() {
        int c2;
        double c3;
        double d2 = 3.86d;
        if (c() > 2510) {
            c2 = c();
        } else {
            if (g >= 5.0d) {
                c3 = c() * 3.86d;
                d2 = 2;
                return c3 * d2;
            }
            c2 = c();
        }
        c3 = c2;
        return c3 * d2;
    }

    public static String e() {
        double d2;
        double f2;
        long j2 = h;
        if (i == 2) {
            d2 = j2;
            f2 = f();
        } else {
            d2 = j2;
            f2 = f();
        }
        double d3 = ((int) (f2 * d2)) / 1000;
        return (d3 >= 100.0d || d3 <= -100.0d) ? dl1.m(new Object[]{Double.valueOf(d3)}, 1, "%.1fW", "format(format, *args)") : dl1.m(new Object[]{Double.valueOf(d3)}, 1, "%.2fW", "format(format, *args)");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double f() {
        double d2;
        Boolean bool;
        if (g <= 0.0d) {
            return 4.0d;
        }
        if (o > 0.0d && System.currentTimeMillis() - n < 3000) {
            return o;
        }
        f30 f30Var = f30.f142a;
        if (!xk1.g(f30.u(), "basic")) {
            if (rs.g == null) {
                lx0 lx0Var = lx0.f363a;
                y61 a2 = lx0.a(new String[]{"/sys/class/power_supply/battery/voltage_now", "/sys/devices/platform/soc/soc:oplus,mms_gauge/oplus_mms/gauge/battery/voltage_now"});
                String str = a2 != null ? (String) a2.d : null;
                if (str != null && str.length() != 0) {
                    Pattern compile = Pattern.compile("[0-9]{2,}");
                    xk1.z(compile, "compile(pattern)");
                    if (compile.matcher(str).matches()) {
                        rs.h = (String) a2.c;
                        bool = Boolean.TRUE;
                        rs.g = bool;
                    }
                }
                bool = Boolean.FALSE;
                rs.g = bool;
            }
            if (xk1.g(rs.g, Boolean.TRUE)) {
                lx0 lx0Var2 = lx0.f363a;
                String d3 = lx0.d(rs.h);
                try {
                    if (d3.length() > 4) {
                        d3 = d3.substring(0, 4);
                        xk1.z(d3, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    String substring = d3.substring(0, 1);
                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    String substring2 = d3.substring(1);
                    xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                    d2 = Double.parseDouble(substring + "." + substring2);
                } catch (Exception unused) {
                }
                if (d2 > 0.0d) {
                    return g;
                }
                n = System.currentTimeMillis();
                if (m == 0.0d) {
                    double d4 = d2 / 3.0d;
                    double d5 = g / 3.0d;
                    double d6 = 0.5d;
                    if (Math.abs(d4 - d5) < 0.5d) {
                        d6 = 1.0d;
                    } else if (d4 > d5) {
                        d6 = 2.0d;
                    }
                    m = d6;
                }
                double d7 = d2 / m;
                o = d7;
                g = d7;
                return d7;
            }
        }
        d2 = -1.0d;
        if (d2 > 0.0d) {
        }
    }

    public static long g(long j2) {
        if (j2 == 0 || System.currentTimeMillis() - j2 >= b) {
            i();
            ym1 ym1Var = d;
            f = ((BatteryManager) ym1Var.a()).getIntProperty(4);
            int intProperty = ((BatteryManager) ym1Var.a()).getIntProperty(6);
            if (intProperty != 1) {
                i = intProperty;
            }
            f30 f30Var = f30.f142a;
            String u = f30.u();
            if (!xk1.g(u, "basic")) {
                if (!xk1.g(u, "root") || xk1.g(e, Boolean.FALSE)) {
                    BatteryStatus batteryStatus = (BatteryStatus) q30.r1(new ht0(2, null));
                    double d2 = batteryStatus.temperature;
                    double d3 = batteryStatus.voltage;
                    if (d3 > 3.0d && d3 < 10.0d) {
                        g = d3;
                    }
                    if (d2 > 10.0d && d2 < 100.0d) {
                        f292a = d2;
                    }
                } else {
                    double doubleValue = ((Number) q30.r1(new it0(-2.147483648E9d, null))).doubleValue();
                    Boolean bool = e;
                    Boolean bool2 = Boolean.TRUE;
                    if (!xk1.g(bool, bool2)) {
                        Boolean valueOf = Boolean.valueOf(!(doubleValue == -2.147483648E9d));
                        e = valueOf;
                        if (xk1.g(valueOf, bool2)) {
                            f292a = doubleValue;
                        }
                    } else if (doubleValue != -2.147483648E9d) {
                        f292a = doubleValue;
                    }
                }
            }
            b = System.currentTimeMillis();
        }
        return b;
    }

    public static void i() {
        fq fqVar = Scene.e;
        h = (((BatteryManager) d.a()).getLongProperty(2) / nv1.E().getInt((String) pc0.c.a(), -1000)) * (nv1.t((String) pc0.e.a(), false) ? 2 : 1);
    }
}
