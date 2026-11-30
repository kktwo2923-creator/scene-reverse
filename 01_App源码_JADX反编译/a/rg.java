package a;

import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class rg extends om1 implements as0 {
    public int g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ActivityStartSplash i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg(ActivityStartSplash activityStartSplash, kz kzVar, boolean z) {
        super(2, kzVar);
        this.h = z;
        this.i = activityStartSplash;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rg(this.i, kzVar, this.h);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            boolean z = this.h;
            ActivityStartSplash activityStartSplash = this.i;
            if (z) {
                this.g = 1;
                if (ActivityStartSplash.i(activityStartSplash, this) == m00Var) {
                    return m00Var;
                }
            } else {
                ((c70) activityStartSplash.l.a()).c();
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
        return ((rg) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
