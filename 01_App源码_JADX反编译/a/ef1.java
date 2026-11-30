package a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityMonitorDesigner;
import com.omarea.vtools.activities.ActivityOtherSettings;
import com.omarea.vtools.activities.ActivityPowerBench;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ef1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ef1(Object obj, int i, Object obj2) {
        super(1);
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ef1(Object obj, Object obj2, int i) {
        super(1);
        this.d = i;
        this.f = obj;
        this.e = obj2;
    }

    public final void a(int i) {
        Resources c;
        int i2 = this.d;
        int i3 = 2;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (i2) {
            case 7:
                cd1 cd1Var = (cd1) obj2;
                int i4 = i * 100;
                cd1Var.c = i4;
                fq fqVar = Scene.e;
                nv1.E().edit().putInt("monitor_general2_refresh", i4).commit();
                ex0[] ex0VarArr = ActivityMonitorDesigner.o;
                ((ActivityMonitorDesigner) obj).q().setRefreshInterval(cd1Var.c);
                break;
            case 8:
                if (i == 1) {
                    ym1 ym1Var = fe1.d;
                    fe1 z = mz.z();
                    Context context = ((ActivityOtherSettings) obj).getContext();
                    Locale locale = Locale.ENGLISH;
                    xk1.z(locale, "ENGLISH");
                    z.getClass();
                    c = fe1.c(context, locale);
                } else if (i != 2) {
                    ym1 ym1Var2 = fe1.d;
                    fe1 z2 = mz.z();
                    Context context2 = ((ActivityOtherSettings) obj).getContext();
                    Locale locale2 = Locale.CHINESE;
                    xk1.z(locale2, "CHINESE");
                    z2.getClass();
                    c = fe1.c(context2, locale2);
                } else {
                    c = ((ActivityOtherSettings) obj).getResources();
                }
                String str = ((mj1) ((ArrayList) obj2).get(i)).c;
                ym1 ym1Var3 = fe1.d;
                fe1 z3 = mz.z();
                xk1.x(str);
                z3.getClass();
                if (!fe1.a(c, str)) {
                    fq fqVar2 = Scene.e;
                    nv1.Y(">_<", 0);
                    break;
                } else {
                    fq fqVar3 = Scene.e;
                    nv1.Y("^_^\n".concat(str), 0);
                    break;
                }
            case 9:
                if (i != 0) {
                    int i5 = w80.f674a;
                    ActivityPowerBench activityPowerBench = (ActivityPowerBench) obj2;
                    String string = activityPowerBench.getString(R.string.fps_export_csv);
                    xk1.z(string, "getString(R.string.fps_export_csv)");
                    String string2 = activityPowerBench.getString(R.string.fps_export_confirm);
                    xk1.z(string2, "getString(R.string.fps_export_confirm)");
                    nv1.j(activityPowerBench, string, dl1.m(new Object[]{(String) obj}, 1, string2, "format(format, *args)"), new vd(activityPowerBench, i3), null);
                    break;
                } else {
                    ActivityPowerBench activityPowerBench2 = (ActivityPowerBench) obj2;
                    hm1 hm1Var = new hm1(activityPowerBench2, activityPowerBench2.getThemeMode());
                    ex0[] ex0VarArr2 = ActivityPowerBench.U;
                    hm1Var.l(activityPowerBench2.E(), ((String) obj) + ".jpg");
                    break;
                }
            case 10:
                if (i > -1) {
                    String str2 = ((String[]) obj2)[i];
                    View view = (View) obj;
                    xk1.y(view, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) view).setText(str2);
                    break;
                }
                break;
            default:
                ze0 ze0Var = ((sj0) obj2).l;
                String str3 = (String) obj;
                Integer valueOf = i > -50 ? Integer.valueOf(i) : null;
                ze0Var.getClass();
                xk1.A(str3, "app");
                ql qlVar = ze0Var.d;
                if (valueOf != null) {
                    qlVar.N(str3, valueOf.toString());
                    break;
                } else {
                    qlVar.N(str3, "auto");
                    break;
                }
        }
    }

    public final void c(xw0 xw0Var) {
        int i = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.v("files", (ArrayList) obj2);
                xw0Var.o((String) obj, "dst");
                break;
            case 1:
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.x("fields", (String[]) obj2);
                xw0Var.o((hw0) obj, "rows");
                break;
            case 3:
                xk1.A(xw0Var, "$this$$receiver");
                int i2 = 1;
                xw0Var.o(1, "formatVersion");
                String[] strArr = (String[]) obj2;
                n1 n1Var = (n1) obj;
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str : strArr) {
                    String name = new File(str).getName();
                    xk1.z(name, "name");
                    n1Var.getClass();
                    af1 af1Var = new af1(name, n1.n(name), n1Var, i2);
                    xw0 xw0Var2 = new xw0();
                    af1Var.i(xw0Var2);
                    arrayList.add(xw0Var2);
                }
                xw0Var.v("splits", arrayList);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o("sceneN1/threads", "branch");
                xw0Var.o(((PackageInfo) obj2).versionName, "versionName");
                xw0Var.o(Integer.valueOf(Build.VERSION.SDK_INT), "osVersion");
                ph1 ph1Var = (ph1) obj;
                xw0Var.o(ph1.m(ph1Var), "platform");
                xw0Var.o(mz.w(), "machine");
                xw0Var.o(ph1.n(ph1Var), "scheme");
                break;
        }
    }

    public final void e(mj1 mj1Var) {
        int i = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (i) {
            case 1:
                xk1.A(mj1Var, "it");
                a90 a90Var = (a90) obj2;
                if (!a90Var.p0 && !a90Var.v0) {
                    a90Var.X((View) obj);
                    break;
                }
                break;
            default:
                xk1.A(mj1Var, "<anonymous parameter 0>");
                d90 d90Var = (d90) obj2;
                if (!d90Var.d && !d90Var.m) {
                    ListAdapter f0 = xk1.f0((View) obj);
                    xk1.y(f0, "null cannot be cast to non-null type com.omarea.common.ui.AdapterItemChooser2");
                    ck ckVar = (ck) f0;
                    ArrayList arrayList = ckVar.i;
                    boolean[] a2 = ckVar.a();
                    b90 b90Var = d90Var.l;
                    if (b90Var != null) {
                        b90Var.a(arrayList, a2);
                    }
                    u80 u80Var = d90Var.i;
                    if (u80Var != null) {
                        u80Var.a();
                        break;
                    }
                }
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                c((xw0) obj);
                break;
            case 1:
                e((mj1) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                e((mj1) obj);
                break;
            case 3:
                c((xw0) obj);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                c((xw0) obj);
                break;
            case 5:
                c((xw0) obj);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                String str = (String) obj;
                xk1.A(str, "id2");
                q30.K0(q30.b(za0.b), null, new r9((String) obj2, str, (ActivityFpsSession) obj3, null), 3);
                break;
            case 7:
                a(((Number) obj).intValue());
                break;
            case 8:
                a(((Number) obj).intValue());
                break;
            case 9:
                a(((Number) obj).intValue());
                break;
            case 10:
                a(((Number) obj).intValue());
                break;
            case 11:
                a(((Number) obj).intValue());
                break;
            default:
                ((zt0) obj3).e.removeCallbacks((Runnable) obj2);
                break;
        }
        return ur1Var;
    }
}
