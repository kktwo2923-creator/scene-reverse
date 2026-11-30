package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class k7 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFastShare e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k7(ActivityFastShare activityFastShare, int i) {
        super(1);
        this.d = i;
        this.e = activityFastShare;
    }

    public final void a(String str) {
        int i = this.d;
        ActivityFastShare activityFastShare = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "it");
                ActivityFastShare.q(activityFastShare, new k20(2, activityFastShare), false);
                break;
            case 1:
                xk1.A(str, "it");
                ActivityFastShare.q(activityFastShare, new k20(3, activityFastShare), true);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(str, "it");
                ex0[] ex0VarArr = ActivityFastShare.P;
                activityFastShare.E();
                activityFastShare.B(true);
                activityFastShare.L = q30.K0(q30.b(za0.b), null, new v7(activityFastShare, null), 3);
                break;
            default:
                xk1.A(str, "it");
                wh whVar = new wh();
                String str2 = activityFastShare.D;
                xk1.x(str2);
                whVar.setPackageName(str2);
                ActivityFastShare.p(activityFastShare, xk1.D0(whVar));
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((String) obj);
                break;
            case 1:
                a((String) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a((String) obj);
                break;
            default:
                a((String) obj);
                break;
        }
        return ur1Var;
    }
}
