package a;

import android.app.Application;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityPerfBench;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final class od extends or {
    public final /* synthetic */ int e = 2;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(do0 do0Var, Application application) {
        super(application, "CoreCount");
        this.f = do0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(ActivityPerfBench activityPerfBench, Application application) {
        super(application, "CoreCount");
        this.f = activityPerfBench;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(ActivityPowerBench activityPowerBench, Application application) {
        super(application, "CoreCount");
        this.f = activityPowerBench;
    }

    @Override // a.or
    public final String o() {
        Object obj = this.f;
        switch (this.e) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((ActivityPerfBench) obj).v.getClass();
                int f = rt.f();
                StringBuilder sb = new StringBuilder();
                sb.append(f);
                return sb.toString();
            case 1:
                ((ActivityPowerBench) obj).F.getClass();
                int f2 = rt.f();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f2);
                return sb2.toString();
            default:
                ((do0) obj).I0.getClass();
                int f3 = rt.f();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(f3);
                return sb3.toString();
        }
    }
}
