package a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.ui.procs.ProcessGroupView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class s91 extends vc1 {
    public final /* synthetic */ u91 A;
    public final ImageView u;
    public final ImageView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s91(u91 u91Var, View view) {
        super(view);
        this.A = u91Var;
        View findViewById = view.findViewById(R.id.ProcessExpand);
        xk1.z(findViewById, "view.findViewById(R.id.ProcessExpand)");
        this.u = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.ProcessIcon);
        xk1.z(findViewById2, "view.findViewById(R.id.ProcessIcon)");
        this.v = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.ProcessFriendlyName);
        xk1.z(findViewById3, "view.findViewById(R.id.ProcessFriendlyName)");
        this.w = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.ProcessName);
        xk1.z(findViewById4, "view.findViewById(R.id.ProcessName)");
        this.x = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R.id.ProcessRES);
        xk1.z(findViewById5, "view.findViewById(R.id.ProcessRES)");
        this.y = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R.id.ProcessCPU);
        xk1.z(findViewById6, "view.findViewById(R.id.ProcessCPU)");
        this.z = (TextView) findViewById6;
    }

    public final void u(q91 q91Var) {
        u91 u91Var = this.A;
        ProcessGroupView processGroupView = u91Var.g;
        this.w.setText(ProcessGroupView.d(processGroupView, ProcessGroupView.c(processGroupView, q91Var)));
        float f = q91Var.g;
        ProcessGroupView processGroupView2 = u91Var.g;
        this.z.setText(ProcessGroupView.a(processGroupView2, f));
        this.y.setText(ProcessGroupView.b(processGroupView2, q91Var.h));
    }
}
