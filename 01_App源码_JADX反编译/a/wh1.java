package a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class wh1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ xh1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh1(xh1 xh1Var, int i) {
        super(1);
        this.d = i;
        this.e = xh1Var;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        xh1 xh1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$null");
                ze0 ze0Var = new ze0();
                Collection keySet = ((HashMap) ze0Var.c.e).keySet();
                xk1.z(keySet, "fas.whiteListFile.keys");
                xw0Var.v("fas_whitelist", keySet);
                Collection keySet2 = ((HashMap) ze0Var.b.e).keySet();
                xk1.z(keySet2, "fas.blackListFile.keys");
                xw0Var.v("fas_blacklist", keySet2);
                Context context = xh1Var.e;
                ArrayList arrayList = new ArrayList();
                PackageManager packageManager = context.getPackageManager();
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
                xw0Var.v("uninstalled", arrayList2);
                break;
            default:
                xk1.A(xw0Var, "$this$null");
                xw0Var.w("powercfg", xh1.m(xh1Var, "powercfg"));
                xw0Var.w("global", xh1.m(xh1Var, "global"));
                xw0Var.w("swap", xh1.m(xh1Var, "swap"));
                xw0Var.w("AUTO_SKIP_BLACKLIST", xh1.m(xh1Var, "AUTO_SKIP_BLACKLIST"));
                xw0Var.w("scene_black_list_spf", xh1.m(xh1Var, "scene_black_list_spf"));
                xw0Var.w("games", xh1.m(xh1Var, "games"));
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((xw0) obj);
                break;
            default:
                a((xw0) obj);
                break;
        }
        return ur1Var;
    }
}
