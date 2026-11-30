package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;

/* loaded from: classes.dex */
public final /* synthetic */ class ac implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityMiuiCloudProfile d;

    public /* synthetic */ ac(ActivityMiuiCloudProfile activityMiuiCloudProfile, int i) {
        this.c = i;
        this.d = activityMiuiCloudProfile;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityMiuiCloudProfile activityMiuiCloudProfile = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityMiuiCloudProfile.v;
                xk1.A(activityMiuiCloudProfile, "this$0");
                f30 f30Var = f30.f142a;
                f30.m("pm clear com.xiaomi.joyose && am start-service com.xiaomi.joyose/com.xiaomi.joyose.smartop.SmartOpService");
                mz.j(xk1.o0("/odm/etc/default_cloud.json"));
                activityMiuiCloudProfile.p();
                fq fqVar = Scene.e;
                nv1.Y("OK", 0);
                break;
            default:
                xk1.A(activityMiuiCloudProfile, "this$0");
                ex0[] ex0VarArr2 = ActivityMiuiCloudProfile.v;
                activityMiuiCloudProfile.p();
                break;
        }
    }
}
