package a;

import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class lg extends om1 implements as0 {
    public int g;
    public final /* synthetic */ c3 h;
    public final /* synthetic */ ActivityStartSplash i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg(c3 c3Var, ActivityStartSplash activityStartSplash, kz kzVar) {
        super(2, kzVar);
        this.h = c3Var;
        this.i = activityStartSplash;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new lg(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            kg kgVar = new kg(this.i);
            this.g = 1;
            if (this.h.a(kgVar, this) == m00Var) {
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
        return ((lg) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
