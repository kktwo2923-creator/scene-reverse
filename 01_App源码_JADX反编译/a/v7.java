package a;

import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class v7 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFastShare h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(ActivityFastShare activityFastShare, kz kzVar) {
        super(2, kzVar);
        this.h = activityFastShare;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new v7(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            String str = sg0.b;
            xk1.z(str, "FileWrite.Downloads");
            ex0[] ex0VarArr = ActivityFastShare.P;
            ActivityFastShare activityFastShare = this.h;
            activityFastShare.getClass();
            String value = ((SelectView) activityFastShare.g.a(ActivityFastShare.P[3])).getValue();
            if (value == null) {
                value = "direct";
            }
            boolean z = !xk1.g(value, "lan");
            fq fqVar = Scene.e;
            String string = nv1.E().getString("pull_key", "");
            xk1.x(string);
            this.g = 1;
            xw0 xw0Var = new xw0();
            xw0Var.o(str, "dest");
            xw0Var.o("", "addr");
            xw0Var.o(Boolean.valueOf(z), "direct");
            xw0Var.o(8, "workers");
            xw0Var.o(string, "passphrase");
            f30 f30Var = f30.f142a;
            String jw0Var = xw0Var.toString();
            xk1.z(jw0Var, "request.toString()");
            if (f30.L(f30Var, "pull-start", jw0Var, null, this, 12) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((v7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
