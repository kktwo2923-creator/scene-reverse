package a;

import com.omarea.vtools.activities.ActivityImg;

/* loaded from: classes.dex */
public final class fb extends om1 implements as0 {
    public int g;
    public final /* synthetic */ mj1 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ ta1 j;
    public final /* synthetic */ ActivityImg k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(mj1 mj1Var, ta1 ta1Var, ActivityImg activityImg, String str, kz kzVar) {
        super(2, kzVar);
        this.h = mj1Var;
        this.i = str;
        this.j = ta1Var;
        this.k = activityImg;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fb(this.h, this.j, this.k, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            String str = "mkdir -p '" + ir.f256a + "'\ndd if='" + this.h.c + "' of='" + this.i + "'\necho $?";
            xk1.A(str, "shell");
            f30 f30Var = f30.f142a;
            String m = f30.m(str);
            y01 y01Var = a11.f10a;
            eb ebVar = new eb(this.j, m, this.k, this.i, null);
            this.g = 1;
            if (q30.L1(y01Var, ebVar, this) == m00Var) {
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
        return ((fb) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
