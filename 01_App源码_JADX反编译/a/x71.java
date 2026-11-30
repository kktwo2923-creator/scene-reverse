package a;

import com.omarea.common.ui.SelectView;
import com.omarea.sysmbol.PerfOptionsRender;

/* loaded from: classes.dex */
public final class x71 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ PerfOptionsRender h;
    public final /* synthetic */ wm1 i;
    public final /* synthetic */ SelectView j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x71(PerfOptionsRender perfOptionsRender, wm1 wm1Var, SelectView selectView, kz kzVar) {
        super(2, kzVar);
        this.h = perfOptionsRender;
        this.i = wm1Var;
        this.j = selectView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new x71(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                String a2 = PerfOptionsRender.a(this.h, this.i);
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                w71 w71Var = new w71(this.j, a2, null);
                this.g = 1;
                if (q30.L1(y01Var, w71Var, this) == m00Var) {
                    return m00Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((x71) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
