package a;

import com.omarea.ui.power.PowerStatView;

/* loaded from: classes.dex */
public final class e91 extends om1 implements as0 {
    public final /* synthetic */ PowerStatView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e91(PowerStatView powerStatView, kz kzVar) {
        super(2, kzVar);
        this.g = powerStatView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new e91(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        PowerStatView powerStatView = this.g;
        if (powerStatView.isAttachedToWindow()) {
            try {
                powerStatView.invalidate();
            } catch (Exception unused) {
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        e91 e91Var = (e91) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        e91Var.e(ur1Var);
        return ur1Var;
    }
}
