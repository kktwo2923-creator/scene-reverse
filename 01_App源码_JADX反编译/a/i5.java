package a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.omarea.vtools.activities.ActivityApplications;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class i5 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityApplications h;
    public final /* synthetic */ v80 i;
    public final /* synthetic */ ActivityApplications j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(v80 v80Var, ActivityApplications activityApplications, ActivityApplications activityApplications2, kz kzVar) {
        super(2, kzVar);
        this.h = activityApplications;
        this.i = v80Var;
        this.j = activityApplications2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new i5(this.i, this.h, this.j, kzVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v9, types: [a.ud0] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        ?? r6;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityApplications activityApplications = this.h;
            xh1 xh1Var = new xh1(activityApplications);
            String f = ga1.f();
            if (f.length() > 0) {
                String concat = ga1.j().concat("/sync-download");
                lh1 lh1Var = new lh1(f, 3);
                xw0 xw0Var = new xw0();
                lh1Var.i(xw0Var);
                jw0 h = nu0.h(xh1Var, concat, xw0Var);
                if (h != null) {
                    Iterator j = h.j();
                    xk1.z(j, "response.keys()");
                    while (j.hasNext()) {
                        String str = (String) j.next();
                        Object a2 = h.a(str);
                        if ((a2 instanceof jw0) && xk1.g(str, "array")) {
                            jw0 jw0Var = (jw0) a2;
                            Iterator j2 = jw0Var.j();
                            xk1.z(j2, "subItem.keys()");
                            while (j2.hasNext()) {
                                String str2 = (String) j2.next();
                                if (xk1.g(str2, "uninstalled")) {
                                    Object[] n = xh1.n(jw0Var.e(str2));
                                    r6 = new ArrayList(n.length);
                                    for (Object obj2 : n) {
                                        r6.add(String.valueOf(obj2));
                                    }
                                    if (r6 == 0) {
                                        r6 = ud0.c;
                                    }
                                    if (!r6.isEmpty()) {
                                        y01 y01Var = a11.f10a;
                                        h5 h5Var = new h5(this.i, activityApplications, this.j, null);
                                        this.g = 2;
                                        if (q30.L1(y01Var, h5Var, this) == m00Var) {
                                            return m00Var;
                                        }
                                    } else {
                                        pp ppVar = new pp(activityApplications, 0, 6, 0);
                                        ArrayList arrayList = new ArrayList();
                                        PackageManager packageManager = activityApplications.getPackageManager();
                                        for (PackageInfo packageInfo : packageManager.getInstalledPackages(8192)) {
                                            try {
                                                try {
                                                    packageManager.getApplicationInfo(packageInfo.packageName, 0);
                                                } catch (Exception unused) {
                                                    arrayList.add(packageManager.getApplicationInfo(packageInfo.packageName, 8192));
                                                }
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            arrayList2.add(((ApplicationInfo) it.next()).packageName);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj3 : r6) {
                                            if (!arrayList2.contains((String) obj3)) {
                                                arrayList3.add(obj3);
                                            }
                                        }
                                        y01 y01Var2 = a11.f10a;
                                        g5 g5Var = new g5(arrayList3, this.i, this.h, this.j, ppVar, null);
                                        this.g = 1;
                                        if (q30.L1(y01Var2, g5Var, this) == m00Var) {
                                            return m00Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            r6 = 0;
            if (r6 == 0) {
            }
            if (!r6.isEmpty()) {
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((i5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
