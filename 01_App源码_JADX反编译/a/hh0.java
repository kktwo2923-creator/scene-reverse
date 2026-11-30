package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.fps.FrameTimeView2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class hh0 implements tu0 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hh0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (ne0Var != ((ih0) this.d).f245a) {
                    break;
                }
                break;
            default:
                if (ne0Var != ne0.l && ne0Var != ne0.k && ne0Var != ne0.j && ne0Var != ne0.s && ne0Var != ne0.c && ne0Var != ne0.d) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return false;
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                FrameTimeView2 frameTimeView2 = ((ih0) obj).c;
                Object obj2 = hashMap != null ? hashMap.get("fps") : null;
                xk1.y(obj2, "null cannot be cast to non-null type kotlin.Double");
                double doubleValue = ((Double) obj2).doubleValue();
                Object obj3 = hashMap.get("data");
                xk1.y(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Int>");
                Integer[] numArr = (Integer[]) obj3;
                frameTimeView2.getClass();
                frameTimeView2.d = Double.valueOf(doubleValue);
                ArrayList arrayList = new ArrayList(numArr.length);
                for (Integer num : numArr) {
                    arrayList.add(Double.valueOf(num.intValue()));
                }
                frameTimeView2.c = new ArrayList(arrayList);
                frameTimeView2.f = null;
                q30.K0(q30.b(za0.f763a), null, new gr0(frameTimeView2, null), 3);
                break;
            default:
                gi0 gi0Var = (gi0) obj;
                if (gi0Var.c > 0) {
                    if (ne0Var == ne0.k || ne0Var == ne0.j || ne0Var == ne0.c || ne0Var == ne0.d || ne0Var == ne0.s || (jt0.j.length() > 0 && !xk1.g(jt0.j, gi0Var.g))) {
                        fq fqVar = Scene.e;
                        nv1.M(new zb(gi0Var, 22, ne0Var));
                        break;
                    }
                }
                break;
        }
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
    }
}
