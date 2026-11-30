package a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ok extends vc1 {
    public static final /* synthetic */ int B = 0;
    public final /* synthetic */ qk A;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok(qk qkVar, View view) {
        super(view);
        this.A = qkVar;
        View findViewById = view.findViewById(R.id.ProcessIcon);
        xk1.z(findViewById, "view.findViewById(R.id.ProcessIcon)");
        this.u = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.ProcessFriendlyName);
        xk1.z(findViewById2, "view.findViewById(R.id.ProcessFriendlyName)");
        this.v = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.ProcessName);
        xk1.z(findViewById3, "view.findViewById(R.id.ProcessName)");
        this.w = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.ProcessPID);
        xk1.z(findViewById4, "view.findViewById(R.id.ProcessPID)");
        this.x = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R.id.ProcessRES);
        xk1.z(findViewById5, "view.findViewById(R.id.ProcessRES)");
        this.y = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R.id.ProcessCPU);
        xk1.z(findViewById6, "view.findViewById(R.id.ProcessCPU)");
        this.z = (TextView) findViewById6;
        view.setOnClickListener(new zj(this, 12, qkVar));
    }
}
