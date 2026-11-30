package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final class le extends om1 implements as0 {
    public final /* synthetic */ ActivityPowerBench g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le(ActivityPowerBench activityPowerBench, kz kzVar) {
        super(2, kzVar);
        this.g = activityPowerBench;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new le(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        ActivityPowerBench activityPowerBench = this.g;
        String string = activityPowerBench.getString(R.string.pb_done);
        xk1.z(string, "getString(R.string.pb_done)");
        return nv1.H(activityPowerBench, string, null);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((le) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
