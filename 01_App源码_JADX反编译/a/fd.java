package a;

import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final class fd extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityOplusORMS h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(ActivityOplusORMS activityOplusORMS, kz kzVar) {
        super(2, kzVar);
        this.h = activityOplusORMS;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fd(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityOplusORMS activityOplusORMS = this.h;
        try {
        } catch (Exception unused) {
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            ed edVar = new ed(activityOplusORMS, null);
            this.g = 3;
            if (q30.L1(y01Var, edVar, this) == m00Var) {
                return m00Var;
            }
        }
        if (i == 0) {
            xk1.B1(obj);
            String a2 = new v51().a();
            ex0[] ex0VarArr = ActivityOplusORMS.i;
            if (xk1.g(a2, activityOplusORMS.q().getText().toString())) {
                j40 j40Var2 = za0.f763a;
                y01 y01Var2 = a11.f10a;
                dd ddVar = new dd(activityOplusORMS, null);
                this.g = 2;
                if (q30.L1(y01Var2, ddVar, this) == m00Var) {
                    return m00Var;
                }
                return ur1.f627a;
            }
            j40 j40Var3 = za0.f763a;
            y01 y01Var3 = a11.f10a;
            cd cdVar = new cd(activityOplusORMS, a2, null);
            this.g = 1;
            if (q30.L1(y01Var3, cdVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    xk1.B1(obj);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        ex0[] ex0VarArr2 = ActivityOplusORMS.i;
        activityOplusORMS.r();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((fd) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
