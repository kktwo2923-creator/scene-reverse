package a;

import android.content.Context;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.util.List;

/* loaded from: classes.dex */
public final class jj0 extends tx0 implements wr0 {
    public final /* synthetic */ List d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ sj0 h;
    public final /* synthetic */ Context i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ int k;
    public final /* synthetic */ cd1 l;
    public final /* synthetic */ String m;
    public final /* synthetic */ Runnable n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj0(List list, boolean z, boolean z2, boolean z3, sj0 sj0Var, Context context, boolean z4, int i, cd1 cd1Var, String str, xi0 xi0Var) {
        super(1);
        this.d = list;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = sj0Var;
        this.i = context;
        this.j = z4;
        this.k = i;
        this.l = cd1Var;
        this.m = str;
        this.n = xi0Var;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        int i;
        int intValue = ((Number) this.d.get(((Number) obj).intValue())).intValue();
        if (this.e && !this.f && this.g) {
            pd1 pd1Var = this.h.k;
            pd1Var.i(this.m, null, Integer.valueOf(intValue));
            pd1Var.h();
        } else {
            fq fqVar = Scene.e;
            String string = this.i.getString(R.string.detail_refresh_rate_keep);
            xk1.z(string, "context.getString(R.stri…detail_refresh_rate_keep)");
            nv1.Y(string, 0);
        }
        boolean z = this.j;
        cd1 cd1Var = this.l;
        boolean z2 = z && (intValue > (i = this.k) || cd1Var.c > i);
        cd1Var.c = intValue;
        q30.K0(q30.b(za0.b), null, new ij0(this.h, intValue, z2, this.n, null), 3);
        return ur1.f627a;
    }
}
