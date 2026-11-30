package a;

import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes.dex */
public final class go0 implements nf {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f193a;
    public final /* synthetic */ oo0 b;

    public /* synthetic */ go0(oo0 oo0Var, int i) {
        this.f193a = i;
        this.b = oo0Var;
    }

    public final void a(mf mfVar) {
        int i = this.f193a;
        oo0 oo0Var = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                lo0 lo0Var = (lo0) oo0Var.z.pollFirst();
                if (lo0Var != null) {
                    String str = lo0Var.c;
                    tm0 c = oo0Var.c.c(str);
                    if (c != null) {
                        c.q(lo0Var.d, mfVar.c, mfVar.d);
                        break;
                    } else {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                        break;
                    }
                } else {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                }
            default:
                lo0 lo0Var2 = (lo0) oo0Var.z.pollFirst();
                if (lo0Var2 != null) {
                    String str2 = lo0Var2.c;
                    tm0 c2 = oo0Var.c.c(str2);
                    if (c2 != null) {
                        c2.q(lo0Var2.d, mfVar.c, mfVar.d);
                        break;
                    } else {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    }
                } else {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                }
        }
    }

    public final void b(Object obj) {
        switch (this.f193a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((mf) obj);
                break;
            case 1:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                }
                oo0 oo0Var = this.b;
                lo0 lo0Var = (lo0) oo0Var.z.pollFirst();
                if (lo0Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = lo0Var.c;
                    if (oo0Var.c.c(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    }
                }
                break;
            default:
                a((mf) obj);
                break;
        }
    }

    public final void c(tm0 tm0Var, iu iuVar) {
        boolean z;
        synchronized (iuVar) {
            z = iuVar.f259a;
        }
        if (z) {
            return;
        }
        oo0 oo0Var = this.b;
        Map map = oo0Var.l;
        HashSet hashSet = (HashSet) map.get(tm0Var);
        if (hashSet != null && hashSet.remove(iuVar) && hashSet.isEmpty()) {
            map.remove(tm0Var);
            if (tm0Var.c < 5) {
                tm0Var.G();
                oo0Var.n.o(false);
                tm0Var.G = null;
                tm0Var.H = null;
                tm0Var.R = null;
                tm0Var.S.e(null);
                tm0Var.q = false;
                oo0Var.F(oo0Var.p, tm0Var);
            }
        }
    }

    public final void d(tm0 tm0Var, iu iuVar) {
        Map map = this.b.l;
        if (map.get(tm0Var) == null) {
            map.put(tm0Var, new HashSet());
        }
        ((HashSet) map.get(tm0Var)).add(iuVar);
    }
}
