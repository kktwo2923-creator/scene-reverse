package a;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class dm1 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f110a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;

    public dm1(View view) {
        this.f110a = (TextView) view.findViewById(R.id.text1);
        this.b = (TextView) view.findViewById(R.id.text2);
        this.c = (ImageView) view.findViewById(R.id.icon1);
        this.d = (ImageView) view.findViewById(R.id.icon2);
        this.e = (ImageView) view.findViewById(com.omarea.vtools.R.id.edit_query);
    }
}
