package a;

import android.content.Context;
import com.omarea.model.ZramMMStat;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class sm1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f551a;
    public final String b = "/data/swapfile";
    public final String c = "/sys/block/zram0/backing_dev";
    public final String d = "/sys/block/zram0/hybridswap_loop_device";
    public final String e = "/sys/block/zram0/smartswap_loop_device";
    public final String f = "/sys/kernel/mm/memcompress/stat";
    public final String g = "/sys/kernel/mm/memcompress/compressor";
    public final ym1 h = new ym1(new pm1(this, 2));
    public final ym1 i = new ym1(new pm1(this, 0));
    public final ym1 j = new ym1(new pm1(this, 1));
    public final ym1 k = new ym1(new pm1(this, 3));
    public final String l = "/sys/module/oplus_bsp_zram_opt/parameters";
    public final String m = "/proc/oplus_mem/swappiness_para";

    public sm1(Context context) {
        this.f551a = context;
    }

    public static String a() {
        Object obj;
        lx0 lx0Var = lx0.f363a;
        Iterator it = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String str = (String) obj;
            if (am1.z2(str, "[") && am1.e2(str, "]", false)) {
                break;
            }
        }
        String str2 = (String) obj;
        return str2 != null ? am1.D2(am1.t2(am1.t2(str2, "[", ""), "]", "")).toString() : "";
    }

    public static ArrayList c() {
        lx0 lx0Var = lx0.f363a;
        String t2 = am1.t2(am1.t2(lx0.d("/proc/swaps"), "\t\t", "\t"), "\t", " ");
        while (am1.d2(t2, "  ")) {
            t2 = am1.t2(t2, "  ", " ");
        }
        return ww.Q2(am1.w2(t2, new String[]{"\n"}, 0, 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int g() {
        String obj;
        Iterator it;
        String property;
        try {
            property = System.getProperty("vtools.swap.loop");
        } catch (Exception unused) {
        }
        if (property != null && property.length() != 0) {
            obj = am1.E2(property).toString();
            String str = (String) ww.E2(am1.w2(obj, new String[]{"/"}, 0, 6));
            String str2 = (str != null || am1.d2(str, "loop")) ? str : null;
            it = c().iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (am1.z2(str3, "/swapfile ") || am1.z2(str3, "/data/swapfile ") || (str2 != null && am1.d2(str3, str2))) {
                    ArrayList Q2 = ww.Q2(am1.w2(str3, new String[]{" "}, 0, 6));
                    try {
                        return Integer.parseInt((String) Q2.get(3)) / 1024;
                    } catch (Exception unused2) {
                        return -1;
                    }
                }
            }
            return -1;
        }
        f30 f30Var = f30.f142a;
        String M = f30.M("get-prop", "vtools.swap.loop", null);
        obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
        String str4 = (String) ww.E2(am1.w2(obj, new String[]{"/"}, 0, 6));
        if (str4 != null) {
        }
        it = c().iterator();
        while (it.hasNext()) {
        }
        return -1;
    }

    public static int h() {
        lx0 lx0Var = lx0.f363a;
        try {
            long j = 1024;
            return (int) ((Long.parseLong(lx0.d("/sys/block/zram0/disksize")) / j) / j);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int j() {
        Iterator it = c().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (am1.z2(str, "/block/zram0 ") || am1.z2(str, "/dev/block/zram0 ")) {
                ArrayList Q2 = ww.Q2(am1.w2(str, new String[]{" "}, 0, 6));
                try {
                    return Integer.parseInt((String) Q2.get(3)) / 1024;
                } catch (Exception unused) {
                    return -1;
                }
            }
        }
        return -1;
    }

    public static ZramMMStat m(String str) {
        List list;
        xk1.A(str, "zram");
        f30 f30Var = f30.f142a;
        if (!xk1.g(f30.u(), "root")) {
            return null;
        }
        ZramMMStat zramMMStat = new ZramMMStat();
        lx0 lx0Var = lx0.f363a;
        String d = lx0.d("/sys/block/" + str + "/mm_stat");
        Pattern compile = Pattern.compile("[ ]+");
        xk1.z(compile, "compile(pattern)");
        xk1.A(d, "input");
        am1.u2(0);
        Matcher matcher = compile.matcher(d);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i = 0;
            do {
                arrayList.add(d.subSequence(i, matcher.start()).toString());
                i = matcher.end();
            } while (matcher.find());
            arrayList.add(d.subSequence(i, d.length()).toString());
            list = arrayList;
        } else {
            list = xk1.D0(d.toString());
        }
        if (list.size() > 1) {
            zramMMStat.setOrigDataSize((String) list.get(0));
            zramMMStat.setComprDataSize((String) list.get(1));
            zramMMStat.setMemUsed((String) list.get(2));
            zramMMStat.setMemLimit((String) list.get(3));
            if (zramMMStat.getMemUsed().length() > 0) {
                if (zramMMStat.getComprDataSize().length() > zramMMStat.getMemUsed().length()) {
                    zramMMStat.setAbnormal(true);
                    zramMMStat.setComprDataSize(zramMMStat.getMemUsed());
                } else {
                    Long a2 = yl1.a2(zramMMStat.getComprDataSize());
                    long longValue = a2 != null ? a2.longValue() : 0L;
                    Long a22 = yl1.a2(zramMMStat.getMemUsed());
                    if (((long) ((longValue * 1.15d) + 31457280)) < (a22 != null ? a22.longValue() : 0L) && am1.z2(lx0.c(), "5.")) {
                        zramMMStat.setAbnormal(true);
                        zramMMStat.setComprDataSize(zramMMStat.getMemUsed());
                    }
                }
            }
        } else {
            if (mz.p("/sys/block/" + str + "/mem_used_total")) {
                zramMMStat.setOrigDataSize(lx0.d("/sys/block/" + str + "/orig_data_size"));
                zramMMStat.setComprDataSize(lx0.d("/sys/block/" + str + "/compr_data_size"));
                zramMMStat.setMemUsed("");
                zramMMStat.setAbnormal(false);
                zramMMStat.setMemUsed(lx0.d("/sys/block/" + str + "/mem_used_total"));
                zramMMStat.setMemLimit(lx0.d("/sys/block/" + str + "/mem_limit"));
                zramMMStat.setMemUsedMax(lx0.d("/sys/block/" + str + "/mem_used_max"));
            }
        }
        return zramMMStat;
    }

    public final boolean b() {
        return ((Boolean) this.j.a()).booleanValue();
    }

    public final String d() {
        String obj;
        String str;
        String property;
        if (e()) {
            lx0 lx0Var = lx0.f363a;
            String t2 = am1.t2(am1.t2(lx0.d("/proc/swaps"), "\t\t", "\t"), "\t", " ");
            if (am1.d2(t2, "/swapfile")) {
                return this.b;
            }
            try {
                property = System.getProperty("vtools.swap.loop");
            } catch (Exception unused) {
            }
            if (property != null && property.length() != 0) {
                obj = am1.E2(property).toString();
                str = (String) ww.E2(am1.w2(obj, new String[]{"/"}, 0, 6));
                if (str == null && !xk1.g(str, "error") && am1.d2(t2, str)) {
                    return str;
                }
            }
            f30 f30Var = f30.f142a;
            String M = f30.M("get-prop", "vtools.swap.loop", null);
            obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
            str = (String) ww.E2(am1.w2(obj, new String[]{"/"}, 0, 6));
            if (str == null) {
            }
        }
        return "";
    }

    public final boolean e() {
        String str = this.b;
        xk1.A(str, "path");
        if (new File(str).exists()) {
            return true;
        }
        f30 f30Var = f30.f142a;
        String M = f30.M("path-basic-info", str, 10000L);
        return am1.z2(M, "dir") || am1.z2(M, "file");
    }

    public final int f() {
        long j;
        if (!e()) {
            return 0;
        }
        try {
            String str = this.b;
            xk1.A(str, "path");
            f30 f30Var = f30.f142a;
            String M = f30.M("path-basic-info", str, 10000L);
            if (am1.d2(M, ",")) {
                String substring = M.substring(am1.j2(M, ",", 0, false, 6) + 1);
                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                j = Long.parseLong(substring);
            } else {
                j = -1;
            }
        } catch (Exception unused) {
            j = 0;
        }
        long j2 = 1024;
        return (int) ((j / j2) / j2);
    }

    public final Long i() {
        String memUsed;
        Long l = null;
        for (String str : (String[]) this.k.a()) {
            ZramMMStat m = m(str);
            if (m != null && (memUsed = m.getMemUsed()) != null) {
                long longValue = l != null ? l.longValue() : 0L;
                Long a2 = yl1.a2(memUsed);
                l = Long.valueOf(((a2 != null ? a2.longValue() : 0L) / 1024) + longValue);
            }
        }
        return l;
    }

    public final String k() {
        String str;
        lx0 lx0Var = lx0.f363a;
        y61 a2 = lx0.a(new String[]{this.c, this.d, this.e});
        if (a2 == null || (str = (String) a2.d) == null) {
            str = "";
        }
        return am1.t2(am1.t2(str, "(", ""), ")", "");
    }

    public final String l(int i, boolean z) {
        StringBuilder sb = new StringBuilder();
        dl1.u("sh ", (String) this.h.a(), " enable_swap ", sb);
        sb.append(z ? "1" : "0");
        if (i > -2) {
            sb.append(" " + i);
        }
        mk1 mk1Var = new mk1(this.f551a);
        String sb2 = sb.toString();
        xk1.z(sb2, "sb.toString()");
        f30 f30Var = f30.f142a;
        return mk1Var.a(f30.m(sb2), false);
    }
}
