package a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class lq0 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ zq0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lq0(zq0 zq0Var, int i) {
        super(0);
        this.d = i;
        this.e = zq0Var;
    }

    public final void a() {
        int i = this.d;
        zq0 zq0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                q30.K0(q30.b(za0.b), null, new kq0(zq0Var, null), 3);
                break;
            case 1:
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            default:
                fq fqVar = Scene.e;
                String string = nv1.E().getString("user_name", "");
                String str = string != null ? string : "";
                LayoutInflater layoutInflater = zq0Var.N;
                if (layoutInflater == null) {
                    layoutInflater = zq0Var.x(null);
                    zq0Var.N = layoutInflater;
                }
                View inflate = layoutInflater.inflate(R.layout.dialog_set_main, (ViewGroup) null);
                int i2 = w80.f674a;
                xm0 L = zq0Var.L();
                String m = zq0Var.m(R.string.btn_confirm);
                xk1.z(m, "getString(R.string.btn_confirm)");
                nv1.k(L, inflate, new t80(m, new tq0(zq0Var, inflate, str, 0), 4));
                break;
            case 3:
                ex0[] ex0VarArr = zq0.v0;
                new w31(zq0Var.L(), zq0Var.p0, zq0Var.V()).d();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                zq0.T(zq0Var);
                break;
            case 5:
                zq0.T(zq0Var);
                break;
        }
    }

    @Override // a.lr0
    public final Object b() {
        ur1 ur1Var = ur1.f627a;
        int i = this.d;
        zq0 zq0Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a();
                return ur1Var;
            case 1:
                return new c70(zq0Var.L(), zq0Var.p0, zq0Var.V());
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return new sg(2, zq0Var);
            case 3:
                a();
                return ur1Var;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                a();
                return ur1Var;
            case 5:
                a();
                return ur1Var;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return new ta1(zq0Var.L(), null);
            default:
                a();
                return ur1Var;
        }
    }
}
