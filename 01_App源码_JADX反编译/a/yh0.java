package a;

import com.omarea.Scene;

/* loaded from: classes.dex */
public final class yh0 extends om1 implements wr0 {
    public int g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh0(boolean z, kz kzVar) {
        super(1, kzVar);
        this.h = z;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            fq fqVar = Scene.e;
            boolean z = false;
            if (nv1.t("frame_time_monitor", false) || (nv1.t("low_fps", false) && this.h)) {
                z = true;
            }
            this.g = 1;
            if (f30Var.G(z, this) == m00Var) {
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

    @Override // a.wr0
    public final Object i(Object obj) {
        return new yh0(this.h, (kz) obj).e(ur1.f627a);
    }
}
