package a;

import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final class we extends lz {
    public ActivityProcess f;
    public /* synthetic */ Object g;
    public final /* synthetic */ ActivityProcess h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(ActivityProcess activityProcess, kz kzVar) {
        super(kzVar);
        this.h = activityProcess;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return ActivityProcess.p(null, this.h, this);
    }
}
