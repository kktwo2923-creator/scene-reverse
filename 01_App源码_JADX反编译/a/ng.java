package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class ng extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityStartSplash e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ng(ActivityStartSplash activityStartSplash, int i) {
        super(0);
        this.d = i;
        this.e = activityStartSplash;
    }

    @Override // a.lr0
    public final Object b() {
        int i = this.d;
        ActivityStartSplash activityStartSplash = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                y1 y1Var = new y1(0, activityStartSplash);
                fc0 fc0Var = ActivityStartSplash.q;
                return new c70(activityStartSplash, y1Var, (ta1) activityStartSplash.k.a());
            case 1:
                return new sg(0, activityStartSplash);
            default:
                return new ta1(activityStartSplash, null);
        }
    }
}
