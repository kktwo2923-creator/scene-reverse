package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFiles;

/* loaded from: classes.dex */
public final class r8 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFiles e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r8(ActivityFiles activityFiles, int i) {
        super(0);
        this.d = i;
        this.e = activityFiles;
    }

    public final void a() {
        String str;
        int i = this.d;
        ActivityFiles activityFiles = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                activityFiles.E(null, false, null);
                break;
            case 3:
                String str2 = sg0.f545a;
                ex0[] ex0VarArr = ActivityFiles.C;
                activityFiles.C(str2);
                break;
            default:
                ex0[] ex0VarArr2 = ActivityFiles.C;
                al v = activityFiles.v();
                if (v == null || (str = v.r()) == null) {
                    str = sg0.f545a;
                }
                activityFiles.C(str);
                break;
        }
    }

    @Override // a.lr0
    public final Object b() {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        char c = 1;
        int i2 = 0;
        ActivityFiles activityFiles = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a();
                break;
            case 1:
                a80 a80Var = new a80(activityFiles, new bv(2, activityFiles), new k20(5, activityFiles));
                a80Var.d = new q8(activityFiles, i2);
                a80Var.e = new q8(activityFiles, c == true ? 1 : 0);
                a80Var.f = new r8(activityFiles, i2);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr = ActivityFiles.C;
                al v = activityFiles.v();
                break;
            case 3:
                a();
                break;
            default:
                a();
                break;
        }
        return ur1Var;
    }
}
