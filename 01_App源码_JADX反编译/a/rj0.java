package a;

import com.omarea.common.ui.TickSlider;
import java.util.List;

/* loaded from: classes.dex */
public final class rj0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ sj0 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ List j;
    public final /* synthetic */ TickSlider k;
    public final /* synthetic */ cd1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj0(sj0 sj0Var, String str, List list, TickSlider tickSlider, cd1 cd1Var, kz kzVar) {
        super(2, kzVar);
        this.h = sj0Var;
        this.i = str;
        this.j = list;
        this.k = tickSlider;
        this.l = cd1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rj0(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            pd1 pd1Var = this.h.k;
            this.g = 1;
            obj = pd1Var.a(this.i, this);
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
        int i2 = ((nd1) obj).f410a;
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        qj0 qj0Var = new qj0(this.j, i2, this.k, this.l, null);
        this.g = 2;
        if (q30.L1(y01Var, qj0Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((rj0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
