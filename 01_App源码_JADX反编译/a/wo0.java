package a;

import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final /* synthetic */ class wo0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f683a;
    public final /* synthetic */ pp0 b;

    public /* synthetic */ wo0(pp0 pp0Var, int i) {
        this.f683a = i;
        this.b = pp0Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.f683a;
        pp0 pp0Var = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = pp0.x0;
                xk1.A(pp0Var, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                ((LinearLayout) pp0Var.g0.a(pp0.x0[10])).setVisibility(z ? 0 : 8);
                if (!z) {
                    fq fqVar = Scene.e;
                    String m = pp0Var.m(R.string.schedule_restore_automatic);
                    xk1.z(m, "getString(R.string.schedule_restore_automatic)");
                    nv1.Y(m, 1);
                    nv1.d(new kp0(pp0Var, null));
                    break;
                } else {
                    fq fqVar2 = Scene.e;
                    nv1.d(new lp0(1, null));
                    break;
                }
            default:
                ex0[] ex0VarArr2 = pp0.x0;
                xk1.A(pp0Var, "this$0");
                xk1.A(compoundButton, "<anonymous parameter 0>");
                ((LinearLayout) pp0Var.j0.a(pp0.x0[13])).setVisibility(z ? 8 : 0);
                break;
        }
    }
}
