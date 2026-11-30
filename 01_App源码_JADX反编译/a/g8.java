package a;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFiles;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final /* synthetic */ class g8 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g8(Object obj, int i, int i2, int i3) {
        this.c = i3;
        this.f = obj;
        this.d = i;
        this.e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        int i2 = this.e;
        int i3 = this.d;
        Object obj = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj;
                ex0[] ex0VarArr = ActivityFiles.C;
                xk1.A(linearLayoutManager, "$layoutManager");
                linearLayoutManager.m1(i3, i2);
                break;
            default:
                ActivityFpsSession activityFpsSession = (ActivityFpsSession) obj;
                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                xk1.A(activityFpsSession, "this$0");
                activityFpsSession.A().setPadding(activityFpsSession.A().getPaddingLeft(), i3, activityFpsSession.A().getPaddingRight(), i2);
                break;
        }
    }
}
