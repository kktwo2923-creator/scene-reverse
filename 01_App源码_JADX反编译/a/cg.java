package a;

import android.content.res.AssetManager;
import android.os.Build;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.io.File;
import java.util.Locale;

/* loaded from: classes.dex */
public final class cg extends om1 implements as0 {
    public final /* synthetic */ nx g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(nx nxVar, kz kzVar) {
        super(2, kzVar);
        this.g = nxVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new cg(this.g, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x003c, code lost:
    
        if (a.xk1.g(a.sg0.g(r4, "toolkit/busybox", "busybox", r11), r3) == false) goto L33;
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityStartSplash activityStartSplash = (ActivityStartSplash) this.g.d;
        xk1.A(activityStartSplash, "context");
        w51 w51Var = new w51(activityStartSplash, 3);
        nt ntVar = new nt(16);
        String str = sg0.f545a;
        String d = sg0.d(activityStartSplash, "busybox");
        if (!dl1.w(d)) {
            AssetManager assets = activityStartSplash.getAssets();
            xk1.z(assets, "context.assets");
        }
        if (ga1.t()) {
            ntVar.run();
        } else {
            if (!ga1.t()) {
                String string = activityStartSplash.getString(R.string.config_toolkit_install_path);
                xk1.z(string, "context.getString(R.stri…fig_toolkit_install_path)");
                String d2 = sg0.d(activityStartSplash, string);
                if ((!new File(wk1.e(d2, "/md5sum")).exists() || !new File(wk1.e(d2, "/busybox_1_34_1")).exists()) && !ga1.t()) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    xk1.z(strArr, "SUPPORTED_ABIS");
                    String g2 = sq.g2(strArr, " ");
                    Locale locale = Locale.getDefault();
                    xk1.z(locale, "getDefault()");
                    String lowerCase = g2.toLowerCase(locale);
                    xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (am1.d2(lowerCase, "arm")) {
                        String string2 = activityStartSplash.getString(R.string.config_toolkit_install_path);
                        xk1.z(string2, "context.getString(R.stri…fig_toolkit_install_path)");
                        String d3 = sg0.d(activityStartSplash, string2);
                        String concat = string2.concat("/busybox");
                        String d4 = sg0.d(activityStartSplash, concat);
                        if (dl1.w(d4)) {
                            String j = sg0.j(activityStartSplash, "addin/install_busybox.sh", string2.concat("/install_busybox.sh"));
                            if (j != null) {
                                String str2 = "sh " + j + " " + d3;
                                xk1.A(str2, "shell");
                                f30 f30Var = f30.f142a;
                                f30.m(str2);
                            }
                        } else {
                            AssetManager assets2 = activityStartSplash.getAssets();
                            xk1.z(assets2, "context.assets");
                            if (xk1.g(sg0.g(assets2, "toolkit/busybox", concat, activityStartSplash), d4)) {
                                w51Var.j(d4);
                            }
                        }
                    }
                    int i = w80.f674a;
                    String string3 = activityStartSplash.getString(R.string.busybox_nonsupport);
                    xk1.z(string3, "context.getString(R.string.busybox_nonsupport)");
                    nv1.a(activityStartSplash, "", string3, new nt(0)).b(false);
                }
            }
            ntVar.run();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        cg cgVar = (cg) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        cgVar.e(ur1Var);
        return ur1Var;
    }
}
