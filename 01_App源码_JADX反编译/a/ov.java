package a;

import android.content.Context;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ov extends om1 implements as0 {
    public final /* synthetic */ rv g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov(rv rvVar, String str, String str2, kz kzVar) {
        super(2, kzVar);
        this.g = rvVar;
        this.h = str;
        this.i = str2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ov(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        String str = f30.v;
        String m0 = q30.m0(false);
        int i = w80.f674a;
        rv rvVar = this.g;
        Context context = rvVar.f524a;
        String string = context.getString(R.string.error_root);
        xk1.z(string, "context.getString(R.string.error_root)");
        String str2 = "Current Mode: " + this.h + "\nSU CMD: " + m0 + "\nCurrent User: " + this.i + "\n\nLogs:\n" + str;
        String string2 = rvVar.f524a.getString(R.string.btn_confirm);
        xk1.z(string2, "context.getString(R.string.btn_confirm)");
        t80 t80Var = new t80(string2, rvVar.c, 4);
        String string3 = rvVar.f524a.getString(R.string.switch_root_cmd);
        xk1.z(string3, "context.getString(R.string.switch_root_cmd)");
        u80 g = nv1.g(context, string, str2, t80Var, new t80(string3, new lx(17, rvVar), 4));
        g.b(false);
        return g;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ov) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
