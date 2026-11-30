package a;

import com.omarea.model.ProcessInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class v91 {

    /* renamed from: a, reason: collision with root package name */
    public final List f639a;
    public final List b;

    public v91(ArrayList arrayList, ArrayList arrayList2) {
        this.f639a = arrayList;
        this.b = arrayList2;
    }

    public final boolean a(int i, int i2) {
        q91 q91Var = (q91) this.f639a.get(i);
        q91 q91Var2 = (q91) this.b.get(i2);
        if (q91Var.f482a) {
            return q91Var.i == q91Var2.i && q91Var.f == q91Var2.f && q91Var.g == q91Var2.g && q91Var.h == q91Var2.h && xk1.g(q91Var.c, q91Var2.c) && xk1.g(q91Var.d, q91Var2.d);
        }
        ProcessInfo processInfo = q91Var.e;
        xk1.x(processInfo);
        ProcessInfo processInfo2 = q91Var2.e;
        xk1.x(processInfo2);
        return xk1.g(processInfo.name, processInfo2.name) && xk1.g(processInfo.friendlyName, processInfo2.friendlyName) && processInfo.getCpu() == processInfo2.getCpu() && processInfo.res == processInfo2.res;
    }

    public final boolean b(int i, int i2) {
        q91 q91Var = (q91) this.f639a.get(i);
        q91 q91Var2 = (q91) this.b.get(i2);
        boolean z = q91Var.f482a;
        if (!z && !q91Var2.f482a) {
            ProcessInfo processInfo = q91Var.e;
            xk1.x(processInfo);
            int i3 = processInfo.pid;
            ProcessInfo processInfo2 = q91Var2.e;
            xk1.x(processInfo2);
            if (i3 != processInfo2.pid) {
                return false;
            }
        } else if (!z || !q91Var2.f482a || !xk1.g(q91Var.b, q91Var2.b)) {
            return false;
        }
        return true;
    }

    public final Integer c(int i, int i2) {
        q91 q91Var = (q91) this.f639a.get(i);
        q91 q91Var2 = (q91) this.b.get(i2);
        if (q91Var.f482a) {
            return (q91Var.i == q91Var2.i && (xk1.g(q91Var.c, q91Var2.c) && xk1.g(q91Var.d, q91Var2.d))) ? 1 : null;
        }
        ProcessInfo processInfo = q91Var.e;
        xk1.x(processInfo);
        ProcessInfo processInfo2 = q91Var2.e;
        xk1.x(processInfo2);
        return (xk1.g(processInfo.name, processInfo2.name) && xk1.g(processInfo.friendlyName, processInfo2.friendlyName)) ? 1 : null;
    }
}
