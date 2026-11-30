package a;

import android.app.Application;
import android.provider.Settings;
import com.omarea.Scene;
import com.omarea.model.FpsWatchSession;

/* loaded from: classes.dex */
public final class d81 extends tx0 implements wr0 {
    public final /* synthetic */ long d;
    public final /* synthetic */ h81 e;
    public final /* synthetic */ FpsWatchSession f;
    public final /* synthetic */ a81 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;
    public final /* synthetic */ double l;
    public final /* synthetic */ double m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;
    public final /* synthetic */ double p;
    public final /* synthetic */ double q;
    public final /* synthetic */ double r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ hw0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d81(long j, h81 h81Var, FpsWatchSession fpsWatchSession, a81 a81Var, String str, float f, float f2, float f3, double d, double d2, int i, int i2, double d3, double d4, double d5, float f4, float f5, float f6, float f7, hw0 hw0Var) {
        super(1);
        this.d = j;
        this.e = h81Var;
        this.f = fpsWatchSession;
        this.g = a81Var;
        this.h = str;
        this.i = f;
        this.j = f2;
        this.k = f3;
        this.l = d;
        this.m = d2;
        this.n = i;
        this.o = i2;
        this.p = d3;
        this.q = d4;
        this.r = d5;
        this.s = f4;
        this.t = f5;
        this.u = f6;
        this.v = f7;
        this.w = hw0Var;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        StringBuilder sb = new StringBuilder();
        sb.append(this.d);
        xw0Var.o(sb.toString(), "id");
        fq fqVar = Scene.e;
        Application u = nv1.u();
        this.e.getClass();
        String string = Settings.Secure.getString(u.getContentResolver(), "android_id");
        xk1.z(string, "getString(\n            c…cure.ANDROID_ID\n        )");
        xw0Var.o(string, "androidId");
        FpsWatchSession fpsWatchSession = this.f;
        xk1.x(fpsWatchSession);
        xw0Var.o(fpsWatchSession.beginTime, "time");
        xw0Var.o(fpsWatchSession.appName, "appName");
        xw0Var.o(fpsWatchSession.packageName, "pkg");
        xw0Var.o(fpsWatchSession.packageVersion, "version");
        xw0Var.o(fpsWatchSession.viewSize, "viewSize");
        a81 a81Var = this.g;
        String str = a81Var.e;
        if (str == null) {
            xk1.C1("model");
            throw null;
        }
        xw0Var.o(str, "model");
        xw0Var.o(a81Var.f, "marketModel");
        xw0Var.o(a81Var.a(), "mode");
        String str2 = a81Var.g;
        if (str2 == null) {
            xk1.C1("workingMode");
            throw null;
        }
        xw0Var.o(str2, "workingMode");
        xw0Var.o(Integer.valueOf(a81Var.f18a), "sdkInt");
        String str3 = a81Var.b;
        if (str3 == null) {
            xk1.C1("platform");
            throw null;
        }
        xw0Var.o(str3, "platform");
        String str4 = a81Var.c;
        if (str4 == null) {
            xk1.C1("machine");
            throw null;
        }
        xw0Var.o(str4, "machine");
        String str5 = a81Var.d;
        if (str5 == null) {
            xk1.C1("manufacturer");
            throw null;
        }
        xw0Var.o(str5, "manufacturer");
        xw0Var.o(a81Var.i, "version");
        xw0Var.o(fpsWatchSession.sessionDesc, "remark");
        xw0Var.o(this.h, "modifiedFrom");
        c81 c81Var = new c81(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w);
        xw0 xw0Var2 = new xw0();
        c81Var.i(xw0Var2);
        xw0Var.o(xw0Var2, "summary");
        return ur1.f627a;
    }
}
