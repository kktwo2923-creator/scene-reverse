package a;

import com.omarea.vtools.activities.ActivityChargeControl;

/* loaded from: classes.dex */
public final class u5 implements w90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f606a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ ActivityChargeControl e;

    public u5(ActivityChargeControl activityChargeControl, int i) {
        this.f606a = i;
        if (i != 1) {
            this.e = activityChargeControl;
            this.b = 1000;
            this.c = 20000;
            activityChargeControl.G.getClass();
            this.d = rs.d();
            return;
        }
        this.e = activityChargeControl;
        this.b = -1;
        this.c = 100;
        activityChargeControl.G.getClass();
        this.d = rs.c();
    }
}
