package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityImg;

/* loaded from: classes.dex */
public final /* synthetic */ class db implements Runnable {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ ActivityImg d;
    public final /* synthetic */ String e;
    public final /* synthetic */ mj1 f;

    public /* synthetic */ db(ActivityImg activityImg, mj1 mj1Var, String str) {
        this.d = activityImg;
        this.f = mj1Var;
        this.e = str;
    }

    public /* synthetic */ db(ActivityImg activityImg, String str, mj1 mj1Var) {
        this.d = activityImg;
        this.e = str;
        this.f = mj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        mj1 mj1Var = this.f;
        String str = this.e;
        ActivityImg activityImg = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityImg.l;
                xk1.A(activityImg, "this$0");
                xk1.A(mj1Var, "$target");
                xk1.A(str, "$outPath");
                ta1 ta1Var = new ta1(activityImg, null);
                ta1Var.b("Running, Please wait……");
                q30.K0(q30.b(za0.b), null, new fb(mj1Var, ta1Var, activityImg, str, null), 3);
                break;
            default:
                ex0[] ex0VarArr2 = ActivityImg.l;
                xk1.A(activityImg, "this$0");
                xk1.A(str, "$path");
                xk1.A(mj1Var, "$target");
                ta1 ta1Var2 = new ta1(activityImg, null);
                ta1Var2.b("Flashing, Please wait……");
                q30.K0(q30.b(za0.b), null, new hb(mj1Var, ta1Var2, activityImg, str, null), 3);
                break;
        }
    }
}
