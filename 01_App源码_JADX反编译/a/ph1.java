package a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.omarea.Scene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class ph1 extends nu0 {
    public static boolean i;
    public final Context e;
    public final int f;
    public final int g;
    public final String h;

    public ph1(Context context) {
        xk1.A(context, "context");
        this.e = context;
        this.f = 8000;
        this.g = 15000;
        this.h = "http://download.omarea.com/toolkit/";
    }

    public static final String m(ph1 ph1Var) {
        ph1Var.getClass();
        String B = mz.B();
        String w = mz.w();
        Locale locale = Locale.ENGLISH;
        String l = dl1.l(locale, "ENGLISH", w, locale, "this as java.lang.String).toLowerCase(locale)");
        return sq.Z1(new String[]{"waipio", "waipiop", "cape", "capep", "ukee"}, l) ? l : B;
    }

    public static final String n(ph1 ph1Var) {
        ph1Var.getClass();
        rt rtVar = new rt();
        String o = rt.o("");
        if (mz.I()) {
            return rtVar.a() ? dl1.i("dimensity-", o, "-ppm") : dl1.h("dimensity-", o);
        }
        new rt();
        return mz.H() ? dl1.h("snapdragon-", o) : dl1.h("unknown-", o);
    }

    @Override // a.nu0
    public final int c() {
        return this.f;
    }

    @Override // a.nu0
    public final int d() {
        return this.g;
    }

    public final long o(String str) {
        Context context = this.e;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        try {
            f30 f30Var = f30.f142a;
            String o = f30.o();
            String concat = ga1.j().concat("/cloud-scheduler-v2");
            nh1 nh1Var = new nh1(this, str, o, packageInfo);
            xw0 xw0Var = new xw0();
            nh1Var.i(xw0Var);
            jw0 jw0Var = new jw0(f(g(xw0Var, concat)));
            rw rwVar = new rw();
            rwVar.c(jw0Var);
            if (rwVar.k.length() > 0) {
                q30.K0(q30.b(za0.b), null, new oh1(this, rwVar, null), 3);
            }
            return rwVar.d;
        } catch (Exception unused) {
            return -1L;
        }
    }

    public final void p() {
        String[] strArr;
        if (i) {
            return;
        }
        new rt();
        String w = mz.w();
        String B = mz.B();
        if (w.length() > 0 || B.length() > 0) {
            jw0 jw0Var = new jw0();
            jw0Var.o(w, "machine");
            jw0Var.o(B, "platform");
            jw0Var.o(Build.MANUFACTURER, "manufacturer");
            jw0Var.o(mz.y(), "marketName");
            fq fqVar = Scene.e;
            Locale locale = nv1.u().getResources().getConfiguration().getLocales().get(0);
            if (locale != null) {
                jw0Var.o(locale.getLanguage(), "locale");
            }
            ArrayList d = rt.d();
            if (d != null) {
                Iterator it = d.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    jw0 jw0Var2 = new jw0();
                    jw0Var2.o(rt.m(i2), "governor");
                    jw0Var2.o(new hw0(lx0.d("/sys/devices/system/cpu/cpu0/cpufreq/scaling_available_governors").split("[ ]+")), "governors");
                    jw0Var2.o(new hw0((String[]) next), "related_cpus");
                    jw0Var2.o(new hw0(rt.c(i2)), "frequencies");
                    jw0 jw0Var3 = new jw0();
                    for (Map.Entry entry : rt.l(i2).entrySet()) {
                        jw0Var3.o(entry.getValue(), (String) entry.getKey());
                    }
                    jw0Var2.o(jw0Var3, "governor_params");
                    jw0Var.o(jw0Var2, "cluster" + i2);
                    i2 = i3;
                }
            }
            ls0 ls0Var = new ls0();
            if (ls0.i()) {
                jw0 jw0Var4 = new jw0();
                jw0Var4.o(new hw0(ls0Var.c()), "frequencies");
                jw0Var4.o(new hw0(ls0.e()), "governors");
                jw0Var4.o(ls0.d(), "governor");
                if (ls0.i()) {
                    lx0 lx0Var = lx0.f363a;
                    String d2 = lx0.d("/sys/class/kgsl/kgsl-3d0/freq_table_mhz");
                    if (!d2.isEmpty()) {
                        strArr = d2.split("[ ]+");
                        jw0Var4.o(new hw0(strArr), "freq_table_mhz");
                        jw0Var.o(jw0Var4, "adreno-gpu");
                    }
                }
                strArr = new String[0];
                jw0Var4.o(new hw0(strArr), "freq_table_mhz");
                jw0Var.o(jw0Var4, "adreno-gpu");
            } else if (mz.p("/proc/gpufreq/gpufreq_opp_dump")) {
                jw0Var.o(lx0.d("/proc/gpufreq/gpufreq_opp_dump"), "mali-gpu");
            } else if (mz.p("/proc/gpufreqv2/stack_signed_opp_table")) {
                jw0Var.o(lx0.d("/proc/gpufreqv2/stack_signed_opp_table"), "mali-gpu-v2");
            }
            lx0 lx0Var2 = lx0.f363a;
            jw0Var.o(lx0.d("/proc/cpuinfo"), "cpuInfo");
            String concat = ga1.j().concat("/hardware-properties2");
            String jw0Var5 = jw0Var.toString();
            xk1.z(jw0Var5, "json.toString()");
            byte[] bytes = jw0Var5.getBytes(gv.f197a);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            am1.D2(nu0.j(this, concat, bytes)).toString();
        }
        i = true;
    }
}
