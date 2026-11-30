package a;

import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class g70 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ a80 h;
    public final /* synthetic */ f70 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g70(v80 v80Var, a80 a80Var, f70 f70Var, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = a80Var;
        this.i = f70Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new g70(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        int i = w80.f674a;
        pm pmVar = this.h.f17a;
        String string = pmVar.getString(R.string.fs_batch_exists);
        xk1.z(string, "activity.getString(R.string.fs_batch_exists)");
        return nv1.G(pmVar, string, ww.B2(this.i.f146a, "\n", null, null, null, 62), new nt(22));
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((g70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
