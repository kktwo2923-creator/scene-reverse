package a;

import android.view.View;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class zi0 implements View.OnClickListener {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Runnable e;
    public final /* synthetic */ sj0 f;
    public final /* synthetic */ ed1 g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ zi0(sj0 sj0Var, boolean z, mx1 mx1Var, ed1 ed1Var, yi0 yi0Var) {
        this.f = sj0Var;
        this.d = z;
        this.e = mx1Var;
        this.g = ed1Var;
        this.h = yi0Var;
    }

    public /* synthetic */ zi0(boolean z, mx1 mx1Var, sj0 sj0Var, ed1 ed1Var, yi0 yi0Var) {
        this.d = z;
        this.e = mx1Var;
        this.f = sj0Var;
        this.g = ed1Var;
        this.h = yi0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        int i = this.c;
        boolean z = this.d;
        Runnable runnable = this.h;
        ed1 ed1Var = this.g;
        sj0 sj0Var = this.f;
        Runnable runnable2 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(sj0Var, "this$0");
                xk1.A(runnable2, "$hapticFeedback");
                xk1.A(ed1Var, "$selectedMode");
                xk1.A(runnable, "$switchMode");
                if (sj0Var.c()) {
                    fq fqVar = Scene.e;
                    nv1.E().edit().putBoolean("pedestal_mode", false).apply();
                }
                if (!z) {
                    runnable2.run();
                    ed1Var.c = view.getTag().toString();
                    runnable.run();
                    break;
                } else {
                    fq fqVar2 = Scene.e;
                    nv1.Y("Unknown App!", 0);
                    break;
                }
            default:
                xk1.A(runnable2, "$hapticFeedback");
                xk1.A(sj0Var, "this$0");
                xk1.A(ed1Var, "$selectedMode");
                xk1.A(runnable, "$switchMode");
                if (!z) {
                    runnable2.run();
                    boolean z2 = !sj0Var.c();
                    fq fqVar3 = Scene.e;
                    nv1.E().edit().putBoolean("pedestal_mode", z2).apply();
                    if (z2) {
                        string = a41.m;
                    } else {
                        string = sj0Var.i.getString(sj0Var.b(), sj0Var.j);
                        xk1.x(string);
                    }
                    ed1Var.c = string;
                    runnable.run();
                    break;
                } else {
                    fq fqVar4 = Scene.e;
                    nv1.Y("Unknown App!", 0);
                    break;
                }
        }
    }
}
