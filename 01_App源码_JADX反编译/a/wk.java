package a;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class wk extends vc1 {
    public static final /* synthetic */ int y = 0;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final CompoundButton x;

    public wk(al alVar, View view) {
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
        View findViewById4 = view.findViewById(R.id.ItemSelected);
        xk1.z(findViewById4, "view.findViewById(R.id.ItemSelected)");
        this.x = (CompoundButton) findViewById4;
        view.setOnTouchListener(new vk(alVar, 0, this));
        view.setOnClickListener(new zj(alVar, 9, this));
        view.setOnLongClickListener(new qj(alVar, 1, this));
    }
}
