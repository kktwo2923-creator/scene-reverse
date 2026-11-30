package a;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivitySwap;

/* loaded from: classes.dex */
public final /* synthetic */ class zg implements View.OnClickListener {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ u80 d;
    public final /* synthetic */ SwitchOptionItemView e;
    public final /* synthetic */ SwitchOptionItemView f;
    public final /* synthetic */ SwitchOptionItemView g;
    public final /* synthetic */ SwitchOptionItemView h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ zg(u80 u80Var, pb1 pb1Var, SwitchOptionItemView switchOptionItemView, SwitchOptionItemView switchOptionItemView2, SwitchOptionItemView switchOptionItemView3, ActivitySwap activitySwap, SwitchOptionItemView switchOptionItemView4, SwitchOptionItemView switchOptionItemView5) {
        this.d = u80Var;
        this.i = pb1Var;
        this.e = switchOptionItemView;
        this.f = switchOptionItemView2;
        this.g = switchOptionItemView3;
        this.k = activitySwap;
        this.h = switchOptionItemView4;
        this.j = switchOptionItemView5;
    }

    public /* synthetic */ zg(u80 u80Var, yx1 yx1Var, SwitchOptionItemView switchOptionItemView, SwitchOptionItemView switchOptionItemView2, SwitchOptionItemView switchOptionItemView3, SwitchOptionItemView switchOptionItemView4, ql qlVar, u90 u90Var) {
        this.d = u80Var;
        this.i = yx1Var;
        this.e = switchOptionItemView;
        this.f = switchOptionItemView2;
        this.g = switchOptionItemView3;
        this.h = switchOptionItemView4;
        this.j = qlVar;
        this.k = u90Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        int i2 = 0;
        SwitchOptionItemView switchOptionItemView = this.h;
        SwitchOptionItemView switchOptionItemView2 = this.g;
        SwitchOptionItemView switchOptionItemView3 = this.f;
        SwitchOptionItemView switchOptionItemView4 = this.e;
        u80 u80Var = this.d;
        Object obj = this.k;
        Object obj2 = this.j;
        Object obj3 = this.i;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                pb1 pb1Var = (pb1) obj3;
                ActivitySwap activitySwap = (ActivitySwap) obj;
                SwitchOptionItemView switchOptionItemView5 = (SwitchOptionItemView) obj2;
                ex0[] ex0VarArr = ActivitySwap.X;
                xk1.A(u80Var, "$dialog");
                xk1.A(pb1Var, "$radioGroupSimulator");
                xk1.A(activitySwap, "this$0");
                u80Var.a();
                SwitchOptionItemView switchOptionItemView6 = (SwitchOptionItemView) pb1Var.b();
                int i3 = 5;
                if (xk1.g(switchOptionItemView6, switchOptionItemView4)) {
                    i2 = 5;
                } else if (!xk1.g(switchOptionItemView6, switchOptionItemView3)) {
                    if (!xk1.g(switchOptionItemView6, switchOptionItemView2)) {
                        return;
                    } else {
                        i2 = -2;
                    }
                }
                SharedPreferences sharedPreferences = activitySwap.O;
                if (sharedPreferences == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                sharedPreferences.edit().putBoolean("swap_use_loop", switchOptionItemView.i).putInt("swap_priority", i2).putBoolean("swap", switchOptionItemView5.i).apply();
                ta1 ta1Var = activitySwap.N;
                if (ta1Var == null) {
                    xk1.C1("processBarDialog");
                    throw null;
                }
                String string = activitySwap.getString(R.string.please_wait);
                xk1.z(string, "getString(R.string.please_wait)");
                ta1Var.b(string);
                new Thread(new yg(activitySwap, i3)).start();
                return;
            default:
                yx1 yx1Var = (yx1) obj3;
                ql qlVar = (ql) obj2;
                u90 u90Var = (u90) obj;
                xk1.A(u80Var, "$dialog");
                xk1.A(yx1Var, "$globalConfig");
                xk1.A(qlVar, "$xposedExtension");
                xk1.A(u90Var, "this$0");
                u80Var.a();
                yx1Var.d = switchOptionItemView4.i;
                yx1Var.f755a = switchOptionItemView3.i;
                yx1Var.b = switchOptionItemView2.i;
                yx1Var.c = switchOptionItemView.i;
                Object obj4 = qlVar.e;
                if (((qu0) obj4) != null) {
                    try {
                        if (((qu0) obj4) != null) {
                            qu0 qu0Var = (qu0) obj4;
                            xk1.x(qu0Var);
                            ((ou0) qu0Var).c("com.android.systemui_hide_su", yx1Var.f755a);
                            qu0 qu0Var2 = (qu0) qlVar.e;
                            xk1.x(qu0Var2);
                            ((ou0) qu0Var2).c("android_dis_service_foreground", yx1Var.b);
                            qu0 qu0Var3 = (qu0) qlVar.e;
                            xk1.x(qu0Var3);
                            ((ou0) qu0Var3).c("reverse_optimizer", yx1Var.c);
                            qu0 qu0Var4 = (qu0) qlVar.e;
                            xk1.x(qu0Var4);
                            ((ou0) qu0Var4).c("android_scroll", yx1Var.d);
                            qlVar.W();
                            return;
                        }
                    } catch (Exception unused) {
                    }
                }
                Activity activity = u90Var.b;
                Toast.makeText(activity, activity.getString(R.string.scene_addin_save_fail), 0).show();
                return;
        }
    }
}
