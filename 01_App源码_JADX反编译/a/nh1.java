package a;

import android.content.pm.PackageInfo;
import android.os.Build;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.fps.CpuFrequencyStat;
import com.omarea.ui.fps.CpuFrequencyView;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class nh1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh1(ph1 ph1Var, String str, String str2, PackageInfo packageInfo) {
        super(1);
        this.d = 1;
        this.e = ph1Var;
        this.f = str;
        this.g = str2;
        this.h = packageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nh1(Serializable serializable, Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.d = i;
        this.f = serializable;
        this.g = obj;
        this.h = obj2;
        this.e = obj3;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        Object obj = this.h;
        Object obj2 = this.g;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o((String) serializable, "branch");
                xw0Var.o((String) obj2, "daemonVersion");
                xw0Var.o(((PackageInfo) obj).versionName, "versionName");
                xw0Var.o(Integer.valueOf(Build.VERSION.SDK_INT), "osVersion");
                ph1 ph1Var = (ph1) obj3;
                xw0Var.o(ph1.m(ph1Var), "platform");
                xw0Var.o(mz.w(), "machine");
                xw0Var.o(ph1.n(ph1Var), "scheme");
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                ph1 ph1Var2 = (ph1) obj3;
                ph1Var2.getClass();
                String str = (String) serializable;
                xw0Var.o("sceneN1/1.0".concat(xk1.g(str, "lp") ? "/lp" : xk1.g(str, "ep") ? "/ep" : "/hp"), "branch");
                xw0Var.o((String) obj2, "daemonVersion");
                xw0Var.o(((PackageInfo) obj).versionName, "versionName");
                xw0Var.o(Integer.valueOf(Build.VERSION.SDK_INT), "osVersion");
                xw0Var.o(ph1.m(ph1Var2), "platform");
                xw0Var.o(mz.w(), "machine");
                xw0Var.o(ph1.n(ph1Var2), "scheme");
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((xw0) obj);
                return ur1Var;
            case 1:
                a((xw0) obj);
                return ur1Var;
            default:
                List list = (List) obj;
                xk1.A(list, "selected");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) this.f;
                xk1.z(arrayList2, "clusters");
                List list2 = (List) this.h;
                int i = 0;
                for (Object obj2 : arrayList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        xk1.A1();
                        throw null;
                    }
                    String[] strArr = (String[]) obj2;
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (xk1.g(((mj1) it.next()).c, ((mj1) list2.get(i)).c)) {
                                break;
                            }
                        }
                    }
                    xk1.z(strArr, "cluster");
                    for (String str : strArr) {
                        xk1.z(str, "it");
                        arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                    }
                    i = i2;
                }
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) this.g;
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                CpuFrequencyView t = activityFpsSession.t();
                ArrayList arrayList3 = (ArrayList) this.e;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                t.a();
                CpuFrequencyStat u = activityFpsSession.u();
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                u.a();
                return ur1Var;
        }
    }
}
