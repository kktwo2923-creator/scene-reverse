package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.SceneJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class rt {
    public static final ArrayList c = new ArrayList();
    public static int d = -1;

    /* renamed from: a, reason: collision with root package name */
    public final SceneJNI f521a = new SceneJNI();
    public int b = -1;

    public static void b(String[] strArr) {
        for (String str : strArr) {
            if (str.equals("touch_boost")) {
                f30 f30Var = f30.f142a;
                f30.m("stop ".concat(str));
            } else {
                lx0 lx0Var = lx0.f363a;
                lx0.i(str, "0");
            }
        }
        if (mz.I()) {
            f30 f30Var2 = f30.f142a;
            f30.z(new String[]{"@mtk_reset"});
        } else if (mz.H()) {
            f30 f30Var3 = f30.f142a;
            f30.z(new String[]{"@msm_reset"});
        }
    }

    public static String[] c(int i) {
        if (i >= d().size()) {
            return new String[0];
        }
        String str = "cpu" + ((String[]) d().get(i))[0];
        String replace = "/sys/devices/system/cpu/cpu0/cpufreq/scaling_available_frequencies".replace("cpu0", str);
        if (!dl1.w(replace)) {
            if (!new File(dl1.f("/sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster", i, "_freq_table")).exists()) {
                return new String[0];
            }
            lx0 lx0Var = lx0.f363a;
            return lx0.d("/sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster" + i + "_freq_table").split(" +");
        }
        lx0 lx0Var2 = lx0.f363a;
        String[] split = lx0.d(replace).split(" +");
        if (split.length < 2) {
            return new String[0];
        }
        String replace2 = "/sys/devices/system/cpu/cpu0/cpufreq/scaling_boost_frequencies".replace("cpu0", str);
        if (!dl1.w(replace2)) {
            return split;
        }
        String trim = lx0.d(replace2).trim();
        if (trim.isEmpty()) {
            return split;
        }
        String[] split2 = trim.split(" +");
        String[] strArr = new String[split.length + split2.length];
        System.arraycopy(split, 0, strArr, 0, split.length);
        System.arraycopy(split2, 0, strArr, split.length, split2.length);
        return strArr;
    }

    public static ArrayList d() {
        ArrayList arrayList = c;
        synchronized (arrayList) {
            try {
                if (arrayList.isEmpty()) {
                    int i = 0;
                    while (true) {
                        String replace = "/sys/devices/system/cpu/cpu0/cpufreq/related_cpus".replace("0", "" + i);
                        if (!new File(replace).exists()) {
                            break;
                        }
                        lx0 lx0Var = lx0.f363a;
                        String trim = lx0.d(replace).trim();
                        if (trim.isEmpty()) {
                            return e();
                        }
                        String[] split = trim.split(" +");
                        int parseInt = Integer.parseInt(split[split.length - 1]) + 1;
                        c.add(split);
                        i = parseInt;
                    }
                }
                return c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ArrayList e() {
        Iterator it = mz.K("/sys/devices/system/cpu", false).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((ff1) it.next()).b.matches("cpu\\d")) {
                i++;
            }
        }
        ArrayList arrayList = c;
        arrayList.clear();
        ArrayList K = mz.K("/sys/devices/system/cpu/cpufreq", false);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = K.iterator();
        while (it2.hasNext()) {
            String str = ((ff1) it2.next()).b;
            if (str.startsWith("policy")) {
                arrayList2.add(Integer.valueOf(Integer.parseInt(str.substring(6))));
            }
        }
        Collections.sort(arrayList2);
        Iterator it3 = arrayList2.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            Integer num = (Integer) it3.next();
            if (num.intValue() != 0) {
                String str2 = "";
                while (i2 < num.intValue()) {
                    str2 = str2 + i2;
                    i2++;
                }
                arrayList.add(str2.split(""));
                i2 = num.intValue();
            }
        }
        if (i != 0) {
            ArrayList arrayList3 = new ArrayList();
            while (i2 < i) {
                arrayList3.add("" + i2);
                i2++;
            }
            arrayList.add((String[]) arrayList3.toArray(new String[0]));
        }
        return arrayList;
    }

    public static int f() {
        if (d < 1) {
            Iterator it = d().iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((String[]) it.next()).length;
            }
            d = i;
        }
        return d;
    }

    public static boolean[] g() {
        int f = f();
        String[] strArr = new String[f];
        boolean[] zArr = new boolean[f];
        lx0 lx0Var = lx0.f363a;
        String d2 = lx0.d("/sys/devices/system/cpu/online");
        if (d2.isEmpty() || d2.equals("error")) {
            for (int i = 0; i < f; i++) {
                strArr[i] = dl1.f("/sys/devices/system/cpu/cpu", i, "/online");
            }
            lx0 lx0Var2 = lx0.f363a;
            int i2 = 0;
            for (String str : lx0.g(strArr)) {
                zArr[i2] = str.startsWith("1");
                i2++;
            }
            return zArr;
        }
        String[] split = d2.split(",");
        for (String str2 : split) {
            if (str2.contains("-")) {
                String[] split2 = str2.split("-");
                int parseInt = Integer.parseInt(split2[1]);
                for (int parseInt2 = Integer.parseInt(split2[0]); parseInt2 <= parseInt; parseInt2++) {
                    zArr[parseInt2] = true;
                }
            } else {
                zArr[Integer.parseInt(str2)] = true;
            }
        }
        return zArr;
    }

    public static int h(int i) {
        lx0 lx0Var = lx0.f363a;
        try {
            return Integer.parseInt(lx0.d("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq"));
        } catch (Exception unused) {
            return -1;
        }
    }

    public static String j(int i) {
        if (i >= d().size()) {
            return "";
        }
        String str = "cpu" + ((String[]) d().get(i))[0];
        lx0 lx0Var = lx0.f363a;
        return lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq".replace("cpu0", str));
    }

    public static String k(int i) {
        if (i >= d().size()) {
            return "";
        }
        String str = "cpu" + ((String[]) d().get(i))[0];
        lx0 lx0Var = lx0.f363a;
        return lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq".replace("cpu0", str));
    }

    public static HashMap l(int i) {
        String d2 = wk1.d("cpu", i);
        lx0 lx0Var = lx0.f363a;
        return mz.P("/sys/devices/system/cpu/cpu0/".replace("cpu0", d2) + "cpufreq/" + lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_governor".replace("cpu0", d2)));
    }

    public static String m(int i) {
        if (i >= d().size()) {
            return "";
        }
        String str = "cpu" + ((String[]) d().get(i))[0];
        lx0 lx0Var = lx0.f363a;
        return lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_governor".replace("cpu0", str));
    }

    public static String n(int i) {
        if (i >= d().size()) {
            return null;
        }
        String str = "cpu" + ((String[]) d().get(i))[0];
        lx0 lx0Var = lx0.f363a;
        return "/sys/devices/system/cpu/cpu0/".replace("cpu0", str) + "cpufreq/" + lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_governor".replace("cpu0", str));
    }

    public static String o(String str) {
        Iterator it = d().iterator();
        String str2 = "";
        while (it.hasNext()) {
            str2 = str2 + ((String[]) it.next()).length + str;
        }
        return (str2.isEmpty() || str.isEmpty()) ? str2 : str2.substring(0, str2.length() - str.length());
    }

    public static String[] p() {
        String[] strArr = {"/sys/module/cpufreq_bouncing/parameters/enable", "/sys/module/migt/parameters/glk_freq_limit_walt", "/sys/devices/platform/soc/soc:oplus-omrg/oplus-omrg0/ruler_enable"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            lx0 lx0Var = lx0.f363a;
            String lowerCase = lx0.d(str).toLowerCase();
            if (lowerCase.equals("1") || lowerCase.equals("y") || lowerCase.equals("enabled")) {
                arrayList.add(str);
            }
        }
        f30 f30Var = f30.f142a;
        String M = f30.M("pidof", "touch_boost", null);
        Pattern compile = Pattern.compile("[0-9]+");
        xk1.z(compile, "compile(pattern)");
        xk1.A(M, "input");
        if (compile.matcher(M).matches()) {
            arrayList.add("touch_boost");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String q(int i) {
        ArrayList d2 = d();
        if (i >= d2.size()) {
            return "";
        }
        String str = "cpu" + ((String[]) d2.get(i))[0];
        lx0 lx0Var = lx0.f363a;
        return lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/stats/time_in_state".replace("cpu0", str));
    }

    public static HashMap r(int i) {
        int indexOf;
        HashMap hashMap = new HashMap(30);
        String q = q(i);
        if (q.isEmpty()) {
            return hashMap;
        }
        for (String str : q.split("\n")) {
            String trim = str.trim();
            if (!trim.isEmpty() && (indexOf = trim.indexOf(32)) != -1) {
                try {
                    hashMap.put(Integer.valueOf(Integer.parseInt(trim.substring(0, indexOf))), Long.valueOf(Long.parseLong(trim.substring(indexOf + 1)) * 10));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return hashMap;
    }

    public static void s(int i) {
        if (mz.p("/proc/cpudvfs/cpufreq_debug")) {
            String[] c2 = c(i);
            String str = ((String[]) d().get(i))[0] + " " + c2[c2.length - 1] + " " + c2[0];
            lx0 lx0Var = lx0.f363a;
            lx0.l("/proc/cpudvfs/cpufreq_debug", str);
            return;
        }
        if (mz.p("/proc/powerhal_cpu_ctrl/perfserv_freq")) {
            StringBuilder sb = new StringBuilder();
            int size = d().size();
            for (int i2 = 0; i2 < size; i2++) {
                String[] c3 = c(i2);
                sb.append(c3[c3.length - 1]);
                sb.append(" ");
                sb.append(c3[0]);
                sb.append(" ");
            }
            lx0 lx0Var2 = lx0.f363a;
            lx0.l("/proc/powerhal_cpu_ctrl/perfserv_freq", sb.toString().trim());
        }
    }

    public static void t(int i, boolean z) {
        int i2;
        f30 f30Var = f30.f142a;
        if (f30.u().equals("root")) {
            lx0 lx0Var = lx0.f363a;
            lx0.i("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i), z ? "1" : "0");
            return;
        }
        if (mz.I()) {
            boolean z2 = !z;
            String str = u01.E;
            switch (i) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    i2 = 8438016;
                    break;
                case 1:
                    i2 = 8438272;
                    break;
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                    i2 = 8438528;
                    break;
                case 3:
                    i2 = 8438784;
                    break;
                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    i2 = 8439040;
                    break;
                case 5:
                    i2 = 8439296;
                    break;
                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                    i2 = 8439552;
                    break;
                case 7:
                    i2 = 8439808;
                    break;
                default:
                    return;
            }
            if (z2) {
                u01.a2(i2, 1);
                return;
            }
            Integer num = (Integer) u01.G.get(Integer.valueOf(i2));
            if (num != null) {
                u01.Y1(num.intValue());
            }
        }
    }

    public static void u(String str, int i) {
        if (i >= d().size()) {
            return;
        }
        String[] strArr = (String[]) d().get(i);
        if (str == null || strArr.length <= 0) {
            return;
        }
        lx0 lx0Var = lx0.f363a;
        lx0.i("/sys/devices/system/cpu/cpu0/cpufreq/scaling_governor".replace("cpu0", "cpu" + strArr[0]), str);
    }

    public final boolean a() {
        if (this.b < 0) {
            if (!dl1.w("/proc/ppm")) {
                f30 f30Var = f30.f142a;
                String M = f30.M("path-basic-info", "/proc/ppm", 10000L);
                if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                    this.b = 0;
                }
            }
            this.b = 1;
        }
        return this.b > 0;
    }

    public final qt[] i() {
        String[] g;
        ArrayList d2 = d();
        String[] strArr = new String[d2.size() * 3];
        Iterator it = d2.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            String str = "cpu" + ((String[]) it.next())[0];
            strArr[i2] = "/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq".replace("cpu0", str);
            strArr[i2 + 1] = "/sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq".replace("cpu0", str);
            strArr[i2 + 2] = "/sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq".replace("cpu0", str);
            i2 += 3;
        }
        f30 f30Var = f30.f142a;
        if (f30.u().equals("basic")) {
            g = new String[0];
        } else {
            lx0 lx0Var = lx0.f363a;
            g = lx0.g(strArr);
        }
        int size = d2.size();
        qt[] qtVarArr = new qt[size];
        if (g.length < size) {
            while (i < size) {
                qt qtVar = new qt();
                long kernelPropLong = this.f521a.getKernelPropLong(strArr[i * 3]);
                String str2 = "";
                if (kernelPropLong > -1) {
                    str2 = "" + kernelPropLong;
                }
                qtVar.c = str2;
                qtVarArr[i] = qtVar;
                i++;
            }
        } else {
            while (i < g.length) {
                qt qtVar2 = new qt();
                qtVar2.c = g[i];
                qtVar2.b = g[i + 1];
                qtVar2.f500a = g[i + 2];
                qtVarArr[i / 3] = qtVar2;
                i += 3;
            }
        }
        return qtVarArr;
    }

    public final void v(String str, int i) {
        int i2;
        int i3;
        if (i >= d().size()) {
            return;
        }
        f30 f30Var = f30.f142a;
        if (!f30.u().equals("root")) {
            if (mz.I()) {
                int parseInt = Integer.parseInt(str);
                String str2 = u01.E;
                if (i == 0) {
                    i3 = 4210688;
                } else if (i == 1) {
                    i3 = 4210944;
                } else if (i != 2) {
                    return;
                } else {
                    i3 = 4211200;
                }
                u01.a2(i3, parseInt);
                return;
            }
            if (mz.H()) {
                int parseInt2 = Integer.parseInt(str);
                String str3 = xa1.E;
                if (i == 0) {
                    i2 = 1082147072;
                } else if (i == 1) {
                    i2 = 1082146816;
                } else if (i != 2) {
                    return;
                } else {
                    i2 = 1082147328;
                }
                xa1.Z1(i2, parseInt2 / 1000);
                return;
            }
            return;
        }
        if (mz.I() && a()) {
            lx0 lx0Var = lx0.f363a;
            lx0.l("/proc/ppm/policy/hard_userlimit_max_cpu_freq", i + " " + str);
            return;
        }
        String[] strArr = (String[]) d().get(i);
        if (str == null || strArr.length <= 0) {
            return;
        }
        if (mz.H()) {
            StringBuilder sb = new StringBuilder();
            for (String str4 : strArr) {
                sb.append(str4);
                sb.append(":");
                sb.append(str);
                sb.append(" ");
            }
            String trim = sb.toString().trim();
            lx0 lx0Var2 = lx0.f363a;
            if (!lx0.i("/sys/module/msm_performance/parameters/cpu_max_freq", trim)) {
                lx0.i("/sys/kernel/msm_performance/parameters/cpu_max_freq", trim);
            }
        } else if (mz.I()) {
            s(i);
        }
        lx0 lx0Var3 = lx0.f363a;
        if (lx0.i("/sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq".replace("cpu0", "cpu" + strArr[0]), str)) {
            return;
        }
        lx0.i("/sys/devices/system/cpu/cpufreq/policy" + strArr[0] + "/scaling_max_freq", str);
    }

    public final void w(String str, int i) {
        if (i >= d().size()) {
            return;
        }
        f30 f30Var = f30.f142a;
        if (!f30.u().equals("root")) {
            if (mz.I()) {
                u01.Z1(i, Integer.parseInt(str));
                return;
            } else {
                if (mz.H()) {
                    xa1.Y1(i, Integer.parseInt(str));
                    return;
                }
                return;
            }
        }
        if (mz.I() && a()) {
            lx0 lx0Var = lx0.f363a;
            lx0.l("/proc/ppm/policy/hard_userlimit_min_cpu_freq", i + " " + str);
            return;
        }
        String[] strArr = (String[]) d().get(i);
        if (str == null || strArr.length <= 0) {
            return;
        }
        if (mz.H()) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : strArr) {
                sb.append(str2);
                sb.append(":");
                sb.append(str);
                sb.append(" ");
            }
            String trim = sb.toString().trim();
            lx0 lx0Var2 = lx0.f363a;
            if (!lx0.i("/sys/module/msm_performance/parameters/cpu_min_freq", trim)) {
                lx0.i("/sys/kernel/msm_performance/parameters/cpu_min_freq", trim);
            }
        } else if (mz.I()) {
            s(i);
        }
        lx0 lx0Var3 = lx0.f363a;
        if (lx0.i("/sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq".replace("cpu0", "cpu" + strArr[0]), str)) {
            return;
        }
        lx0.i("/sys/devices/system/cpu/cpufreq/policy" + strArr[0] + "/scaling_min_freq", str);
    }
}
