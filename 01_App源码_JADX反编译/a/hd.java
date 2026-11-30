package a;

import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final class hd extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityOplusORMS h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(ActivityOplusORMS activityOplusORMS, kz kzVar) {
        super(2, kzVar);
        this.h = activityOplusORMS;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hd(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ur1 ur1Var = ur1.f627a;
        if (i != 0) {
            if (i == 1) {
                xk1.B1(obj);
            }
            if (i == 2) {
                xk1.B1(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        xk1.B1(obj);
        String str = v51.b;
        xk1.z(str, "file2");
        boolean p = mz.p(str);
        ActivityOplusORMS activityOplusORMS = this.h;
        if (p) {
            activityOplusORMS.f = str;
        } else {
            if (!mz.p("/odm/etc/orms/orms_core_config.xml")) {
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                gd gdVar = new gd(activityOplusORMS, null);
                this.g = 1;
                return q30.L1(y01Var, gdVar, this) == m00Var ? m00Var : ur1Var;
            }
            activityOplusORMS.f = "/odm/etc/orms/orms_core_config.xml";
        }
        this.g = 2;
        return ActivityOplusORMS.p(activityOplusORMS, this) == m00Var ? m00Var : ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((hd) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
