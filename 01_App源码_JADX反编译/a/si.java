package a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class si extends vc1 {
    public static final /* synthetic */ int y = 0;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;

    public si(zi ziVar, View view) {
        super(view);
        View findViewById = view.findViewById(R.id.itemExpand);
        xk1.z(findViewById, "view.findViewById(R.id.itemExpand)");
        this.u = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.itemTitle);
        xk1.z(findViewById2, "view.findViewById(R.id.itemTitle)");
        this.v = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.itemAvgIO);
        xk1.z(findViewById3, "view.findViewById(R.id.itemAvgIO)");
        this.w = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.itemCounts);
        xk1.z(findViewById4, "view.findViewById(R.id.itemCounts)");
        this.x = (TextView) findViewById4;
        view.setOnClickListener(new zj(this, 11, ziVar));
    }
}
