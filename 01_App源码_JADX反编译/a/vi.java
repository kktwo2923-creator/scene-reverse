package a;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class vi extends vc1 {
    public static final /* synthetic */ int C = 0;
    public String A;
    public final /* synthetic */ zi B;
    public TextView u;
    public ImageView v;
    public TextView w;
    public TextView x;
    public View y;
    public TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(zi ziVar, View view) {
        super(view);
        this.B = ziVar;
        view.setOnClickListener(new vh(this, ziVar, view, 6));
    }
}
