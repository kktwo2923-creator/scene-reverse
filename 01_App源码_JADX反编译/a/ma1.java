package a;

import android.app.Application;
import com.omarea.Scene;
import java.io.File;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ma1 {
    public static Boolean b;

    /* renamed from: a, reason: collision with root package name */
    public final Application f370a;

    public ma1() {
        fq fqVar = Scene.e;
        this.f370a = nv1.u();
    }

    public static void b(ma1 ma1Var) {
        String str = sg0.f545a;
        if (new File(sg0.d(ma1Var.f370a, "threads.json")).exists()) {
            return;
        }
        q30.K0(q30.b(za0.b), null, new la1(ma1Var, "threads.json", null), 3);
    }

    public final void a() {
        String str = sg0.f545a;
        File[] listFiles = new File(sg0.c(this.f370a)).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                String name = file.getName();
                xk1.z(name, "name");
                Locale locale = Locale.ENGLISH;
                String l = dl1.l(locale, "ENGLISH", name, locale, "this as java.lang.String).toLowerCase(locale)");
                if ((am1.e2(l, ".json", false) && (am1.z2(l, "manifest") || am1.z2(l, "profile_init") || am1.z2(l, "profile") || am1.z2(l, "_"))) || ((am1.e2(l, ".sh", false) && (am1.z2(l, "powercfg") || am1.z2(l, "_"))) || (am1.e2(l, ".conf", false) && (am1.z2(l, "ddr_") || am1.z2(l, "fas_") || am1.z2(l, "l3_") || am1.z2(l, "fps_"))))) {
                    new File(file.getAbsolutePath()).delete();
                }
            }
        }
        a41.g = null;
        a41.f = null;
        f30 f30Var = f30.f142a;
        f30.A("version-update");
    }
}
