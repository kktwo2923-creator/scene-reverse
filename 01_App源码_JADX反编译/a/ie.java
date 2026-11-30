package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final class ie extends om1 implements as0 {
    public final /* synthetic */ ActivityPowerBench g;
    public final /* synthetic */ StringBuilder h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(ActivityPowerBench activityPowerBench, StringBuilder sb, kz kzVar) {
        super(2, kzVar);
        this.g = activityPowerBench;
        this.h = sb;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ie(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        ActivityPowerBench activityPowerBench = this.g;
        String string = activityPowerBench.getString(R.string.pb_set_freq_fail);
        xk1.z(string, "getString(R.string.pb_set_freq_fail)");
        return nv1.G(activityPowerBench, string, activityPowerBench.getString(R.string.pb_set_freq_fail_full) + "\n" + ((Object) this.h), null);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ie) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
