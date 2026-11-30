package a;

import android.content.Context;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class tq0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tq0(Object obj, Object obj2, Object obj3, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                zq0 zq0Var = (zq0) obj3;
                String str = (String) obj;
                xk1.A(zq0Var, "this$0");
                xk1.A(str, "$uid");
                new ql(zq0Var.L(), new wq0((View) obj2, zq0Var, str)).P();
                break;
            default:
                ArrayList arrayList = (ArrayList) obj3;
                ed1 ed1Var = (ed1) obj2;
                wi0 wi0Var = (wi0) obj;
                uh0 uh0Var = wi0.v;
                xk1.A(arrayList, "$threadsRealtimeState");
                xk1.A(ed1Var, "$text");
                xk1.A(wi0Var, "this$0");
                boolean isEmpty = arrayList.isEmpty();
                kl klVar = wi0Var.p;
                if (isEmpty) {
                    Object obj4 = ed1Var.c;
                    int i2 = wi0.w;
                    Context context = wi0Var.f678a;
                    ed1Var.c = obj4 + ((i2 > 0 || jt0.j.length() > 0) ? context.getString(R.string.monitor_threads_process_exited) : context.getString(R.string.monitor_threads_no_process));
                    klVar.g = new ArrayList();
                    klVar.f();
                } else {
                    klVar.g = arrayList;
                    klVar.f();
                }
                Object obj5 = ed1Var.c;
                wi0Var.n = (String) obj5;
                wi0Var.d.setText((CharSequence) obj5);
                break;
        }
    }
}
