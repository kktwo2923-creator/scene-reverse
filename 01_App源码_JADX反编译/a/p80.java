package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityFpsSessions;
import com.omarea.vtools.activities.ActivityFreezeApps;
import com.omarea.vtools.activities.ActivityMiuiThermal;
import com.omarea.vtools.activities.ActivitySwap;

/* loaded from: classes.dex */
public final /* synthetic */ class p80 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ u80 d;

    public /* synthetic */ p80(u80 u80Var, int i) {
        this.c = i;
        this.d = u80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        u80 u80Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(u80Var, "$d");
                u80Var.a();
                break;
            case 1:
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ex0[] ex0VarArr2 = ActivityFpsSessions.t;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 3:
                ActivityFreezeApps.freezeSettingsDialog$lambda$29(u80Var, view);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr3 = ActivityMiuiThermal.j;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 5:
                ex0[] ex0VarArr4 = ActivitySwap.X;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr5 = ActivitySwap.X;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 7:
                ex0[] ex0VarArr6 = ActivitySwap.X;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 8:
                ex0[] ex0VarArr7 = ActivitySwap.X;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 9:
                ex0[] ex0VarArr8 = ActivitySwap.X;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 10:
                ex0[] ex0VarArr9 = ActivitySwap.X;
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 11:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 12:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 13:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 14:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 15:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 16:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 17:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 18:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 19:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 20:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 21:
                u80Var.a();
                break;
            case 22:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            case 23:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                f30.A("custom-cache");
                break;
            case 24:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
            default:
                xk1.A(u80Var, "$dialog");
                u80Var.a();
                break;
        }
    }
}
