package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityMain;

/* loaded from: classes.dex */
public final class xb extends a61 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityMain e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(ActivityMain activityMain, int i) {
        super(true);
        this.d = i;
        if (i != 1) {
            this.e = activityMain;
        } else {
            this.e = activityMain;
            super(false);
        }
    }

    @Override // a.a61
    public final void a() {
        int i = this.d;
        ActivityMain activityMain = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                p5.excludeFromRecent$default(activityMain, false, 1, null);
                activityMain.finishAfterTransition();
                break;
            default:
                try {
                    oo0 supportFragmentManager = activityMain.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    supportFragmentManager.s(new no0(supportFragmentManager, -1, 0), false);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
