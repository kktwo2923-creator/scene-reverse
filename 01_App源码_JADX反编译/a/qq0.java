package a;

import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.model.AccountPointsResponse;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class qq0 extends om1 implements as0 {
    public final /* synthetic */ zq0 g;
    public final /* synthetic */ AccountPointsResponse h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq0(zq0 zq0Var, AccountPointsResponse accountPointsResponse, kz kzVar) {
        super(2, kzVar);
        this.g = zq0Var;
        this.h = accountPointsResponse;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qq0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = zq0.v0;
        zq0 zq0Var = this.g;
        TextView W = zq0Var.W();
        String m = zq0Var.m(R.string.user_points);
        AccountPointsResponse accountPointsResponse = this.h;
        W.setText(m + (accountPointsResponse != null ? new Integer(accountPointsResponse.getFree()) : null));
        if (accountPointsResponse != null && accountPointsResponse.getUnbind()) {
            fq fqVar = Scene.e;
            nv1.E().edit().remove("user_name").apply();
            ((TextView) zq0Var.k0.a(zq0.v0[14])).setText(zq0Var.m(R.string.user_unregistered));
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        qq0 qq0Var = (qq0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        qq0Var.e(ur1Var);
        return ur1Var;
    }
}
