package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class t10 {

    /* renamed from: a, reason: collision with root package name */
    public String f570a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;

    public t10() {
        Object obj;
        String str;
        lx0 lx0Var = lx0.f363a;
        boolean z = true;
        if (lx0.d.length() == 0) {
            Iterator it = am1.w2(lx0.d("/proc/mounts"), new String[]{"\n"}, 0, 6).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (am1.z2((String) obj, "debugfs")) {
                        break;
                    }
                }
            }
            String str2 = (String) obj;
            String str3 = "";
            if (str2 != null && (str = (String) am1.w2(str2, new String[]{""}, 0, 6).get(1)) != null) {
                str3 = str;
            }
            lx0.d = str3;
        }
        this.b = wk1.e(lx0.d, "/clk/measure_only_mccc_clk/clk_measure");
        this.c = "/sys/devices/system/cpu/bus_dcvs/DDR/cur_freq";
        this.d = mz.I();
        if (!dl1.w("/sys/module/xring_thermal")) {
            f30 f30Var = f30.f142a;
            String M = f30.M("path-basic-info", "/sys/module/xring_thermal", 10000L);
            z = am1.z2(M, "dir") || am1.z2(M, "file");
        }
        this.e = z;
        f30 f30Var2 = f30.f142a;
        this.f = xk1.g(f30.u(), "root");
        this.g = "/sys/class/devfreq/mtk-dvfsrc-devfreq/available_frequencies";
    }
}
