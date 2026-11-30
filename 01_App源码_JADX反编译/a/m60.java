package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ChargeStatSession;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m60 implements cj {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f368a;
    public final /* synthetic */ l60 b;
    public final /* synthetic */ fj c;

    public /* synthetic */ m60(l60 l60Var, fj fjVar, int i) {
        this.f368a = i;
        this.b = l60Var;
        this.c = fjVar;
    }

    public final void a(int i) {
        int i2 = this.f368a;
        fj fjVar = this.c;
        l60 l60Var = this.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fv fvVar = l60Var.s0;
                Object obj = fjVar.j.get(i);
                xk1.z(obj, "filterResult[position]");
                fvVar.o(((ChargeStatSession) obj).session);
                Object obj2 = fjVar.j.get(i);
                xk1.z(obj2, "this.filterResult[position]");
                ChargeStatSession chargeStatSession = (ChargeStatSession) obj2;
                fjVar.j.remove(i);
                ArrayList arrayList = fjVar.g;
                if (arrayList.contains(chargeStatSession)) {
                    arrayList.remove(chargeStatSession);
                }
                fjVar.f();
                break;
            default:
                wr0 wr0Var = l60Var.r0;
                Object obj3 = fjVar.j.get(i);
                xk1.z(obj3, "filterResult[position]");
                wr0Var.i((ChargeStatSession) obj3);
                l60Var.T(false, false);
                break;
        }
    }
}
