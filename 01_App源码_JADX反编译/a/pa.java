package a;

import android.content.Context;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.SceneConfigInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class pa extends Thread {
    public final /* synthetic */ int c;
    public final Serializable d;
    public final Object e;
    public final Object f;

    public pa(tu0 tu0Var, ne0 ne0Var, HashMap hashMap) {
        this.c = 3;
        this.e = tu0Var;
        this.d = ne0Var;
        this.f = hashMap;
    }

    public pa(Context context, ja jaVar, ArrayList arrayList) {
        this.c = 1;
        xk1.A(arrayList, "apps");
        xk1.A(context, "context");
        this.d = arrayList;
        this.e = context;
        this.f = jaVar;
    }

    public pa(Context context, ArrayList arrayList, ja jaVar, int i) {
        this.c = i;
        if (i != 2) {
            xk1.A(context, "context");
            xk1.A(arrayList, "freezeApps");
            this.e = context;
            this.d = arrayList;
            this.f = jaVar;
            return;
        }
        xk1.A(context, "context");
        xk1.A(arrayList, "freezeApps");
        this.e = context;
        this.d = arrayList;
        this.f = jaVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Iterator it = ((ArrayList) this.d).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    String str2 = "pm unhide " + str + "\npm enable " + str;
                    xk1.A(str2, "shell");
                    f30 f30Var = f30.f142a;
                    f30.m(str2);
                    Thread.sleep(3000L);
                    xk1.T((Context) this.e, str);
                }
                ((Runnable) this.f).run();
                break;
            case 1:
                Iterator it2 = ((ArrayList) this.d).iterator();
                while (it2.hasNext()) {
                    AppInfo appInfo = (AppInfo) it2.next();
                    if (appInfo.enabled.booleanValue()) {
                        Boolean bool = appInfo.suspended;
                        xk1.z(bool, "appInfo.suspended");
                        if (!bool.booleanValue()) {
                            Thread.sleep(3000L);
                            xk1.T((Context) this.e, appInfo.getPackageName());
                        }
                    }
                    ga1 ga1Var = kh1.m;
                    ga1.v(appInfo.getPackageName());
                    Thread.sleep(3000L);
                    xk1.T((Context) this.e, appInfo.getPackageName());
                }
                ((Runnable) this.f).run();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                fv fvVar = new fv((Context) this.e, 2);
                Iterator it3 = ((ArrayList) this.d).iterator();
                while (it3.hasNext()) {
                    String str3 = (String) it3.next();
                    ga1 ga1Var2 = kh1.m;
                    xk1.z(str3, "it");
                    ga1.v(str3);
                    SceneConfigInfo d = fvVar.d(str3);
                    d.freeze = false;
                    fvVar.p(d);
                    xk1.i1((Context) this.e, str3);
                    kh1 kh1Var = kh1.p;
                    if (kh1Var != null) {
                        kh1Var.i(str3);
                    }
                }
                fvVar.close();
                ((Runnable) this.f).run();
                break;
            default:
                tu0 tu0Var = (tu0) this.e;
                ne0 ne0Var = (ne0) this.d;
                xk1.x(ne0Var);
                tu0Var.onReceive(ne0Var, (HashMap) this.f);
                break;
        }
    }
}
