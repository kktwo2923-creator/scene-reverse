package a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class sk {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f548a;
    public final TextView b;
    public final TextView c;

    public sk(View view) {
        View findViewById = view.findViewById(R.id.ProcessIcon);
        xk1.z(findViewById, "view.findViewById(R.id.ProcessIcon)");
        this.f548a = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.ProcessFriendlyName);
        xk1.z(findViewById2, "view.findViewById(R.id.ProcessFriendlyName)");
        this.b = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.ProcessCPU);
        xk1.z(findViewById3, "view.findViewById(R.id.ProcessCPU)");
        this.c = (TextView) findViewById3;
    }
}
