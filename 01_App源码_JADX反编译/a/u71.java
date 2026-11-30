package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.sysmbol.PerfOptionsRender;
import java.util.List;

/* loaded from: classes.dex */
public final class u71 implements vl0 {
    public final /* synthetic */ int c;
    public final /* synthetic */ v71 d;
    public final /* synthetic */ PerfOptionsRender e;
    public final /* synthetic */ wm1 f;

    public /* synthetic */ u71(v71 v71Var, PerfOptionsRender perfOptionsRender, wm1 wm1Var, int i) {
        this.c = i;
        this.d = v71Var;
        this.e = perfOptionsRender;
        this.f = wm1Var;
    }

    public u71(PerfOptionsRender perfOptionsRender, wm1 wm1Var, v71 v71Var) {
        this.c = 2;
        this.e = perfOptionsRender;
        this.f = wm1Var;
        this.d = v71Var;
    }

    @Override // a.vl0
    public final Object getValue() {
        int i = this.c;
        v71 v71Var = this.d;
        wm1 wm1Var = this.f;
        PerfOptionsRender perfOptionsRender = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String a2 = v71Var.a(PerfOptionsRender.a(perfOptionsRender, wm1Var));
                xk1.x(a2);
                return Integer.valueOf(Integer.parseInt(a2));
            case 1:
                String a3 = v71Var.a(PerfOptionsRender.a(perfOptionsRender, wm1Var));
                xk1.x(a3);
                return Double.valueOf(Double.parseDouble(a3));
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return Boolean.valueOf(xk1.g(v71Var.a(PerfOptionsRender.a(perfOptionsRender, wm1Var)), wm1Var.j));
            case 3:
                String a4 = v71Var.a(PerfOptionsRender.a(perfOptionsRender, wm1Var));
                return a4 != null ? ww.P2(am1.w2(a4, new String[]{","}, 0, 6)) : ud0.c;
            default:
                return v71Var.a(PerfOptionsRender.a(perfOptionsRender, wm1Var));
        }
    }

    @Override // a.vl0
    public final void setValue(Object obj) {
        int i = this.c;
        PerfOptionsRender perfOptionsRender = this.e;
        v71 v71Var = this.d;
        wm1 wm1Var = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int intValue = ((Number) obj).intValue();
                String str = wm1Var.c;
                String b = v71Var.b(String.valueOf(intValue));
                xk1.x(b);
                PerfOptionsRender.b(perfOptionsRender, str, b);
                break;
            case 1:
                String str2 = wm1Var.c;
                StringBuilder sb = new StringBuilder();
                sb.append((Double) obj);
                String b2 = v71Var.b(sb.toString());
                xk1.x(b2);
                PerfOptionsRender.b(perfOptionsRender, str2, b2);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str3 = wm1Var.c;
                String b3 = v71Var.b(booleanValue ? wm1Var.j : wm1Var.k);
                xk1.x(b3);
                PerfOptionsRender.b(perfOptionsRender, str3, b3);
                break;
            case 3:
                List list = (List) obj;
                xk1.A(list, "value");
                String str4 = wm1Var.c;
                String b4 = v71Var.b(ww.B2(list, ",", null, null, null, 62));
                xk1.x(b4);
                PerfOptionsRender.b(perfOptionsRender, str4, b4);
                break;
            default:
                String str5 = wm1Var.c;
                String b5 = v71Var.b((String) obj);
                xk1.x(b5);
                PerfOptionsRender.b(perfOptionsRender, str5, b5);
                break;
        }
    }
}
