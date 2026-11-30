package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityImg;

/* loaded from: classes.dex */
public final class hb extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityImg h;
    public final /* synthetic */ String i;
    public final /* synthetic */ mj1 j;
    public final /* synthetic */ ta1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(mj1 mj1Var, ta1 ta1Var, ActivityImg activityImg, String str, kz kzVar) {
        super(2, kzVar);
        this.h = activityImg;
        this.i = str;
        this.j = mj1Var;
        this.k = ta1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hb(this.j, this.k, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityImg activityImg = this.h;
            String str = xk1.s0(activityImg.getContext(), R.raw.install_image) + "\nflash_image '" + this.i + "' '" + this.j.c + "'\necho $?";
            xk1.A(str, "shell");
            f30 f30Var = f30.f142a;
            String m = f30.m(str);
            y01 y01Var = a11.f10a;
            gb gbVar = new gb(this.k, activityImg, m, null);
            this.g = 1;
            if (q30.L1(y01Var, gbVar, this) == m00Var) {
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
        return ((hb) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
