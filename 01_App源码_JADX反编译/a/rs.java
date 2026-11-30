package a;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class rs {
    public static final mz e = new mz();
    public static boolean f = false;
    public static Boolean g = null;
    public static String h = "";
    public static Boolean i;

    /* renamed from: a, reason: collision with root package name */
    public final ym1 f518a = new ym1(ps.f);
    public final ym1 b = new ym1(ps.e);
    public Boolean c = Boolean.FALSE;
    public Boolean d;

    public static boolean a() {
        lx0 lx0Var = lx0.f363a;
        return lx0.a(new String[]{"/sys/class/power_supply/battery/battery_charging_enabled", "/sys/class/power_supply/battery/input_suspend", "/sys/class/qcom-battery/input_suspend", "/sys/class/power_supply/battery/night_charging", "/sys/class/cms_class/disable_charge"}) != null || b();
    }

    public static boolean b() {
        lx0 lx0Var = lx0.f363a;
        return lx0.a(new String[]{"/sys/class/power_supply/battery/night_charging", "/sys/class/qcom-battery/night_charging", "/sys/devices/platform/11e01000.i2c/i2c-5/5-0034/11e01000.i2c:mt6375@34:mtk_gauge/power_supply/battery/night_charging", "/proc/oplus-votable/CHG_DISABLE/force_active", "/sys/class/power_supply/battery/charging_enabled", "/sys/class/power_supply/battery/battery_charging_enabled", "/sys/class/power_supply/battery/mmi_charging_enable", "/sys/class/power_supply/battery/charge_control_limit", "/sys/class/meizu/charger/wired_level", "/sys/class/meizu/charger/wired/wired_level", "/sys/class/cms_class/disable_charge"}) != null;
    }

    public static int c() {
        lx0 lx0Var = lx0.f363a;
        String d = lx0.d("/sys/class/power_supply/battery/capacity");
        Pattern compile = Pattern.compile("^[0-9]+");
        xk1.z(compile, "compile(pattern)");
        xk1.A(d, "input");
        if (compile.matcher(d).matches()) {
            return Integer.parseInt(d);
        }
        return 0;
    }

    public static int d() {
        lx0 lx0Var = lx0.f363a;
        String d = lx0.d("/sys/class/power_supply/bms/charge_full");
        Pattern compile = Pattern.compile("^[0-9]+");
        xk1.z(compile, "compile(pattern)");
        xk1.A(d, "input");
        if (compile.matcher(d).matches()) {
            return Integer.parseInt(d) / 1000;
        }
        return 0;
    }

    public static boolean h() {
        f30 f30Var = f30.f142a;
        boolean g2 = xk1.g(f30.M("charge-control", "pause", null), "true");
        if (mz.s()) {
            i = Boolean.TRUE;
        }
        return g2;
    }

    public static boolean i() {
        f30 f30Var = f30.f142a;
        boolean g2 = xk1.g(f30.M("charge-control", "resume", null), "true");
        if (mz.s()) {
            i = Boolean.FALSE;
        }
        return g2;
    }

    public static void j(int i2, boolean z) {
        if (!f || z) {
            f = true;
            q30.K0(q30.b(za0.b), null, new qs(i2, null), 3);
        }
    }

    public static String k(String str) {
        int i2;
        String substring = str.substring(0, str.length() <= 4 ? str.length() : 4);
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        double parseDouble = Double.parseDouble(substring);
        if (parseDouble > 3000.0d) {
            i2 = 1000;
        } else {
            if (parseDouble <= 300.0d) {
                if (parseDouble > 30.0d) {
                    i2 = 10;
                }
                return parseDouble + "v";
            }
            i2 = 100;
        }
        parseDouble /= i2;
        return parseDouble + "v";
    }

    public final float e(int i2) {
        if (this.d == null) {
            this.d = Boolean.valueOf(mz.p("/sys/class/power_supply/bms/capacity_raw"));
        }
        if (xk1.g(this.d, Boolean.TRUE)) {
            try {
                lx0 lx0Var = lx0.f363a;
                String d = lx0.d("/sys/class/power_supply/bms/capacity_raw");
                int parseInt = Integer.parseInt(d);
                float abs = Math.abs(parseInt - i2);
                float f2 = parseInt / 100.0f;
                float f3 = i2;
                if (abs <= Math.abs(f2 - f3)) {
                    f2 = Float.parseFloat(d);
                }
                if (Math.abs(f2 - f3) <= 7.0f) {
                    return f2;
                }
                this.d = Boolean.FALSE;
                return -1.0f;
            } catch (Exception unused) {
                this.d = Boolean.FALSE;
            }
        }
        return -1.0f;
    }

    public final boolean f() {
        return ((Boolean) this.b.a()).booleanValue();
    }

    public final boolean g() {
        return ((Boolean) this.f518a.a()).booleanValue();
    }
}
