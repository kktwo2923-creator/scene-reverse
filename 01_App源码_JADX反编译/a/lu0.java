package a;

import android.os.Build;
import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AccountPointsResponse;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Locale;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class lu0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f359a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lu0(Object obj, Serializable serializable, Object obj2, int i) {
        this.f359a = i;
        this.c = obj;
        this.b = serializable;
        this.d = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object f;
        int i = this.f359a;
        Object obj = this.d;
        Serializable serializable = this.b;
        Object obj2 = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                nu0 nu0Var = (nu0) obj2;
                String str = (String) serializable;
                jw0 jw0Var = (jw0) obj;
                xk1.A(nu0Var, "this$0");
                xk1.A(str, "$url");
                xk1.A(jw0Var, "$json");
                String obj3 = am1.D2(nu0Var.g(jw0Var, str)).toString();
                if (obj3.length() > 0) {
                    return obj3;
                }
                return null;
            case 1:
                ji1 ji1Var = (ji1) obj2;
                String str2 = (String) serializable;
                String str3 = (String) obj;
                xk1.A(ji1Var, "this$0");
                xk1.A(str2, "$uid");
                xk1.A(str3, "$password");
                try {
                    String concat = ga1.j().concat("/account-integral");
                    jw0 jw0Var2 = new jw0();
                    Locale p = ji1Var.p();
                    if (p != null) {
                        jw0Var2.o(p.getLanguage(), "locale");
                    }
                    jw0Var2.o(str2, "uid");
                    jw0Var2.o(ji1.r(str3), "password");
                    String obj4 = am1.D2(ji1Var.g(jw0Var2, concat)).toString();
                    if (obj4.length() <= 0) {
                        return null;
                    }
                    try {
                        new AccountPointsResponse();
                        if (obj4.length() != 0) {
                            jw0 jw0Var3 = new jw0(obj4);
                            if (!up1.b(jw0Var3)) {
                                f = up1.f(jw0Var3, AccountPointsResponse.class);
                                ((AccountPointsResponse) f).setDetail(obj4);
                                return (AccountPointsResponse) f;
                            }
                        }
                        f = null;
                        ((AccountPointsResponse) f).setDetail(obj4);
                        return (AccountPointsResponse) f;
                    } catch (Exception unused) {
                        return null;
                    }
                } catch (Exception unused2) {
                    Log.e("Scene", "Cloud Request(exchangeCode), Fail!");
                    return null;
                }
            default:
                ActivityStartSplash activityStartSplash = (ActivityStartSplash) obj2;
                cd1 cd1Var = (cd1) serializable;
                Process process = (Process) obj;
                fc0 fc0Var = ActivityStartSplash.q;
                xk1.A(activityStartSplash, "this$0");
                xk1.A(cd1Var, "$shizukuVersion");
                String d = sg0.d(activityStartSplash, "rish.sh");
                ym1 ym1Var = ls1.b;
                String d2 = wk1.d("export port=", nv1.w().f236a);
                String str4 = activityStartSplash.o;
                StringBuilder sb = new StringBuilder("sh ");
                sb.append(d);
                sb.append(" -c '");
                sb.append(d2);
                sb.append(";sh ");
                String k = dl1.k(sb, str4, "'");
                StringBuilder sb2 = new StringBuilder("sh /storage/emulated/0/Android/data/com.omarea.vtools/rish.sh -c '");
                sb2.append(d2);
                sb2.append(";sh ");
                String str5 = activityStartSplash.p;
                String k2 = dl1.k(sb2, str5, "'");
                StringBuilder sb3 = new StringBuilder("sh ");
                sb3.append(d);
                sb3.append(" -c '");
                sb3.append(d2);
                sb3.append(";sh ");
                String k3 = dl1.k(sb3, str5, "'");
                if (Build.VERSION.SDK_INT >= 30) {
                    k = cd1Var.c > 1086 ? k3 : k2;
                }
                String e = wk1.e(k, "\nexit 0");
                OutputStream outputStream = process.getOutputStream();
                byte[] bytes = e.getBytes(gv.f197a);
                xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                outputStream.flush();
                outputStream.close();
                return Integer.valueOf(process.waitFor());
        }
    }
}
