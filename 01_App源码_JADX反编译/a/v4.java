package a;

import android.widget.EditText;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class v4 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v4(c70 c70Var, boolean z) {
        this.c = 2;
        this.d = z;
        this.e = c70Var;
    }

    public /* synthetic */ v4(p5 p5Var, boolean z, int i) {
        this.c = i;
        this.e = p5Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ArrayList arrayList;
        int i2 = this.c;
        boolean z = this.d;
        Object obj = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActivityAppXposedConfig activityAppXposedConfig = (ActivityAppXposedConfig) obj;
                ex0[] ex0VarArr = ActivityAppXposedConfig.o;
                xk1.A(activityAppXposedConfig, "this$0");
                int i3 = 1;
                activityAppXposedConfig.n = true;
                if (z || (arrayList = activityAppXposedConfig.i) == null || arrayList.size() == 0) {
                    activityAppXposedConfig.i = new ArrayList();
                    sp spVar = activityAppXposedConfig.h;
                    if (spVar == null) {
                        xk1.C1("applistHelper");
                        throw null;
                    }
                    activityAppXposedConfig.i = spVar.d(null, false);
                }
                ex0[] ex0VarArr2 = ActivityAppXposedConfig.o;
                ex0 ex0Var = ex0VarArr2[0];
                gu1 gu1Var = activityAppXposedConfig.d;
                String obj2 = ((EditText) gu1Var.a(ex0VarArr2[0])).getText().toString();
                Locale locale = Locale.getDefault();
                xk1.z(locale, "getDefault()");
                String lowerCase = obj2.toLowerCase(locale);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                boolean z2 = lowerCase.length() > 0;
                String value = activityAppXposedConfig.p().getValue();
                if (value == null) {
                    value = "*";
                }
                activityAppXposedConfig.j = new ArrayList();
                ArrayList arrayList2 = activityAppXposedConfig.i;
                xk1.x(arrayList2);
                int size = arrayList2.size();
                for (0; i < size; i + 1) {
                    ArrayList arrayList3 = activityAppXposedConfig.i;
                    xk1.x(arrayList3);
                    Object obj3 = arrayList3.get(i);
                    xk1.z(obj3, "installedList!![i]");
                    AppInfo appInfo = (AppInfo) obj3;
                    String packageName = appInfo.getPackageName();
                    if (z2) {
                        Locale locale2 = Locale.getDefault();
                        xk1.z(locale2, "getDefault()");
                        String lowerCase2 = packageName.toLowerCase(locale2);
                        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                        if (!am1.d2(lowerCase2, lowerCase)) {
                            String appName = appInfo.getAppName();
                            Locale locale3 = Locale.getDefault();
                            xk1.z(locale3, "getDefault()");
                            String lowerCase3 = appName.toLowerCase(locale3);
                            xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                            i = am1.d2(lowerCase3, lowerCase) ? 0 : i + 1;
                        }
                    }
                    if (!xk1.g(value, "*")) {
                        CharSequence charSequence = appInfo.path;
                        xk1.z(charSequence, "item.path");
                        if (!am1.y2(charSequence, value)) {
                        }
                    }
                    ArrayList arrayList4 = activityAppXposedConfig.j;
                    xk1.x(arrayList4);
                    arrayList4.add(appInfo);
                    activityAppXposedConfig.s(appInfo);
                }
                ArrayList arrayList5 = activityAppXposedConfig.j;
                xk1.x(arrayList5);
                uw.q2(arrayList5, new y3(c4.f, i3));
                fq fqVar = Scene.e;
                nv1.M(new u4(activityAppXposedConfig, 2));
                activityAppXposedConfig.n = false;
                return;
            case 1:
                ActivitySwap activitySwap = (ActivitySwap) obj;
                ex0[] ex0VarArr3 = ActivitySwap.X;
                xk1.A(activitySwap, "this$0");
                Timer timer = new Timer("SwapOFF");
                sm1 sm1Var = activitySwap.Q;
                sm1Var.getClass();
                timer.schedule(new eh(activitySwap, sm1.g(), System.currentTimeMillis(), 0), 0L, 1000L);
                ym1 ym1Var = sm1Var.h;
                if (z) {
                    StringBuilder sb = new StringBuilder(dl1.i("sh ", (String) ym1Var.a(), " disable_swap "));
                    sb.append(am1.d2(sm1Var.d(), "loop") ? "1" : "0");
                    sb.append("\nrm -f " + sm1Var.b);
                    String sb2 = sb.toString();
                    xk1.z(sb2, "sb.toString()");
                    f30 f30Var = f30.f142a;
                    f30.m(sb2);
                } else {
                    StringBuilder sb3 = new StringBuilder(dl1.i("sh ", (String) ym1Var.a(), " disable_swap "));
                    sb3.append(am1.d2(sm1Var.d(), "loop") ? "1" : "0");
                    String sb4 = sb3.toString();
                    xk1.z(sb4, "sb.toString()");
                    f30 f30Var2 = f30.f142a;
                    f30.m(sb4);
                }
                timer.cancel();
                fq fqVar2 = Scene.e;
                nv1.M(new yg(activitySwap, 6));
                return;
            default:
                c70 c70Var = (c70) obj;
                xk1.A(c70Var, "this$0");
                ta1 ta1Var = c70Var.c;
                if (z) {
                    ta1.c(ta1Var);
                    return;
                } else {
                    ta1Var.a();
                    return;
                }
        }
    }
}
