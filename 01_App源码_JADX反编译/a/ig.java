package a;

import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class ig extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityStartSplash h;
    public final /* synthetic */ c3 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig(c3 c3Var, ActivityStartSplash activityStartSplash, kz kzVar) {
        super(2, kzVar);
        this.h = activityStartSplash;
        this.i = c3Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ig(this.i, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            if (ActivityStartSplash.i(this.h, this) == m00Var) {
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
        this.g = 2;
        if (this.i.a(null, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ig) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
