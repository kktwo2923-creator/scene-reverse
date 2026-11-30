package a;

import com.omarea.vtools.activities.ActivityThreadsStat;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public final class kh extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityThreadsStat h;
    public final /* synthetic */ List i;
    public final /* synthetic */ String j;
    public final /* synthetic */ v80 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh(ActivityThreadsStat activityThreadsStat, List list, String str, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = activityThreadsStat;
        this.i = list;
        this.j = str;
        this.k = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new kh(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Object R;
        boolean z;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            List list = this.i;
            String str = this.j;
            ex0[] ex0VarArr = ActivityThreadsStat.v;
            ActivityThreadsStat activityThreadsStat = this.h;
            activityThreadsStat.getClass();
            try {
                String d = activityThreadsStat.m.d(activityThreadsStat.n, list);
                if (d == null) {
                    z = false;
                } else {
                    String str2 = sg0.f545a;
                    File file = new File(sg0.f545a, str + ".csv");
                    byte[] bytes = d.getBytes(gv.f197a);
                    xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                    sg0.f(file, bytes);
                    z = true;
                }
                R = Boolean.valueOf(z);
            } catch (Throwable th) {
                R = xk1.R(th);
            }
            Object obj2 = Boolean.FALSE;
            if (R instanceof se1) {
                R = obj2;
            }
            boolean booleanValue = ((Boolean) R).booleanValue();
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            jh jhVar = new jh(this.k, activityThreadsStat, booleanValue, null);
            this.g = 1;
            if (q30.L1(y01Var, jhVar, this) == m00Var) {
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
        return ((kh) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
