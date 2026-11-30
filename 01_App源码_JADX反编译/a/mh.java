package a;

import android.graphics.drawable.Drawable;
import com.omarea.vtools.activities.ActivityThreadsStat;

/* loaded from: classes.dex */
public final class mh extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityThreadsStat h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh(ActivityThreadsStat activityThreadsStat, String str, kz kzVar) {
        super(2, kzVar);
        this.h = activityThreadsStat;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new mh(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityThreadsStat activityThreadsStat = this.h;
        if (i == 0) {
            xk1.B1(obj);
            t40 c2 = new pp(activityThreadsStat.getContext(), 0, 6, 0).c2(this.i);
            this.g = 1;
            obj = c2.o(this);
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
        lh lhVar = new lh(activityThreadsStat, (Drawable) obj, null);
        this.g = 2;
        if (q30.L1(y01Var, lhVar, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((mh) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
