package a;

import com.omarea.vtools.activities.ActivityCpuControl;

/* loaded from: classes.dex */
public final class e7 extends lz {
    public ActivityCpuControl f;
    public /* synthetic */ Object g;
    public final /* synthetic */ ActivityCpuControl h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(ActivityCpuControl activityCpuControl, kz kzVar) {
        super(kzVar);
        this.h = activityCpuControl;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return ActivityCpuControl.q(this.h, this);
    }
}
