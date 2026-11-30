package a;

import android.app.Activity;
import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class b60 extends om1 implements as0 {
    public final /* synthetic */ zc1 g;
    public final /* synthetic */ StringBuilder h;
    public final /* synthetic */ e60 i;
    public final /* synthetic */ v80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b60(zc1 zc1Var, StringBuilder sb, e60 e60Var, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.g = zc1Var;
        this.h = sb;
        this.i = e60Var;
        this.j = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b60(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        boolean z = this.g.c;
        e60 e60Var = this.i;
        if (z) {
            fq fqVar = Scene.e;
            String string = e60Var.f127a.getString(R.string.apps_op_backup_succeed);
            xk1.z(string, "context.getString(R.string.apps_op_backup_succeed)");
            nv1.Y(string, 0);
        } else {
            StringBuilder sb = this.h;
            if (sb.length() > 0) {
                int i = w80.f674a;
                Activity activity = e60Var.f127a;
                String string2 = activity.getString(R.string.apps_op_backup_fail);
                xk1.z(string2, "context.getString(R.string.apps_op_backup_fail)");
                String sb2 = sb.toString();
                xk1.z(sb2, "errors.toString()");
                nv1.G(activity, string2, sb2, null);
            } else {
                fq fqVar2 = Scene.e;
                String string3 = e60Var.f127a.getString(R.string.apps_op_backup_fail);
                xk1.z(string3, "context.getString(R.string.apps_op_backup_fail)");
                nv1.Y(string3, 0);
            }
        }
        this.j.a();
        e60Var.c.a();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        b60 b60Var = (b60) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        b60Var.e(ur1Var);
        return ur1Var;
    }
}
