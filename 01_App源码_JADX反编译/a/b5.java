package a;

import com.omarea.vtools.activities.ActivityApplications;

/* loaded from: classes.dex */
public final class b5 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityApplications h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(ActivityApplications activityApplications, kz kzVar) {
        super(2, kzVar);
        this.h = activityApplications;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b5(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (q30.I(2000L, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        ex0[] ex0VarArr = ActivityApplications.o;
        this.h.s();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((b5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
