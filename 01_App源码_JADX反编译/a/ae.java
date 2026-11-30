package a;

import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ae implements x80 {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityPowerBench d;

    public /* synthetic */ ae(ActivityPowerBench activityPowerBench, int i) {
        this.c = i;
        this.d = activityPowerBench;
    }

    @Override // a.x80
    public final void a(ArrayList arrayList, boolean[] zArr) {
        int i = this.c;
        ActivityPowerBench activityPowerBench = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                mj1 mj1Var = (mj1) ww.w2(arrayList);
                ex0[] ex0VarArr = ActivityPowerBench.U;
                y81 G = activityPowerBench.G();
                String str = mj1Var.c;
                xk1.x(str);
                ArrayList b = G.b(Long.parseLong(str));
                Object obj = mj1Var.e;
                xk1.y(obj, "null cannot be cast to non-null type com.omarea.store.PowerBenchStore.StatSession");
                ActivityPowerBench.p(activityPowerBench, (x81) obj, b);
                break;
            default:
                qv0 qv0Var = new qv0(0, zArr.length - 1, 1);
                ArrayList arrayList2 = new ArrayList();
                pv0 it = qv0Var.iterator();
                while (it.e) {
                    Object next = it.next();
                    if (zArr[((Number) next).intValue()]) {
                        arrayList2.add(next);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    activityPowerBench.S = zArr;
                    activityPowerBench.v().setProgress(arrayList.size());
                    activityPowerBench.I();
                    break;
                } else {
                    Toast.makeText(activityPowerBench.getContext(), activityPowerBench.getString(R.string.pb_need_one), 0).show();
                    break;
                }
        }
    }
}
