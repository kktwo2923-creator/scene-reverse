package a;

import android.app.Activity;
import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class x50 extends om1 implements as0 {
    public final /* synthetic */ StringBuilder g;
    public final /* synthetic */ e60 h;
    public final /* synthetic */ v80 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x50(StringBuilder sb, e60 e60Var, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.g = sb;
        this.h = e60Var;
        this.i = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new x50(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        StringBuilder sb = this.g;
        int length = sb.length();
        e60 e60Var = this.h;
        if (length > 0) {
            int i = w80.f674a;
            Activity activity = e60Var.f127a;
            String string = activity.getString(R.string.apps_op_restore_fail);
            xk1.z(string, "context.getString(R.string.apps_op_restore_fail)");
            String sb2 = sb.toString();
            xk1.z(sb2, "errors.toString()");
            nv1.G(activity, string, sb2, null);
        } else {
            fq fqVar = Scene.e;
            String string2 = e60Var.f127a.getString(R.string.apps_op_restore_succeed);
            xk1.z(string2, "context.getString(R.stri….apps_op_restore_succeed)");
            nv1.Y(string2, 0);
        }
        this.i.a();
        e60Var.c.a();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        x50 x50Var = (x50) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        x50Var.e(ur1Var);
        return ur1Var;
    }
}
