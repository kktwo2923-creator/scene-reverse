package a;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes.dex */
public final class ba0 extends om1 implements as0 {
    public final /* synthetic */ w31 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba0(w31 w31Var, kz kzVar) {
        super(2, kzVar);
        this.g = w31Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ba0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String f1;
        boolean z;
        xk1.B1(obj);
        w31 w31Var = this.g;
        try {
            URLConnection openConnection = new URL(wk1.e((String) w31Var.c, "vi/lastversion.json")).openConnection();
            xk1.y(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            f1 = xk1.f1(new BufferedReader(new InputStreamReader(((HttpURLConnection) openConnection).getInputStream())));
        } catch (Exception unused) {
            w31Var.f671a = true;
        }
        if (!am1.d2(f1, "NoSuchKey") && !am1.d2(f1, "AccessDenied")) {
            z = false;
            w31Var.f671a = z;
            return ur1.f627a;
        }
        z = true;
        w31Var.f671a = z;
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ba0 ba0Var = (ba0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ba0Var.e(ur1Var);
        return ur1Var;
    }
}
