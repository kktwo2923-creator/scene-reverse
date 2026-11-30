package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFreezeApps;

/* loaded from: classes.dex */
public final /* synthetic */ class ka implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityFreezeApps d;

    public /* synthetic */ ka(ActivityFreezeApps activityFreezeApps, int i) {
        this.c = i;
        this.d = activityFreezeApps;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        ActivityFreezeApps activityFreezeApps = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActivityFreezeApps.loadData$lambda$3(activityFreezeApps, view);
                break;
            case 1:
                ActivityFreezeApps.loadData$lambda$6(activityFreezeApps, view);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityFreezeApps.onViewCreated$lambda$0(activityFreezeApps, view);
                break;
            default:
                ActivityFreezeApps.onViewCreated$lambda$1(activityFreezeApps, view);
                break;
        }
    }
}
