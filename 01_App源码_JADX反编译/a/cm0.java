package a;

import android.widget.CompoundButton;

/* loaded from: classes.dex */
public final class cm0 extends om1 implements as0 {
    public final /* synthetic */ CompoundButton g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm0(CompoundButton compoundButton, boolean z, kz kzVar) {
        super(2, kzVar);
        this.g = compoundButton;
        this.h = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new cm0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.setChecked(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        cm0 cm0Var = (cm0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        cm0Var.e(ur1Var);
        return ur1Var;
    }
}
