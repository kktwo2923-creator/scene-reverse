package a;

import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class p7 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFastShare h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(ActivityFastShare activityFastShare, kz kzVar) {
        super(2, kzVar);
        this.h = activityFastShare;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new p7(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            mz mzVar = mz.e;
            this.g = 1;
            obj = mzVar.D(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        o7 o7Var = new o7(this.h, (vf0) obj, null);
        this.g = 2;
        if (q30.L1(y01Var, o7Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((p7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
