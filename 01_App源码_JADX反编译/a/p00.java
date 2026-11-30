package a;

import android.app.Application;
import android.content.Context;
import com.omarea.model.CpuStatus;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p00 extends w51 {
    public final String c;
    public final ym1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p00(Context context) {
        super(context, 0);
        xk1.A(context, "context");
        this.c = "cpuconfig.dat";
        this.d = new ym1(o00.e);
    }

    public final void l() {
        ma1 ma1Var = new ma1();
        ym1 ym1Var = this.d;
        boolean booleanValue = ((Boolean) ym1Var.a()).booleanValue();
        kd0 kd0Var = new kd0(booleanValue);
        String str = a41.i;
        CpuStatus cpuStatus = (CpuStatus) d(str);
        String str2 = a41.l;
        CpuStatus cpuStatus2 = (CpuStatus) d(str2);
        String str3 = a41.j;
        CpuStatus cpuStatus3 = (CpuStatus) d(str3);
        String str4 = a41.k;
        CpuStatus cpuStatus4 = (CpuStatus) d(str4);
        jw0 jw0Var = new jw0();
        jw0Var.o(new jw0(), "alias");
        jw0Var.o(new jw0(), "presets");
        jw0 jw0Var2 = new jw0();
        jw0 jw0Var3 = new jw0();
        jw0Var3.o(kd0Var.b(cpuStatus), "call");
        jw0Var2.o(jw0Var3, str);
        jw0 jw0Var4 = new jw0();
        jw0Var4.o(kd0Var.b(cpuStatus2), "call");
        jw0Var2.o(jw0Var4, str2);
        jw0 jw0Var5 = new jw0();
        jw0Var5.o(kd0Var.b(cpuStatus3), "call");
        jw0Var2.o(jw0Var5, str3);
        jw0 jw0Var6 = new jw0();
        jw0Var6.o(kd0Var.b(cpuStatus4), "call");
        jw0Var2.o(jw0Var6, str4);
        String str5 = a41.m;
        jw0 jw0Var7 = new jw0();
        jw0Var7.o(new hw0(), "call");
        jw0Var2.o(jw0Var7, str5);
        jw0Var.o(jw0Var2, "schemes");
        jw0Var.o(kd0.d(), "apps");
        if (booleanValue) {
            cd1 cd1Var = new cd1();
            cd1Var.c = 2;
            cd1 cd1Var2 = new cd1();
            int i = 1;
            cd1Var2.c = 1;
            String w = mz.w();
            int i2 = 3;
            if (xk1.g(w, "pineapple") || xk1.g(w, "tuna")) {
                cd1Var.c = 3;
            } else if (((ArrayList) kd0Var.b).size() == 2) {
                cd1Var.c = 1;
                cd1Var2.c = 0;
            }
            hw0 hw0Var = new hw0();
            jw0 jw0Var8 = new jw0();
            jw0Var8.o("All", "friendly");
            hw0 hw0Var2 = new hw0();
            hw0Var2.e("*");
            jw0Var8.o(hw0Var2, "packages");
            ot otVar = new ot(cpuStatus, cd1Var, cd1Var2, i);
            xw0 xw0Var = new xw0();
            otVar.i(xw0Var);
            ot otVar2 = new ot(cpuStatus2, cd1Var, cd1Var2, i2);
            xw0 xw0Var2 = new xw0();
            otVar2.i(xw0Var2);
            ot otVar3 = new ot(cpuStatus3, cd1Var, cd1Var2, 5);
            xw0 xw0Var3 = new xw0();
            otVar3.i(xw0Var3);
            ot otVar4 = new ot(cpuStatus4, cd1Var, cd1Var2, 7);
            xw0 xw0Var4 = new xw0();
            otVar4.i(xw0Var4);
            jw0Var8.o(new ww0(xw0Var, xw0Var2, xw0Var3, xw0Var4), "modes");
            hw0Var.e(jw0Var8);
            jw0Var.o(hw0Var, "games");
        } else {
            jw0Var.o(kd0.d(), "games");
        }
        boolean booleanValue2 = ((Boolean) ym1Var.a()).booleanValue();
        ma1Var.a();
        String str6 = sg0.f545a;
        String r = jw0Var.r(2);
        xk1.z(r, "json.toString(2)");
        Charset charset = gv.f197a;
        byte[] bytes = r.getBytes(charset);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        Application application = ma1Var.f370a;
        sg0.i(application, "profile.json", bytes);
        sg0.h(application, booleanValue2 ? "custom_fas.json" : "custom.json", "manifest.json");
        byte[] bytes2 = "exit 0".getBytes(charset);
        xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
        sg0.i(application, "powercfg.sh", bytes2);
        ma1.b(ma1Var);
    }
}
