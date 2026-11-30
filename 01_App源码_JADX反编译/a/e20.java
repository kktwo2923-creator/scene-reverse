package a;

import com.omarea.Scene;

/* loaded from: classes.dex */
public final class e20 extends om1 implements as0 {
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e20(String str, kz kzVar) {
        super(2, kzVar);
        this.g = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new e20(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        if (f30.g != null) {
            String str = this.g;
            xk1.A(str, "message");
            fq fqVar = Scene.e;
            nv1.Y(str, 1);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        e20 e20Var = (e20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        e20Var.e(ur1Var);
        return ur1Var;
    }
}
