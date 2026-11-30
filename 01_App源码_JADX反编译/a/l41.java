package a;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class l41 {
    public static long c;
    public static g41 d;

    /* renamed from: a, reason: collision with root package name */
    public final ip1 f340a = new ip1();
    public final ym1 b = new ym1(ps.g);

    public static f41 a(l41 l41Var) {
        l41Var.getClass();
        f30 f30Var = f30.f142a;
        String M = f30.M("get-accurate-fps", "", null);
        if (xk1.g(M, "error") || M.length() <= 0) {
            return null;
        }
        jw0 jw0Var = new jw0(M);
        f41 f41Var = new f41();
        f41Var.b = "";
        f41Var.f144a = ((int) (jw0Var.c("fps") * 10)) / 10.0d;
        f41Var.b = jw0Var.h("layer");
        jw0Var.d("jank");
        jw0Var.d("big_jank");
        jw0Var.d("frame_time");
        if (jw0Var.f295a.containsKey("frame_sequence") && !xk1.g(jw0Var.a("frame_sequence"), jw0.c)) {
            f41Var.c = xk1.k0(jw0Var, "frame_sequence");
        }
        return f41Var;
    }

    public static g41 b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        f30 f30Var = f30.f142a;
        String M = f30.M("adb-monitor-full", "", null);
        if (xk1.g(M, "error") || M.length() <= 0) {
            return null;
        }
        jw0 jw0Var = new jw0(M);
        g41 g41Var = new g41();
        g41Var.f270a = xk1.i0(jw0Var);
        g41Var.g = xk1.k0(jw0Var, "cpu_cycles");
        g41Var.h = xk1.k0(jw0Var, "cpu_instructions");
        g41Var.b = xk1.k0(jw0Var, "cpu_freq");
        g41Var.c = jw0Var.d("gpu_freq") / 1000;
        g41Var.d = jw0Var.d("gpu_load");
        g41Var.f = jw0Var.d("ddr_freq");
        double d2 = 10;
        g41Var.i = ((int) (jw0Var.c("cpu_temp") * d2)) / 10.0d;
        g41Var.e = ((int) (jw0Var.c("fps") * d2)) / 10.0d;
        c = elapsedRealtime;
        d = g41Var;
        return g41Var;
    }

    public static j41 c() {
        g41 g41Var;
        if (SystemClock.elapsedRealtime() - c < 500 && (g41Var = d) != null) {
            return g41Var;
        }
        f30 f30Var = f30.f142a;
        String M = f30.M("adb-monitor-min", "", null);
        if (xk1.g(M, "error")) {
            return null;
        }
        jw0 jw0Var = new jw0(M);
        j41 j41Var = new j41();
        j41Var.f270a = xk1.i0(jw0Var);
        j41Var.b = xk1.k0(jw0Var, "cpu_freq");
        j41Var.c = jw0Var.d("gpu_freq") / 1000;
        j41Var.d = jw0Var.d("gpu_load");
        j41Var.e = ((int) (jw0Var.c("fps") * 10)) / 10.0d;
        return j41Var;
    }
}
