package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFiles;

/* loaded from: classes.dex */
public final /* synthetic */ class e8 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityFiles d;

    public /* synthetic */ e8(ActivityFiles activityFiles, int i) {
        this.c = i;
        this.d = activityFiles;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityFiles activityFiles = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityFiles.C;
                xk1.A(activityFiles, "this$0");
                activityFiles.r();
                break;
            case 1:
                ex0[] ex0VarArr2 = ActivityFiles.C;
                xk1.A(activityFiles, "this$0");
                activityFiles.E(null, false, null);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(activityFiles, "this$0");
                ActivityFiles.p(activityFiles, activityFiles.x);
                break;
            default:
                ActivityFiles.q(activityFiles);
                break;
        }
    }
}
