package a;

import com.omarea.ui.fps.BatteryIOView;

/* loaded from: classes.dex */
public final class es extends om1 implements as0 {
    public final /* synthetic */ BatteryIOView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es(BatteryIOView batteryIOView, kz kzVar) {
        super(2, kzVar);
        this.g = batteryIOView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new es(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        es esVar = (es) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        esVar.e(ur1Var);
        return ur1Var;
    }
}
