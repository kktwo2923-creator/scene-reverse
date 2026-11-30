package a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class rj extends vc1 {
    public static final /* synthetic */ int x = 0;
    public final ImageView u;
    public final TextView v;
    public final TextView w;

    public rj(wj wjVar, View view) {
        super(view);
        View findViewById = view.findViewById(R.id.ItemIcon);
        xk1.z(findViewById, "view.findViewById(R.id.ItemIcon)");
        this.u = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.ItemTitle);
        xk1.z(findViewById2, "view.findViewById(R.id.ItemTitle)");
        this.v = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.ItemText);
        xk1.z(findViewById3, "view.findViewById(R.id.ItemText)");
        this.w = (TextView) findViewById3;
        view.setOnClickListener(new zj(wjVar, 8, this));
        view.setOnLongClickListener(new qj(wjVar, 0, this));
    }
}
