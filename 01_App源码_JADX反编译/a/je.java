package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final class je extends om1 implements as0 {
    public final /* synthetic */ ActivityPowerBench g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(ActivityPowerBench activityPowerBench, kz kzVar) {
        super(2, kzVar);
        this.g = activityPowerBench;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new je(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        ActivityPowerBench activityPowerBench = this.g;
        String string = activityPowerBench.getString(R.string.pb_temp_high);
        xk1.z(string, "getString(R.string.pb_temp_high)");
        String string2 = activityPowerBench.getString(R.string.pb_temp_high_full);
        xk1.z(string2, "getString(R.string.pb_temp_high_full)");
        return nv1.G(activityPowerBench, string, string2, null);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((je) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
