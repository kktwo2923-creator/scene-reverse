package a;

import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class bg0 extends om1 implements as0 {
    public final /* synthetic */ v80 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ w51 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg0(w51 w51Var, v80 v80Var, String str, kz kzVar) {
        super(2, kzVar);
        this.g = v80Var;
        this.h = str;
        this.i = w51Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new bg0(this.i, this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        String str = this.h;
        if (str == null || str.length() == 0) {
            fq fqVar = Scene.e;
            String string = this.i.f673a.getString(R.string.file_open_ok);
            xk1.z(string, "context.getString(R.string.file_open_ok)");
            nv1.Y(string, 0);
        } else {
            fq fqVar2 = Scene.e;
            nv1.Y(str, 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        bg0 bg0Var = (bg0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        bg0Var.e(ur1Var);
        return ur1Var;
    }
}
