package a;

import com.omarea.common.ui.SeekBar;
import com.omarea.common.ui.Tags;
import com.omarea.vtools.activities.ActivityPerfBench;

/* loaded from: classes.dex */
public final class rd extends tx0 implements wr0 {
    public final /* synthetic */ ActivityPerfBench d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ed1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(ActivityPerfBench activityPerfBench, long j, ed1 ed1Var) {
        super(1);
        this.d = activityPerfBench;
        this.e = j;
        this.f = ed1Var;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        ex0[] ex0VarArr = ActivityPerfBench.z;
        ActivityPerfBench activityPerfBench = this.d;
        activityPerfBench.getClass();
        ex0[] ex0VarArr2 = ActivityPerfBench.z;
        xw0Var.o(Integer.valueOf(((SeekBar) activityPerfBench.e.a(ex0VarArr2[3])).getProgress()), "coreCount");
        xw0Var.o(Integer.valueOf(((SeekBar) activityPerfBench.h.a(ex0VarArr2[6])).getProgress()), "targetLoad");
        xw0Var.o(Long.valueOf(this.e), "durationMS");
        xw0Var.o(Integer.valueOf(((SeekBar) activityPerfBench.g.a(ex0VarArr2[5])).getProgress()), "period");
        xw0Var.o(((Tags) activityPerfBench.d.a(ex0VarArr2[2])).getCheckedIndex() == 1 ? "float" : "int", "mode");
        boolean[] zArr = (boolean[]) this.f.c;
        xk1.A(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        xw0Var.x("cpus", boolArr);
        xw0Var.o(Boolean.FALSE, "smartCore");
        return ur1.f627a;
    }
}
