package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.PowerStatSession;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k60 implements jk {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f304a;
    public final /* synthetic */ l60 b;
    public final /* synthetic */ mk c;

    public /* synthetic */ k60(l60 l60Var, mk mkVar, int i) {
        this.f304a = i;
        this.b = l60Var;
        this.c = mkVar;
    }

    public final void a(int i) {
        int i2 = this.f304a;
        mk mkVar = this.c;
        l60 l60Var = this.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fv fvVar = l60Var.s0;
                Object obj = mkVar.j.get(i);
                xk1.z(obj, "filterResult[position]");
                fvVar.o(((PowerStatSession) obj).session);
                Object obj2 = mkVar.j.get(i);
                xk1.z(obj2, "this.filterResult[position]");
                PowerStatSession powerStatSession = (PowerStatSession) obj2;
                mkVar.j.remove(i);
                ArrayList arrayList = mkVar.g;
                if (arrayList.contains(powerStatSession)) {
                    arrayList.remove(powerStatSession);
                }
                mkVar.f();
                break;
            default:
                wr0 wr0Var = l60Var.r0;
                Object obj3 = mkVar.j.get(i);
                xk1.z(obj3, "filterResult[position]");
                wr0Var.i((PowerStatSession) obj3);
                l60Var.T(false, false);
                break;
        }
    }
}
