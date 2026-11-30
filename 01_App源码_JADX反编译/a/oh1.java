package a;

import android.content.Context;
import com.omarea.Scene;
import java.net.URLEncoder;

/* loaded from: classes.dex */
public final class oh1 extends om1 implements as0 {
    public final /* synthetic */ ph1 g;
    public final /* synthetic */ rw h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh1(ph1 ph1Var, rw rwVar, kz kzVar) {
        super(2, kzVar);
        this.g = ph1Var;
        this.h = rwVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new oh1(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        rw rwVar = this.h;
        String str = rwVar.k;
        String str2 = rwVar.l;
        ph1 ph1Var = this.g;
        Context context = ph1Var.e;
        try {
            if (str2.length() > 0) {
                byte[] b = nu0.b(ph1Var, ph1Var.h + URLEncoder.encode(str, "UTF-8"));
                if (sg0.i(context, "scene-daemon-bak", b)) {
                    fq fqVar = Scene.e;
                    ym1 ym1Var = ls1.b;
                    nv1.P("daemon_version_name", nv1.w().b);
                    nv1.P("daemon_build_time", str2);
                }
                sg0.i(context, "scene-daemon", b);
            } else {
                fq fqVar2 = Scene.e;
                nv1.P("daemon_version_name", null);
                nv1.P("daemon_build_time", null);
            }
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        oh1 oh1Var = (oh1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        oh1Var.e(ur1Var);
        return ur1Var;
    }
}
