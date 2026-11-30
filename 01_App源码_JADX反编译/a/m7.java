package a;

import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class m7 extends om1 implements as0 {
    public Throwable g;
    public int h;
    public final /* synthetic */ ActivityFastShare i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(ActivityFastShare activityFastShare, kz kzVar) {
        super(2, kzVar);
        this.i = activityFastShare;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new m7(this.i, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064 A[RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        Throwable th;
        y01 y01Var;
        l7 l7Var;
        m00 m00Var = m00.c;
        int i = this.h;
        mz mzVar = mz.e;
        ActivityFastShare activityFastShare = this.i;
        try {
        } catch (Throwable th2) {
            this.g = th2;
            this.h = 4;
            Object D = mzVar.D(this);
            if (D == m00Var) {
                return m00Var;
            }
            th = th2;
            obj = D;
        }
        if (i == 0) {
            xk1.B1(obj);
            this.h = 1;
            if (ActivityFastShare.r(activityFastShare, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    xk1.B1(obj);
                    j40 j40Var = za0.f763a;
                    y01Var = a11.f10a;
                    l7Var = new l7(activityFastShare, (vf0) obj, null);
                    this.h = 3;
                    if (q30.L1(y01Var, l7Var, this) == m00Var) {
                        return m00Var;
                    }
                    return ur1.f627a;
                }
                if (i == 3) {
                    xk1.B1(obj);
                    return ur1.f627a;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th3 = this.g;
                    xk1.B1(obj);
                    throw th3;
                }
                th = this.g;
                xk1.B1(obj);
                j40 j40Var2 = za0.f763a;
                y01 y01Var2 = a11.f10a;
                l7 l7Var2 = new l7(activityFastShare, (vf0) obj, null);
                this.g = th;
                this.h = 5;
                if (q30.L1(y01Var2, l7Var2, this) == m00Var) {
                    return m00Var;
                }
                throw th;
            }
            xk1.B1(obj);
        }
        this.h = 2;
        obj = mzVar.D(this);
        if (obj == m00Var) {
            return m00Var;
        }
        j40 j40Var3 = za0.f763a;
        y01Var = a11.f10a;
        l7Var = new l7(activityFastShare, (vf0) obj, null);
        this.h = 3;
        if (q30.L1(y01Var, l7Var, this) == m00Var) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((m7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
