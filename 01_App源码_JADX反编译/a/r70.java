package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import java.io.File;

/* loaded from: classes.dex */
public final class r70 extends om1 implements as0 {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ a80 h;
    public final /* synthetic */ ta1 i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r70(boolean z, a80 a80Var, ta1 ta1Var, String str, kz kzVar) {
        super(2, kzVar);
        this.g = z;
        this.h = a80Var;
        this.i = ta1Var;
        this.j = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new r70(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        boolean z = this.g;
        ta1 ta1Var = this.i;
        a80 a80Var = this.h;
        if (z) {
            lr0 lr0Var = a80Var.f;
            if (lr0Var != null) {
                lr0Var.b();
            }
            ta1Var.a();
            wr0 wr0Var = a80Var.c;
            if (wr0Var != null) {
                String parent = new File(this.j).getParent();
                if (parent == null) {
                    parent = "/";
                }
                wr0Var.i(nv1.s(parent));
            }
        } else {
            lr0 lr0Var2 = a80Var.f;
            if (lr0Var2 != null) {
                lr0Var2.b();
            }
            ta1Var.a();
            fq fqVar = Scene.e;
            dl1.o(a80Var.f17a, R.string.fs_op_failed, "activity.getString(R.string.fs_op_failed)", 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        r70 r70Var = (r70) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        r70Var.e(ur1Var);
        return ur1Var;
    }
}
