package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFiles;

/* loaded from: classes.dex */
public final class q8 extends tx0 implements as0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFiles e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q8(ActivityFiles activityFiles, int i) {
        super(2);
        this.d = i;
        this.e = activityFiles;
    }

    public final void a(ff1 ff1Var, wr0 wr0Var) {
        int i = this.d;
        ActivityFiles activityFiles = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(ff1Var, "file");
                xk1.A(wr0Var, "confirm");
                ex0[] ex0VarArr = ActivityFiles.C;
                activityFiles.E(ff1Var, false, wr0Var);
                break;
            default:
                xk1.A(ff1Var, "file");
                xk1.A(wr0Var, "confirm");
                ex0[] ex0VarArr2 = ActivityFiles.C;
                activityFiles.E(ff1Var, true, wr0Var);
                break;
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((ff1) obj, (wr0) obj2);
                break;
            case 1:
                a((ff1) obj, (wr0) obj2);
                break;
            default:
                int intValue = ((Number) obj).intValue();
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                ex0[] ex0VarArr = ActivityFiles.C;
                al v = this.e.v();
                if (v != null) {
                    v.x(intValue, booleanValue);
                    break;
                }
                break;
        }
        return ur1Var;
    }
}
