package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final /* synthetic */ class r7 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityFastShare d;

    public /* synthetic */ r7(ActivityFastShare activityFastShare, int i) {
        this.c = i;
        this.d = activityFastShare;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityFastShare activityFastShare = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityFastShare.P;
                activityFastShare.x().performClick();
                fq fqVar = Scene.e;
                Scene.g.postDelayed(new r7(activityFastShare, 1), 1000L);
                break;
            default:
                activityFastShare.O = false;
                break;
        }
    }
}
