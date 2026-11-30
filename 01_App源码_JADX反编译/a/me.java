package a;

import com.omarea.common.ui.SeekBar;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final class me extends tx0 implements wr0 {
    public final /* synthetic */ ActivityPowerBench d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean[] h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(ActivityPowerBench activityPowerBench, int i, long j, String str, boolean[] zArr, int i2, int i3) {
        super(1);
        this.d = activityPowerBench;
        this.e = i;
        this.f = j;
        this.g = str;
        this.h = zArr;
        this.i = i2;
        this.j = i3;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        ex0[] ex0VarArr = ActivityPowerBench.U;
        ActivityPowerBench activityPowerBench = this.d;
        xw0Var.o(Integer.valueOf(activityPowerBench.v().getProgress()), "coreCount");
        xw0Var.o(Integer.valueOf(this.e), "targetLoad");
        xw0Var.o(Long.valueOf(this.f), "durationMS");
        xw0Var.o(Integer.valueOf(((SeekBar) activityPowerBench.k.a(ActivityPowerBench.U[8])).getProgress()), "period");
        xw0Var.o(this.g, "mode");
        boolean[] zArr = this.h;
        xk1.A(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        xw0Var.x("cpus", boolArr);
        xw0Var.o(Integer.valueOf(this.i), "ddrMinFreq");
        xw0Var.o(Integer.valueOf(this.j), "ramAccess");
        xw0Var.o(Boolean.FALSE, "perfStat");
        return ur1.f627a;
    }
}
