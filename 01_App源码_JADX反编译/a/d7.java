package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;

/* loaded from: classes.dex */
public final class d7 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityCpuControl h;
    public final /* synthetic */ String[] i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(ActivityCpuControl activityCpuControl, String[] strArr, kz kzVar) {
        super(2, kzVar);
        this.h = activityCpuControl;
        this.i = strArr;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new d7(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (q30.I(50L, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        int i2 = w80.f674a;
        ActivityCpuControl activityCpuControl = this.h;
        String string = activityCpuControl.getString(R.string.warn);
        xk1.z(string, "getString(R.string.warn)");
        String string2 = activityCpuControl.getString(R.string.perf_warn2);
        xk1.z(string2, "getString(R.string.perf_warn2)");
        nv1.a0(activityCpuControl, string, string2, new vp(activityCpuControl, 21, this.i), null, 16).b(false);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((d7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
