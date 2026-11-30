package a;

import android.content.Context;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
public final class mj0 extends om1 implements as0 {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ CompoundButton h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ Context j;
    public final /* synthetic */ Runnable k;
    public final /* synthetic */ rs l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj0(boolean z, CompoundButton compoundButton, boolean z2, Context context, Runnable runnable, rs rsVar, kz kzVar) {
        super(2, kzVar);
        this.g = z;
        this.h = compoundButton;
        this.i = z2;
        this.j = context;
        this.k = runnable;
        this.l = rsVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new mj0(this.g, this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        boolean z = this.g;
        CompoundButton compoundButton = this.h;
        if (z) {
            compoundButton.setChecked(this.i);
            compoundButton.setOnClickListener(new vh(this.j, this.k, this.l, 23));
        } else {
            compoundButton.setEnabled(false);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        mj0 mj0Var = (mj0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        mj0Var.e(ur1Var);
        return ur1Var;
    }
}
