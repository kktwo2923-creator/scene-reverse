package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;

/* loaded from: classes.dex */
public final class c7 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityCpuControl h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(ActivityCpuControl activityCpuControl, kz kzVar) {
        super(2, kzVar);
        this.h = activityCpuControl;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new c7(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        int i2 = 1;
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
        int i3 = w80.f674a;
        ActivityCpuControl activityCpuControl = this.h;
        String string = activityCpuControl.getString(R.string.warn);
        xk1.z(string, "getString(R.string.warn)");
        String string2 = activityCpuControl.getString(R.string.perf_warn);
        xk1.z(string2, "getString(R.string.perf_warn)");
        nv1.L(activityCpuControl, R.layout.dialog_warning, string, string2, new nt(8), new n6(activityCpuControl, i2)).b(false);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((c7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
