package a;

import com.omarea.vtools.activities.ActivityChargeStat;

/* loaded from: classes.dex */
public final class c6 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityChargeStat h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(ActivityChargeStat activityChargeStat, kz kzVar) {
        super(2, kzVar);
        this.h = activityChargeStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new c6(this.h, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (a.rs.a() != false) goto L16;
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "root")) {
                ActivityChargeStat activityChargeStat = this.h;
                if (!activityChargeStat.z.g() && !activityChargeStat.z.f()) {
                    activityChargeStat.z.getClass();
                }
                y01 y01Var = a11.f10a;
                b6 b6Var = new b6(activityChargeStat, null);
                this.g = 1;
                if (q30.L1(y01Var, b6Var, this) == m00Var) {
                    return m00Var;
                }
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
        return ((c6) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
