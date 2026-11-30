package a;

import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final class id extends lz {
    public /* synthetic */ Object f;
    public final /* synthetic */ ActivityOplusORMS g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(ActivityOplusORMS activityOplusORMS, kz kzVar) {
        super(kzVar);
        this.g = activityOplusORMS;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return ActivityOplusORMS.p(this.g, this);
    }
}
