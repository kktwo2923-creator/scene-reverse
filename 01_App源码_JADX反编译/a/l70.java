package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l70 extends om1 implements as0 {
    public final /* synthetic */ a80 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ ed1 i;
    public final /* synthetic */ ArrayList j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l70(a80 a80Var, String str, ed1 ed1Var, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.g = a80Var;
        this.h = str;
        this.i = ed1Var;
        this.j = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new l70(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        a80 a80Var = this.g;
        wr0 wr0Var = a80Var.c;
        if (wr0Var != null) {
            wr0Var.i(nv1.s(this.h));
        }
        ((v80) this.i.c).a();
        boolean z = !this.j.isEmpty();
        pm pmVar = a80Var.f17a;
        if (z) {
            int i = w80.f674a;
            String string = pmVar.getString(R.string.fs_batch_move_failed);
            xk1.z(string, "activity.getString(R.string.fs_batch_move_failed)");
            nv1.a0(pmVar, string, ww.B2(this.j, "\n", null, null, null, 62), new z9(10, a80Var), null, 16);
        } else {
            lr0 lr0Var = a80Var.f;
            if (lr0Var != null) {
                lr0Var.b();
            }
            fq fqVar = Scene.e;
            dl1.o(pmVar, R.string.fs_op_done, "activity.getString(R.string.fs_op_done)", 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        l70 l70Var = (l70) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        l70Var.e(ur1Var);
        return ur1Var;
    }
}
