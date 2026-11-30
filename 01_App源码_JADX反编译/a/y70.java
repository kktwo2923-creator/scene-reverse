package a;

import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class y70 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ a80 h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y70(v80 v80Var, a80 a80Var, boolean z, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = a80Var;
        this.i = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new y70(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        a80 a80Var = this.h;
        lr0 lr0Var = a80Var.b;
        if (lr0Var != null) {
            lr0Var.b();
        }
        pm pmVar = a80Var.f17a;
        if (this.i) {
            fq fqVar = Scene.e;
            dl1.o(pmVar, R.string.fs_compress_done, "activity.getString(R.string.fs_compress_done)", 0);
        } else {
            fq fqVar2 = Scene.e;
            dl1.o(pmVar, R.string.fs_op_failed, "activity.getString(R.string.fs_op_failed)", 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        y70 y70Var = (y70) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        y70Var.e(ur1Var);
        return ur1Var;
    }
}
