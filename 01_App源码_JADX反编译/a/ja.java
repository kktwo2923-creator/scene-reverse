package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFreezeApps;

/* loaded from: classes.dex */
public final /* synthetic */ class ja implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityFreezeApps d;

    public /* synthetic */ ja(ActivityFreezeApps activityFreezeApps, int i) {
        this.c = i;
        this.d = activityFreezeApps;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ta1 ta1Var;
        ta1 ta1Var2;
        int i = this.c;
        ActivityFreezeApps activityFreezeApps = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ActivityFreezeApps.addFreezeApps$lambda$20(activityFreezeApps);
                return;
            case 1:
                ActivityFreezeApps.createShortcutAll$lambda$33(activityFreezeApps);
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityFreezeApps.shortcutsLostDialog$lambda$9$lambda$8(activityFreezeApps);
                return;
            case 3:
                ActivityFreezeApps.createShortcutAll$lambda$33$lambda$32$lambda$31(activityFreezeApps);
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ActivityFreezeApps.createShortcutAll$lambda$33$lambda$32(activityFreezeApps);
                return;
            case 5:
                ActivityFreezeApps.shortcutsLostDialog$lambda$9$lambda$8$lambda$7(activityFreezeApps);
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ActivityFreezeApps.freezeOptionsDialog$lambda$25$lambda$24$lambda$23(activityFreezeApps);
                return;
            case 7:
                ActivityFreezeApps.freezeOptionsDialog$lambda$25$lambda$24(activityFreezeApps);
                return;
            case 8:
                ActivityFreezeApps.addFreezeApps$lambda$20$lambda$19(activityFreezeApps);
                return;
            case 9:
                ta1Var = activityFreezeApps.processBarDialog;
                if (ta1Var == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                ta1Var.a();
                activityFreezeApps.loadData();
                return;
            default:
                ta1Var2 = activityFreezeApps.processBarDialog;
                if (ta1Var2 == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                ta1Var2.a();
                activityFreezeApps.loadData();
                return;
        }
    }
}
