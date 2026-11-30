package a;

import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class y7 extends lz {
    public /* synthetic */ Object f;
    public final /* synthetic */ ActivityFastShare g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(ActivityFastShare activityFastShare, kz kzVar) {
        super(kzVar);
        this.g = activityFastShare;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return ActivityFastShare.r(this.g, this);
    }
}
