package a;

import com.omarea.vtools.activities.ActivityPerfBench;

/* loaded from: classes.dex */
public final class qd extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ long i;
    public final /* synthetic */ ActivityPerfBench j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(String str, long j, ActivityPerfBench activityPerfBench, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = j;
        this.j = activityPerfBench;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qd(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            f30.M("cpu-bench", this.h, null);
            this.g = 1;
            if (q30.I(this.i, this) == m00Var) {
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
        pd pdVar = new pd(this.j, null);
        this.g = 2;
        if (q30.L1(y01Var, pdVar, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((qd) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
