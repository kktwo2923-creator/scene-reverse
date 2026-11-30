package a;

import android.widget.Switch;
import com.omarea.Scene;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class np0 extends om1 implements as0 {
    public final /* synthetic */ pp0 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np0(pp0 pp0Var, boolean z, boolean z2, kz kzVar) {
        super(2, kzVar);
        this.g = pp0Var;
        this.h = z;
        this.i = z2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new np0(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = pp0.x0;
        pp0 pp0Var = this.g;
        pp0Var.getClass();
        ((Switch) pp0Var.i0.a(pp0.x0[12])).setChecked(this.h);
        if (this.i) {
            fq fqVar = Scene.e;
            nv1.E().edit().putBoolean("dynamic_control", false).apply();
            pp0Var.Y().setChecked(false);
            ArrayList arrayList = ge0.f180a;
            ge0.a(ne0.u, null);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        np0 np0Var = (np0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        np0Var.e(ur1Var);
        return ur1Var;
    }
}
