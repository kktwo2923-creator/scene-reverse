package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ec extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityMiuiCloudProfile h;
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ v80 k;
    public final /* synthetic */ lr0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec(ActivityMiuiCloudProfile activityMiuiCloudProfile, String str, String str2, v80 v80Var, lr0 lr0Var, kz kzVar) {
        super(2, kzVar);
        this.h = activityMiuiCloudProfile;
        this.i = str;
        this.j = str2;
        this.k = v80Var;
        this.l = lr0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ec(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str = this.i;
        ActivityMiuiCloudProfile activityMiuiCloudProfile = this.h;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ed1 ed1Var = new ed1();
            ed1 ed1Var2 = new ed1();
            ed1 ed1Var3 = new ed1();
            ed1Var3.c = "";
            zc1 zc1Var = new zc1();
            try {
                String str2 = activityMiuiCloudProfile.q + "/" + str;
                if (xk1.g(str, "default_cloud.db") && !new File("/odm/etc/default_cloud.json").exists()) {
                    ed1Var.c = "/odm/etc/default_cloud.json Not Found!";
                } else if (!xk1.g(str, "default_cloud.db") || xk1.K0()) {
                    if (!xk1.g(str, "default_cloud.db")) {
                        xk1.A(str2, "path");
                        if (!new File(str2).exists()) {
                            f30 f30Var = f30.f142a;
                            String M = f30.M("path-basic-info", str2, 10000L);
                            if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                                String string = activityMiuiCloudProfile.getString(R.string.miui_not_found);
                                xk1.z(string, "getString(R.string.miui_not_found)");
                                String format = String.format(string, Arrays.copyOf(new Object[]{str2}, 1));
                                xk1.z(format, "format(format, *args)");
                                ed1Var.c = format;
                            }
                        }
                    }
                    vw0 n = ga1.n(activityMiuiCloudProfile.getContext(), str);
                    ed1Var2.c = n;
                    String b = xk1.g(this.j, activityMiuiCloudProfile.r) ? n.b("booster_config") : n.b("common_config");
                    try {
                        String r = b.length() == 0 ? "{}" : new jw0(b).r(2);
                        xk1.z(r, "{\n                      …                        }");
                        b = r;
                    } catch (Exception unused) {
                        zc1Var.c = true;
                    }
                    ed1Var3.c = b;
                } else {
                    ed1Var.c = activityMiuiCloudProfile.getString(R.string.magisk_uninstalled);
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                ed1Var.c = message;
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            dc dcVar = new dc(this.k, ed1Var2, ed1Var, this.h, this.j, ed1Var3, zc1Var, this.l, null);
            this.g = 1;
            if (q30.L1(y01Var, dcVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ec) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
