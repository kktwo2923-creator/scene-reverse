package a;

import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class v70 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ff1 h;
    public final /* synthetic */ a80 i;
    public final /* synthetic */ v80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v70(ff1 ff1Var, a80 a80Var, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = ff1Var;
        this.i = a80Var;
        this.j = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new v70(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            boolean j = mz.j(this.h.c);
            a80 a80Var = this.i;
            if (!j) {
                fq fqVar = Scene.e;
                dl1.o(a80Var.f17a, R.string.fs_op_failed, "activity.getString(R.string.fs_op_failed)", 0);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            u70 u70Var = new u70(this.j, a80Var, null);
            this.g = 1;
            if (q30.L1(y01Var, u70Var, this) == m00Var) {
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
        return ((v70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
