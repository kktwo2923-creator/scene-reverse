package a;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ls0 {
    public static String b = null;
    public static String c = null;
    public static boolean d = true;
    public static Boolean e;
    public static Boolean f;
    public static Boolean g;
    public static String h;

    /* renamed from: a, reason: collision with root package name */
    public String[] f356a;

    static {
        System.currentTimeMillis();
    }

    public static String a() {
        lx0 lx0Var = lx0.f363a;
        String trim = lx0.d("/proc/mtk_mali/gpu_memory").trim().split("\n")[0].replace("\t", " ").trim();
        return trim.contains(" ") ? trim.substring(trim.indexOf(" ")).trim() : "";
    }

    public static String b() {
        lx0 lx0Var = lx0.f363a;
        String trim = lx0.d("/proc/mali/memory_usage").trim().split("\n")[0].replace("\t", " ").trim();
        if (!trim.contains(" ") || !trim.contains("bytes") || !trim.contains("(")) {
            return "";
        }
        String trim2 = trim.substring(trim.indexOf(" ")).trim();
        return trim2.substring(trim2.indexOf("(") + 1, trim2.indexOf("b")).trim();
    }

    public static String d() {
        lx0 lx0Var = lx0.f363a;
        return lx0.d(f() + "/governor");
    }

    public static String[] e() {
        lx0 lx0Var = lx0.f363a;
        String d2 = lx0.d(f() + "/available_governors");
        return d2.isEmpty() ? new String[0] : d2.split("[ ]+");
    }

    public static String f() {
        f30 f30Var = f30.f142a;
        if (f30.u().equals("basic")) {
            return "";
        }
        if (h == null) {
            if (i()) {
                if (f.booleanValue()) {
                    h = "/sys/class/kgsl/kgsl-3d0";
                } else {
                    h = "/sys/class/kgsl/kgsl-3d0/devfreq";
                }
            } else if (k()) {
                h = "/sys/class/devfreq/gpufreq";
            } else {
                h = "";
            }
        }
        return h;
    }

    public static boolean i() {
        f30 f30Var = f30.f142a;
        boolean z = false;
        if (!f30.u().equals("root")) {
            return false;
        }
        if (e == null) {
            Boolean valueOf = Boolean.valueOf(mz.k("/sys/class/kgsl/kgsl-3d0"));
            e = valueOf;
            if (valueOf.booleanValue() && !mz.k("/sys/class/kgsl/kgsl-3d0/devfreq")) {
                z = true;
            }
            f = Boolean.valueOf(z);
        }
        return e.booleanValue();
    }

    public static boolean j() {
        if (c == null) {
            c = mz.B();
        }
        return c.startsWith("mt");
    }

    public static boolean k() {
        f30 f30Var = f30.f142a;
        if (f30.u().equals("basic")) {
            return false;
        }
        if (g == null) {
            g = Boolean.valueOf(mz.p("/sys/kernel/ged/hal/custom_boost_gpu_freq") || mz.J("/sys/class/devfreq/gpufreq"));
        }
        return g.booleanValue();
    }

    public static boolean l(String str) {
        Pattern compile = Pattern.compile("[0-9]{1,}");
        xk1.z(compile, "compile(pattern)");
        xk1.A(str, "input");
        return compile.matcher(str).matches();
    }

    public final String[] c() {
        if (this.f356a == null) {
            if (j()) {
                lx0 lx0Var = lx0.f363a;
                y61 a2 = lx0.a(new String[]{"/proc/gpufreq/gpufreq_opp_dump", "/proc/gpufreqv2/stack_working_opp_table", "/proc/gpufreqv2/gpu_working_opp_table"});
                if (a2 != null) {
                    String str = ((String) a2.c).equals("/proc/gpufreq/gpufreq_opp_dump") ? "=" : ":";
                    String[] split = ((String) a2.d).split("\n");
                    int i = 0;
                    for (String str2 : split) {
                        String str3 = str2.split(",")[0];
                        split[i] = str3.substring(str3.indexOf(str) + 1).trim();
                        i++;
                    }
                    this.f356a = split;
                } else {
                    this.f356a = new String[0];
                }
            } else if (i() || k()) {
                lx0 lx0Var2 = lx0.f363a;
                y61 a3 = lx0.a(new String[]{f() + "/available_frequencies", f() + "/gpu_available_frequencies"});
                String[] split2 = a3 == null ? new String[0] : ((String) a3.d).split("[ ]+");
                this.f356a = split2;
                int i2 = 0;
                for (String str4 : split2) {
                    if (str4.length() > 3) {
                        this.f356a[i2] = str4.substring(0, str4.length() - 3);
                    }
                    i2++;
                }
            }
        }
        return this.f356a;
    }

    public final String g() {
        if (!i() && (!k() || j())) {
            return m("/sys/kernel/ged/hal/custom_upbound_gpu_freq");
        }
        if (f.booleanValue()) {
            lx0 lx0Var = lx0.f363a;
            String d2 = lx0.d(f() + "/max_clock_mhz");
            return !d2.isEmpty() ? d2.concat("000") : d2;
        }
        lx0 lx0Var2 = lx0.f363a;
        String d3 = lx0.d(f() + "/max_freq");
        return d3.length() > 3 ? d3.substring(0, d3.length() - 3) : d3;
    }

    public final String h() {
        if (!i() && (!k() || j())) {
            return m("/sys/kernel/ged/hal/custom_boost_gpu_freq");
        }
        if (f.booleanValue()) {
            lx0 lx0Var = lx0.f363a;
            String d2 = lx0.d(f() + "/min_clock_mhz");
            return !d2.isEmpty() ? d2.concat("000") : d2;
        }
        lx0 lx0Var2 = lx0.f363a;
        String d3 = lx0.d(f() + "/min_freq");
        return d3.length() > 3 ? d3.substring(0, d3.length() - 3) : d3;
    }

    public final String m(String str) {
        lx0 lx0Var = lx0.f363a;
        String[] split = lx0.d(str).split("\n");
        if (split.length <= 0) {
            return "";
        }
        try {
            return c()[Integer.parseInt(split[0])];
        } catch (Exception unused) {
            return "";
        }
    }
}
